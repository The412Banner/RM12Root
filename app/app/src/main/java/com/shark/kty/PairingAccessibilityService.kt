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
        private const val PREFS = "pyb110"
        private const val KEY_SETUP_UNTIL = "setup_until"
        const val EXTRA_CONTINUE_SETUP = "continue_setup"

        /** Guided first-time setup: while active the helper presses the Wireless debugging buttons itself. */
        fun startSetup(context: android.content.Context) {
            context.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE).edit()
                .putLong(KEY_SETUP_UNTIL, System.currentTimeMillis() + 5 * 60_000L).apply()
        }

        fun stopSetup(context: android.content.Context) {
            context.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE).edit()
                .remove(KEY_SETUP_UNTIL).apply()
        }

        fun setupActive(context: android.content.Context): Boolean =
            context.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE)
                .getLong(KEY_SETUP_UNTIL, 0L) > System.currentTimeMillis()
    }

    private val handler = android.os.Handler(android.os.Looper.getMainLooper())
    private var ticking = false
    private var lastActionAt = 0L
    private var lastPairClickAt = 0L
    private var notAllowedSince = 0L
    private val tick = object : Runnable {
        override fun run() {
            if (!setupActive(this@PairingAccessibilityService)) { ticking = false; return }
            runCatching { guide() }
            handler.postDelayed(this, 700)
        }
    }

    private fun ensureTicking() {
        if (ticking) return
        ticking = true
        handler.postDelayed(tick, 300)
    }

    private fun allRoots(): List<AccessibilityNodeInfo> {
        val roots = mutableListOf<AccessibilityNodeInfo>()
        runCatching { windows.forEach { w -> w.root?.let { roots.add(it) } } }
        if (roots.isEmpty()) rootInActiveWindow?.let { roots.add(it) }
        return roots
    }

    private fun find(node: AccessibilityNodeInfo?, depth: Int = 0, test: (AccessibilityNodeInfo) -> Boolean): AccessibilityNodeInfo? {
        if (node == null || depth > 30) return null
        if (test(node)) return node
        for (i in 0 until node.childCount) {
            find(node.getChild(i), depth + 1, test)?.let { return it }
        }
        return null
    }

    private fun textIs(n: AccessibilityNodeInfo, t: String) = n.text?.toString()?.trim().equals(t, ignoreCase = true)
    private fun textHas(n: AccessibilityNodeInfo, t: String) = n.text?.toString()?.contains(t, ignoreCase = true) == true

    private fun clickUp(node: AccessibilityNodeInfo): Boolean {
        var n: AccessibilityNodeInfo? = node
        repeat(7) {
            val cur = n ?: return false
            if (cur.isClickable && cur.isEnabled) {
                lastActionAt = System.currentTimeMillis()
                return cur.performAction(AccessibilityNodeInfo.ACTION_CLICK)
            }
            n = cur.parent
        }
        return false
    }

    /** One small step per call: permission box, network box, Wireless debugging switch, pairing-code button. */
    private fun guide() {
        val now = System.currentTimeMillis()
        if (now - lastActionAt < 900) return
        val roots = allRoots()
        // A pairing code is on screen: the code reader takes it from here.
        if (roots.any { it.packageName?.toString() == "com.android.settings" && extractCode(it) != null }) return
        for (root in roots) {
            val pkg = root.packageName?.toString() ?: continue
            if (pkg.endsWith("permissioncontroller")) {
                val allow = find(root) { it.viewIdResourceName?.endsWith(":id/permission_allow_button") == true }
                    ?: find(root) { textIs(it, "Allow") }
                if (allow != null && clickUp(allow)) { Log.i(TAG, "guide: permission allowed"); return }
                continue
            }
            val always = find(root) { textHas(it, "Always allow on this network") }
            if (always != null) {
                if (always.isCheckable && !always.isChecked) { clickUp(always); return }
                val allow = find(root) { textIs(it, "Allow") }
                if (allow != null && clickUp(allow)) { Log.i(TAG, "guide: network allowed"); return }
                continue
            }
            if (pkg != "com.android.settings") continue
            if (find(root) { textIs(it, "Use wireless debugging") } != null) {
                val sw = find(root) { it.isCheckable }
                if (sw != null && !sw.isChecked) {
                    notAllowedSince = 0L
                    if (clickUp(sw)) Log.i(TAG, "guide: wireless debugging switched on")
                    return
                }
                val blocked = find(root) { textHas(it, "Unavailable") } != null
                if (blocked) {
                    if (notAllowedSince == 0L) notAllowedSince = now
                    // Stuck on "not allowed": switch off, the next step switches on again and Android asks for the network.
                    if (now - notAllowedSince > 5000 && sw != null) {
                        notAllowedSince = 0L
                        if (clickUp(sw)) Log.i(TAG, "guide: wireless debugging toggled to get the network box")
                    }
                    return
                }
                notAllowedSince = 0L
                val pair = find(root) { textIs(it, "Pair device with pairing code") }
                if (pair != null && now - lastPairClickAt > 5000) {
                    lastPairClickAt = now
                    if (clickUp(pair)) Log.i(TAG, "guide: pairing-code box opened")
                }
                return
            }
            if (find(root) { textIs(it, "Use developer options") } != null) {
                val row = find(root) { textIs(it, "Wireless debugging") }
                if (row != null) {
                    if (clickUp(row)) Log.i(TAG, "guide: opened Wireless debugging")
                } else {
                    find(root) { it.isScrollable }?.let {
                        lastActionAt = now
                        it.performAction(AccessibilityNodeInfo.ACTION_SCROLL_FORWARD)
                    }
                }
                return
            }
        }
    }

    private var lastCode: String? = null
    private var lastCodeAt = 0L

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.i(TAG, "accessibility connected")
        if (setupActive(this)) {
            // First-time setup is waiting for this switch: go back to the app, it continues by itself.
            runCatching {
                startActivity(android.content.Intent(this, MainActivity::class.java).apply {
                    addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP)
                    putExtra(EXTRA_CONTINUE_SETUP, true)
                })
            }
            ensureTicking()
            return
        }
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
        if (setupActive(this)) ensureTicking()
        if (event?.packageName?.toString() != "com.android.settings") return
        val code = extractCodeFromEvent(event) ?: return
        val now = System.currentTimeMillis()
        if (code == lastCode && now - lastCodeAt < RETRY_SAME_CODE_MS) return
        lastCode = code
        lastCodeAt = now
        Log.i(TAG, "pairing code detected; submitting")
        lastActionAt = now + 20_000L // guided setup: leave Settings alone while pairing finishes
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
