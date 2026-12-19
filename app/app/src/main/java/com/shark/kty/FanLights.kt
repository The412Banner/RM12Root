package com.shark.kty

import android.content.Context
import android.util.Base64
import org.json.JSONObject

/**
 * Fan and back lights on the Red Magic 12 Pro (NX819J).
 *
 * Lights are changed through Red Magic's own settings, which its system
 * services apply at once (fan light: NBFan, battery light: the COOL scene of
 * the Light Strip settings).
 *
 * The fan is driven at the driver (/sys/kernel/fan) by a small root loop that
 * follows a target file: "off", "level N" (the driver's 5 steps) or "pwm P"
 * (custom duty, 20-100). The loop re-applies the target when something else
 * changes it, runs the fan at level 4 while the case is 45 C or warmer (until
 * 40 C) when the target is slower than that, and moves a custom target to the
 * nearest step if the driver stops the fan. No target file = Red Magic's own
 * control.
 */
object FanLights {
    const val GUARD_ON_MILLI_C = 45000
    const val GUARD_OFF_MILLI_C = 40000
    const val PWM_MIN = 20
    const val PWM_MAX = 100

    private const val KEY_FAN_OFF = "fan_force_off"
    private const val KEY_SPEED_MODE = "fan_speed_mode"
    private const val KEY_SPEED_LEVEL = "fan_speed_level"
    private const val KEY_SPEED_PWM = "fan_speed_pwm"
    private const val KEY_NOTCH_MODE = "fan_notch_mode"

    private const val DIR = "/data/local/tmp/rm12root"
    private const val TARGET = "$DIR/fan_target"
    private const val STATE = "$DIR/fan_state"
    private const val PID = "$DIR/fan_ctl.pid"
    private const val SCRIPT = "$DIR/fan_ctl.sh"
    private const val OLD_FLAG = "$DIR/fan_off"
    private const val FAN = "/sys/kernel/fan"

    /** Speeds measured on an RM12 Pro at each driver step (rpm). */
    val levelRpm = mapOf(1 to 5000, 2 to 9800, 3 to 14000, 4 to 17900, 5 to 21500)

    val fanEffects = listOf("steady", "breathe", "flashing", "flow", "burst_flash", "audio_reactive")
    val fanColors = listOf(
        "red", "rose", "orange", "yellow", "green_pure", "green", "cyan", "blue", "purple", "white",
        "mix_color1", "mix_color2", "mix_color3", "mix_color4",
        "mix_color5", "mix_color6", "mix_color7", "mix_color8",
        "random_solid", "random_mix"
    )

    /** Battery light (zone 01) codes, as listed in Red Magic's lighting_game_ui_json. */
    val batteryEffects = listOf("002", "003", "004", "00a")
    val batteryColors = listOf(
        "001", "009", "003", "00b", "005", "006", "007", "008",
        "101", "102", "103", "104", "105", "106", "107", "108",
        "201", "301"
    )

    private val batteryEffectToFan = mapOf("002" to "steady", "003" to "breathe", "004" to "flashing", "00a" to "burst_flash")
    private val batteryColorToFan = mapOf(
        "001" to "red", "009" to "rose", "003" to "orange", "00b" to "white", "005" to "green",
        "006" to "cyan", "007" to "blue", "008" to "purple",
        "101" to "mix_color1", "102" to "mix_color2", "103" to "mix_color3", "104" to "mix_color4",
        "105" to "mix_color5", "106" to "mix_color6", "107" to "mix_color7", "108" to "mix_color8",
        "201" to "random_solid", "301" to "random_mix"
    )

    /** Shared name key for a battery-light code, so both lights use one label list. */
    fun batteryEffectName(code: String) = batteryEffectToFan[code.lowercase()] ?: code
    fun batteryColorName(code: String) = batteryColorToFan[code.lowercase()] ?: code

    /** mode: "auto" (Red Magic), "level" or "pwm"; notchMode: what the step slider was on ("auto"/"level"). */
    data class FanChoice(val off: Boolean, val mode: String, val level: Int, val pwm: Int, val notchMode: String)

    data class State(
        val fanRpm: Int?,
        val guardHot: Boolean,
        val fallback: Boolean,
        val caseMilliC: Int?,
        val target: String,
        val fanLightOn: Boolean,
        val fanEffect: String,
        val fanColor: String,
        val batteryFound: Boolean,
        val batteryOn: Boolean,
        val batteryEffect: String,
        val batteryColor: String,
        val sceneJson: String
    )

    private fun prefs(ctx: Context) = ctx.getSharedPreferences("pyb110", Context.MODE_PRIVATE)

    fun choice(ctx: Context): FanChoice {
        val p = prefs(ctx)
        return FanChoice(
            off = p.getBoolean(KEY_FAN_OFF, false),
            mode = p.getString(KEY_SPEED_MODE, "auto") ?: "auto",
            level = p.getInt(KEY_SPEED_LEVEL, 4).coerceIn(1, 5),
            pwm = p.getInt(KEY_SPEED_PWM, 70).coerceIn(PWM_MIN, PWM_MAX),
            notchMode = p.getString(KEY_NOTCH_MODE, "auto") ?: "auto"
        )
    }

    fun saveChoice(ctx: Context, c: FanChoice) {
        prefs(ctx).edit()
            .putBoolean(KEY_FAN_OFF, c.off)
            .putString(KEY_SPEED_MODE, c.mode)
            .putInt(KEY_SPEED_LEVEL, c.level)
            .putInt(KEY_SPEED_PWM, c.pwm)
            .putString(KEY_NOTCH_MODE, c.notchMode)
            .apply()
    }

    /** True when the app, not Red Magic, drives the fan (needs root after a restart). */
    fun needsControl(c: FanChoice) = c.off || c.mode != "auto"

    fun target(c: FanChoice): String? = when {
        c.off -> "off"
        c.mode == "level" -> "level ${c.level}"
        c.mode == "pwm" -> "pwm ${c.pwm}"
        else -> null
    }

    /** The loop moved a stopped custom speed to a step: adopt it in the saved choice. */
    fun adoptTarget(ctx: Context, target: String): FanChoice {
        val c = choice(ctx)
        val parts = target.trim().split(' ')
        val n = if (parts.firstOrNull() == "level") parts.getOrNull(1)?.toIntOrNull() else null
        if (!c.off && c.mode == "pwm" && n != null) {
            val nc = c.copy(mode = "level", level = n.coerceIn(1, 5), notchMode = "level")
            saveChoice(ctx, nc)
            return nc
        }
        return c
    }

    fun readScript(): String = buildString {
        append("echo \"FLS=$(settings get system fan_state_of_colorful_light_switch)\"; ")
        append("echo \"FLE=$(settings get system fan_colorful_light_effect_select)\"; ")
        append("echo \"FLC=$(settings get system fan_colorful_light_color_select)\"; ")
        append(liveScript(false)).append("; ")
        append("echo \"SCN=$(settings get global lighting_scene_config_json | base64 | tr -d '\\n')\"")
    }

    /**
     * Cheap read for the live readout. With a custom speed the driver's
     * fan_speed_count shows an adjusted number, so the real tach count is
     * taken from its kernel log line instead.
     */
    fun liveScript(custom: Boolean): String = buildString {
        append("echo \"RPM=$(cat $FAN/fan_speed_count 2>/dev/null)\"; ")
        append("echo \"GST=$(cat $STATE 2>/dev/null)\"; ")
        append("echo \"TGT=$(cat $TARGET 2>/dev/null)\"")
        if (custom) {
            append("; echo \"REAL=$(dmesg 2>/dev/null | grep 'real_count:' | tail -1 | sed 's/.*real_count:\\([0-9]*\\).*/\\1/')\"")
        }
    }

    private fun kv(out: String): Map<String, String> = out.lineSequence().mapNotNull { line ->
        val i = line.indexOf('=')
        if (i <= 0) null else line.substring(0, i).trim() to line.substring(i + 1).trim()
    }.toMap()

    fun applyLive(st: State, out: String): State {
        val map = kv(out)
        if (!map.containsKey("RPM")) return st
        val gst = map["GST"].orEmpty().split(' ')
        val real = map["REAL"]?.toIntOrNull()
        return st.copy(
            fanRpm = real ?: map["RPM"]?.toIntOrNull(),
            caseMilliC = gst.getOrNull(0)?.toIntOrNull(),
            guardHot = gst.getOrNull(1) == "1",
            fallback = gst.getOrNull(2) == "1",
            target = map["TGT"].orEmpty()
        )
    }

    fun parse(out: String): State? {
        val map = kv(out)
        if (!map.containsKey("FLS")) return null
        fun v(k: String) = map[k].orEmpty().let { if (it == "null") "" else it }
        val scene = runCatching {
            String(Base64.decode(v("SCN"), Base64.DEFAULT), Charsets.UTF_8).trim()
        }.getOrDefault("")
        var bFound = false
        var bOn = false
        var bEffect = "002"
        var bColor = "007"
        runCatching {
            val arr = JSONObject(scene).getJSONArray("scenes")
            for (i in 0 until arr.length()) {
                val s = arr.getJSONObject(i)
                if (s.optString("id") == "COOL") {
                    val cfg = s.optString("config")
                    if (cfg.length == 8 && cfg.startsWith("01")) {
                        bEffect = cfg.substring(2, 5).lowercase()
                        bColor = cfg.substring(5, 8).lowercase()
                    }
                    bOn = s.optBoolean("enable", false)
                    bFound = true
                }
            }
        }
        val base = State(
            fanRpm = null, guardHot = false, fallback = false, caseMilliC = null, target = "",
            fanLightOn = v("FLS") != "0",
            fanEffect = v("FLE").ifEmpty { "steady" },
            fanColor = v("FLC").ifEmpty { "blue" },
            batteryFound = bFound,
            batteryOn = bOn,
            batteryEffect = bEffect,
            batteryColor = bColor,
            sceneJson = scene
        )
        return applyLive(base, out)
    }

    fun fanLightSwitchScript(on: Boolean) =
        "settings put system fan_state_of_colorful_light_switch ${if (on) 1 else 0}"

    fun fanEffectScript(key: String) = "settings put system fan_colorful_light_effect_select '$key'"

    fun fanColorScript(key: String) = "settings put system fan_colorful_light_color_select '$key'"

    /** Rewrites only the COOL scene of Red Magic's scene list; returns null if it is missing. */
    fun batteryScript(sceneJson: String, on: Boolean, effect: String, color: String): String? {
        val root = runCatching { JSONObject(sceneJson) }.getOrNull() ?: return null
        val arr = root.optJSONArray("scenes") ?: return null
        var found = false
        for (i in 0 until arr.length()) {
            val s = arr.getJSONObject(i)
            if (s.optString("id") == "COOL") {
                s.put("config", "01$effect$color")
                s.put("enable", on)
                found = true
            }
        }
        if (!found) return null
        val b64 = Base64.encodeToString(root.toString().toByteArray(Charsets.UTF_8), Base64.NO_WRAP)
        return "settings put global lighting_scene_config_json \"$(echo '$b64' | base64 -d)\""
    }

    private const val D = "$"

    private val loopScript = """
        #!/system/bin/sh
        D=$DIR
        F=$FAN
        trap '' HUP
        echo ${D}${D} > ${D}D/fan_ctl.pid
        T=""
        for z in /sys/class/thermal/thermal_zone*; do
          if [ "${D}(cat ${D}z/type 2>/dev/null)" = "skin-msm-therm" ]; then T=${D}z/temp; break; fi
        done
        H=0; A=""; Z=0; FB=0; LT=""
        cur() { cat ${D}F/fan_speed_level 2>/dev/null; }
        en() {
          c=${D}(cat ${D}F/fan_enable 2>/dev/null)
          [ "${D}c" = "${D}1" ] && return
          echo ${D}1 > ${D}F/fan_enable
          [ "${D}1" = 1 ] && A=""
        }
        lvl() {
          if [ "${D}(cur)" = "${D}1" ]; then
            [ -z "${D}A" ] && return
            if [ "${D}1" = 5 ]; then echo 4 > ${D}F/fan_speed_level; else echo ${D}((${D}1 + 1)) > ${D}F/fan_speed_level; fi
          fi
          echo ${D}1 > ${D}F/fan_speed_level
          A=""
        }
        while [ -f ${D}D/fan_target ]; do
          M=""; V=""
          read M V < ${D}D/fan_target
          t=""
          [ -n "${D}T" ] && t=${D}(cat ${D}T 2>/dev/null)
          case "${D}t" in ''|*[!0-9-]*) t=99000;; esac
          if [ "${D}t" -ge $GUARD_ON_MILLI_C ]; then H=1; elif [ "${D}t" -le $GUARD_OFF_MILLI_C ]; then H=0; fi
          case "${D}V" in ''|*[!0-9]*) V=0;; esac
          if [ "${D}M ${D}V" != "${D}LT" ]; then [ -n "${D}LT" ] && FB=0; LT="${D}M ${D}V"; fi
          hot=0
          if [ ${D}H = 1 ]; then
            case "${D}M" in
              off) hot=1 ;;
              level) [ "${D}V" -lt 4 ] && hot=1 ;;
              pwm) [ "${D}V" -lt 90 ] && hot=1 ;;
            esac
          fi
          if [ ${D}hot = 1 ]; then
            en 1; lvl 4; Z=0
          else
            case "${D}M" in
              off) en 0; A=""; Z=0 ;;
              level) en 1; lvl ${D}V; Z=0 ;;
              pwm)
                en 1
                c=${D}(cur)
                r=${D}(cat ${D}F/fan_speed_count 2>/dev/null)
                if [ "${D}A" = "${D}V" ] && { [ "${D}c" = 0 ] || [ "${D}r" = 0 ]; }; then
                  # Our custom speed is on but the driver stopped the fan (its rpm check drops to level 0).
                  Z=${D}((Z + 1))
                elif [ "${D}A" != "${D}V" ] || [ "${D}c" != 4 ]; then
                  [ "${D}c" = 4 ] || echo 4 > ${D}F/fan_speed_level
                  echo ${D}V > ${D}F/fan_speed_pwm
                  A=${D}V; Z=0
                else
                  Z=0
                fi
                if [ ${D}Z -ge 2 ]; then
                  if [ ${D}V -lt 35 ]; then L=1; elif [ ${D}V -lt 55 ]; then L=2; elif [ ${D}V -lt 75 ]; then L=3; elif [ ${D}V -lt 95 ]; then L=4; else L=5; fi
                  echo "level ${D}L" > ${D}D/fan_target
                  FB=1; Z=0; LT="level ${D}L"
                  [ "${D}(cur)" = "${D}L" ] && { if [ ${D}L = 5 ]; then echo 4 > ${D}F/fan_speed_level; else echo ${D}((L + 1)) > ${D}F/fan_speed_level; fi; }
                  echo ${D}L > ${D}F/fan_speed_level
                  A=""
                fi
                ;;
            esac
          fi
          echo "${D}t ${D}hot ${D}FB" > ${D}D/fan_state
          sleep 2
        done
        W=${D}(dumpsys activity service cn.nubia.fan/.FanService 2>/dev/null | grep -o 'mLastFanEnable:[a-z]*' | head -n 1)
        if [ "${D}W" = "mLastFanEnable:false" ]; then
          echo 0 > ${D}F/fan_enable
          settings put global game_fan_off_on 0
        else
          en 1
          lvl 4
          [ "${D}(settings get global game_fan_off_on)" = 1 ] || settings put global game_fan_off_on 1
        fi
        rm -f ${D}D/fan_state ${D}D/fan_ctl.pid
    """.trimIndent() + "\n"

    /**
     * The app's adb door takes at most 4096 bytes per command (AdbProtocol.A_MAXDATA), so the
     * loop script is written to the app's files dir and only copied by the root command.
     */
    private fun stageLoopScript(ctx: Context): String {
        val f = java.io.File(ctx.filesDir, "fan_ctl.sh")
        if (!f.exists() || f.readText() != loopScript) f.writeText(loopScript)
        return f.absolutePath
    }

    /** Hands the fan to the loop with the given target, starting the loop if needed. */
    private fun startScript(src: String, target: String): String {
        return "rm -f $OLD_FLAG; mkdir -p $DIR && cp '$src' $SCRIPT && chmod 755 $SCRIPT && " +
            "echo '$target' > $TARGET && " +
            "[ \"$(settings get global game_fan_off_on)\" = 1 ] || settings put global game_fan_off_on 1; " +
            "if [ -f $PID ] && grep -q fan_ctl /proc/$(cat $PID)/cmdline 2>/dev/null; then echo running; " +
            "else rm -f $PID; (setsid sh $SCRIPT </dev/null >/dev/null 2>&1 &); " +
            // Wait until the loop is in its own session: the app's adb shell is torn down
            // (process group killed) as soon as this command returns.
            "i=0; while [ ${'$'}i -lt 40 ] && [ ! -f $PID ]; do sleep 0.1; i=${'$'}((i + 1)); done; " +
            "if [ -f $PID ]; then echo started; else echo start-failed; fi; fi"
    }

    /**
     * Gives the fan back to Red Magic. The fan and Red Magic's fan switch (global game_fan_off_on,
     * which also shows the status bar fan icon) are set to what Red Magic's fan app last chose
     * (mLastFanEnable in its dump), so an icon turned on for the fan light goes away again.
     */
    private fun stopScript(): String =
        "rm -f $OLD_FLAG $TARGET; " +
            "if [ -f $PID ] && grep -q fan_ctl /proc/$(cat $PID)/cmdline 2>/dev/null; then echo stopping; " +
            "else W=$(dumpsys activity service cn.nubia.fan/.FanService 2>/dev/null | grep -o 'mLastFanEnable:[a-z]*' | head -n 1); " +
            "if [ \"${'$'}W\" = mLastFanEnable:false ]; then echo 0 > $FAN/fan_enable; settings put global game_fan_off_on 0; " +
            "else echo 1 > $FAN/fan_enable; fi; rm -f $STATE; echo ok; fi"

    fun applyScript(ctx: Context, c: FanChoice): String =
        target(c)?.let { startScript(stageLoopScript(ctx), it) } ?: stopScript()
}
