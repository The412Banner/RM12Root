package com.shark.kty

import android.content.Context
import android.util.Base64
import org.json.JSONObject

/**
 * Fan and back lights on the Red Magic 12 Pro (NX819J).
 *
 * Lights are changed through Red Magic's own settings, which its system
 * services apply at once (fan light: NBFan, battery light: the COOL scene of
 * the Light Strip settings). The fan itself is stopped at the driver
 * (/sys/kernel/fan/fan_enable) by a small root loop that also turns it back
 * on when the case gets warm.
 */
object FanLights {
    const val KEY_FAN_OFF = "fan_force_off"
    const val GUARD_ON_MILLI_C = 45000
    const val GUARD_OFF_MILLI_C = 40000

    private const val DIR = "/data/local/tmp/rm12root"
    private const val FLAG = "$DIR/fan_off"
    private const val STATE = "$DIR/fan_state"
    private const val PID = "$DIR/fan_guard.pid"
    private const val SCRIPT = "$DIR/fan_guard.sh"
    private const val FAN = "/sys/kernel/fan"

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

    data class State(
        val fanForcedOff: Boolean,
        val fanRpm: Int?,
        val guardHot: Boolean,
        val caseMilliC: Int?,
        val fanLightOn: Boolean,
        val fanEffect: String,
        val fanColor: String,
        val batteryFound: Boolean,
        val batteryOn: Boolean,
        val batteryEffect: String,
        val batteryColor: String,
        val sceneJson: String
    )

    fun fanOffWanted(ctx: Context): Boolean =
        ctx.getSharedPreferences("pyb110", Context.MODE_PRIVATE).getBoolean(KEY_FAN_OFF, false)

    fun setFanOffWanted(ctx: Context, value: Boolean) {
        ctx.getSharedPreferences("pyb110", Context.MODE_PRIVATE).edit().putBoolean(KEY_FAN_OFF, value).apply()
    }

    fun readScript(): String = buildString {
        append("echo \"FLS=$(settings get system fan_state_of_colorful_light_switch)\"; ")
        append("echo \"FLE=$(settings get system fan_colorful_light_effect_select)\"; ")
        append("echo \"FLC=$(settings get system fan_colorful_light_color_select)\"; ")
        append("echo \"RPM=$(cat $FAN/fan_speed_count 2>/dev/null)\"; ")
        append("echo \"GST=$(cat $STATE 2>/dev/null)\"; ")
        append("echo \"FLG=$( [ -f $FLAG ] && echo 1 || echo 0)\"; ")
        append("echo \"SCN=$(settings get global lighting_scene_config_json | base64 | tr -d '\\n')\"")
    }

    /** Cheap read for the live readout: sysfs only, no settings calls. */
    fun liveScript(): String =
        "echo \"RPM=$(cat $FAN/fan_speed_count 2>/dev/null)\"; echo \"GST=$(cat $STATE 2>/dev/null)\""

    fun applyLive(st: State, out: String): State {
        val map = out.lineSequence().mapNotNull { line ->
            val i = line.indexOf('=')
            if (i <= 0) null else line.substring(0, i).trim() to line.substring(i + 1).trim()
        }.toMap()
        if (!map.containsKey("RPM")) return st
        val gst = map["GST"].orEmpty().split(' ')
        return st.copy(
            fanRpm = map["RPM"]?.toIntOrNull(),
            guardHot = gst.getOrNull(1) == "1",
            caseMilliC = gst.getOrNull(0)?.toIntOrNull()
        )
    }

    fun parse(out: String, fanOffPref: Boolean): State? {
        val map = out.lineSequence().mapNotNull { line ->
            val i = line.indexOf('=')
            if (i <= 0) null else line.substring(0, i).trim() to line.substring(i + 1).trim()
        }.toMap()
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
        val gst = v("GST").split(' ')
        return State(
            fanForcedOff = fanOffPref,
            fanRpm = v("RPM").toIntOrNull(),
            guardHot = gst.getOrNull(1) == "1",
            caseMilliC = gst.getOrNull(0)?.toIntOrNull(),
            fanLightOn = v("FLS") != "0",
            fanEffect = v("FLE").ifEmpty { "steady" },
            fanColor = v("FLC").ifEmpty { "blue" },
            batteryFound = bFound,
            batteryOn = bOn,
            batteryEffect = bEffect,
            batteryColor = bColor,
            sceneJson = scene
        )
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

    private val guardScript = """
        #!/system/bin/sh
        D=$DIR
        F=$FAN/fan_enable
        echo ${'$'}${'$'} > ${'$'}D/fan_guard.pid
        T=""
        for z in /sys/class/thermal/thermal_zone*; do
          if [ "${'$'}(cat ${'$'}z/type 2>/dev/null)" = "skin-msm-therm" ]; then T=${'$'}z/temp; break; fi
        done
        H=0
        while [ -f ${'$'}D/fan_off ]; do
          t=""
          [ -n "${'$'}T" ] && t=${'$'}(cat ${'$'}T 2>/dev/null)
          case "${'$'}t" in ''|*[!0-9-]*) t=99000;; esac
          if [ "${'$'}t" -ge $GUARD_ON_MILLI_C ]; then H=1; elif [ "${'$'}t" -le $GUARD_OFF_MILLI_C ]; then H=0; fi
          W=0; [ ${'$'}H = 1 ] && W=1
          [ "${'$'}(cat ${'$'}F 2>/dev/null)" = "${'$'}W" ] || echo ${'$'}W > ${'$'}F
          echo "${'$'}t ${'$'}H" > ${'$'}D/fan_state
          sleep 2
        done
        echo 1 > ${'$'}F
        rm -f ${'$'}D/fan_state ${'$'}D/fan_guard.pid
    """.trimIndent() + "\n"

    /** Stops the fan (heat guard on). Also keeps Red Magic's fan switch on so its lights stay on. */
    fun fanOffScript(): String {
        val b64 = Base64.encodeToString(guardScript.toByteArray(Charsets.UTF_8), Base64.NO_WRAP)
        return "mkdir -p $DIR && echo '$b64' | base64 -d > $SCRIPT && chmod 755 $SCRIPT && " +
            "touch $FLAG && " +
            "[ \"$(settings get global game_fan_off_on)\" = 1 ] || settings put global game_fan_off_on 1; " +
            "if [ -f $PID ] && grep -q fan_guard /proc/$(cat $PID)/cmdline 2>/dev/null; then echo running; " +
            "else (setsid sh $SCRIPT </dev/null >/dev/null 2>&1 &); echo started; fi"
    }

    /** Lets the fan run again under Red Magic's own control. */
    fun fanOnScript(): String =
        "rm -f $FLAG; echo 1 > $FAN/fan_enable; " +
            "[ \"$(settings get global game_fan_off_on)\" = 1 ] || settings put global game_fan_off_on 1; echo ok"
}
