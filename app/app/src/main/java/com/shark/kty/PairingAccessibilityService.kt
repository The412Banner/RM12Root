package com.shark.kty

import android.accessibilityservice.AccessibilityService
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import roro.stellar.manager.adb.AdbPairingService

/**
 * Reads the six-digit pairing code from the Settings pairing dialog while it is
 * still in the foreground, so the user does not have to type the code.
 */
class PairingAccessibilityService : AccessibilityService() {
    companion object {
        private const val TAG = "SharkA11y"
        private const val RETRY_SAME_CODE_MS = 10_000L
    }

    private var lastCode: String? = null
    private var lastCodeAt = 0L

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.i(TAG, "accessibility connected")
        maybeAutoRootAfterBoot()
    }

    /**
     * RM12 Root: REDMAGIC OS drops BOOT_COMPLETED for third-party apps
     * ("autolaunch policy"), but the system still binds enabled accessibility
     * services after a restart. Use that as the boot trigger for auto root.
     */
    private fun maybeAutoRootAfterBoot() {
        runCatching {
            val prefs = getSharedPreferences("pyb110", MODE_PRIVATE)
            if (!prefs.getBoolean(AutoRootBootReceiver.KEY_ENABLED, false)) return
            if (android.os.SystemClock.elapsedRealtime() > 5 * 60_000L) return
            val boot = android.provider.Settings.Global.getInt(contentResolver, android.provider.Settings.Global.BOOT_COUNT, -1)
            if (boot != -1 && prefs.getInt("auto_root_boot_count", -2) == boot) return
            prefs.edit().putInt("auto_root_boot_count", boot).apply()
            if (prefs.getBoolean(AutoRootBootReceiver.KEY_RUNNING, false)) {
                prefs.edit()
                    .putBoolean(AutoRootBootReceiver.KEY_ENABLED, false)
                    .putBoolean(AutoRootBootReceiver.KEY_RUNNING, false)
                    .apply()
                Log.w(TAG, "Previous auto root attempt did not finish; disabled")
                return
            }
            prefs.edit().putBoolean(AutoRootBootReceiver.KEY_RUNNING, true).apply()
            val launch = android.content.Intent(this, MainActivity::class.java).apply {
                addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP)
                putExtra(AutoRootBootReceiver.EXTRA_AUTO_ROOT, true)
            }
            startActivity(launch)
        }.onFailure { Log.w(TAG, "auto root start failed: $it") }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.packageName?.toString() != "com.android.settings") return
        val code = extractCodeFromEvent(event) ?: return
        val now = System.currentTimeMillis()
        if (code == lastCode && now - lastCodeAt < RETRY_SAME_CODE_MS) return
        lastCode = code
        lastCodeAt = now
        Log.i(TAG, "pairing code detected; submitting")
        submit(code)
    }

    private fun submit(code: String) {
        val intent = AdbPairingService.pairIntent(this, code)
        runCatching {
            startForegroundService(intent)
        }.onFailure {
            Log.w(TAG, "pairing service start failed: $it")
        }
    }

    private fun extractCodeFromEvent(event: AccessibilityEvent): String? {
        val roots = mutableListOf<AccessibilityNodeInfo>()
        event.source?.let { roots.add(it) }
        rootInActiveWindow?.let { roots.add(it) }
        runCatching {
            windows.forEach { window ->
                window.root?.let { roots.add(it) }
            }
        }
        return roots.firstNotNullOfOrNull { extractCode(it) }
    }

    private fun extractCode(root: AccessibilityNodeInfo): String? {
        val texts = mutableListOf<String>()
        collect(root, texts, 0)
        if (texts.isEmpty()) return null
        val joined = texts.joinToString(" ").lowercase()
        val looksLikePairing = joined.contains("pair") || joined.contains("配对") ||
            joined.contains("配对码") || joined.contains("pairing")
        if (!looksLikePairing) return null

        val normalized = texts.map { it.replace(Regex("[^0-9]"), "") }
        val exact = normalized.firstOrNull { it.matches(Regex("\\d{6}")) }
        val labelled = Regex(
            "(?:pairing\\s*code|wi-?fi\\s*pairing\\s*code|配对码|配对密码)[^0-9]{0,48}(\\d{6})"
        ).find(joined)?.groupValues?.getOrNull(1)
        return labelled ?: exact
    }

    private fun collect(node: AccessibilityNodeInfo?, out: MutableList<String>, depth: Int) {
        if (node == null || depth > 30) return
        node.text?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let { out.add(it) }
        node.contentDescription?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let { out.add(it) }
        for (index in 0 until node.childCount) {
            collect(node.getChild(index), out, depth + 1)
        }
    }

    override fun onInterrupt() {
    }
}
