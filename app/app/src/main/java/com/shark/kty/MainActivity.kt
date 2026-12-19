package com.shark.kty

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Copyright
import androidx.compose.material.icons.filled.DeveloperBoard
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RemoveModerator
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Air
import com.itos.coui.slider.Slider
import kotlin.math.roundToInt
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.core.content.FileProvider
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.withContext
import com.mikepenz.aboutlibraries.Libs
import com.mikepenz.aboutlibraries.entity.Library
import rikka.shizuku.Shizuku
import roro.stellar.Stellar
import roro.stellar.manager.StellarSettings
import roro.stellar.manager.adb.AdbKey
import roro.stellar.manager.adb.PreferenceAdbKeyStore
import roro.stellar.manager.adb.AdbPairingService
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.BasicText
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Notes
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import com.itos.coui.dialog.CouiDialogAction
import com.itos.coui.dialog.CouiDialogActionStyle
import com.itos.coui.dialog.CouiDialogDefaults
import com.itos.coui.dialog.Dialog
import com.itos.coui.effect.CouiFloatingRenderer
import com.itos.coui.effect.couiButtonFeedback
import com.itos.coui.effect.couiNavigationFeedback
import com.itos.coui.icons.CouiIcons
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Divider
import com.itos.coui.layout.Group
import com.itos.coui.layout.Item
import com.itos.coui.layout.Scaffold
import com.itos.coui.menu.CouiMenuItem
import com.itos.coui.menu.Menu
import com.itos.coui.menu.couiMenuAnchor
import com.itos.coui.menu.rememberCouiMenuAnchor
import com.itos.coui.navigation.CouiNavigationItem
import com.itos.coui.navigation.NavigationBar
import com.itos.coui.shape.CouiShape
import com.itos.coui.switch.Switch
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import com.itos.coui.text.rememberCouiTextStyle
import com.itos.coui.theme.CouiTheme
import com.itos.coui.theme.LocalCouiContentColor
import com.itos.coui.topappbar.TopAppBar
import com.itos.coui.topappbar.TopAppBarButton
import android.content.Context

private const val PROJECT_URL = "https://github.com/kpgc10kai/Shark-en"

private data class LicenseText(
    val name: String,
    val url: String?,
    val content: String? = null,
    val asset: String? = null,
)

private data class LicenseItem(
    val name: String,
    val version: String? = null,
    val author: String? = null,
    val website: String? = null,
    val licenses: List<LicenseText> = emptyList(),
)

private data class LocalLicense(
    val title: String,
    val summary: String,
    val licenseName: String,
    val asset: String,
    val url: String?,
)

private val localLicenses = listOf(
    LocalLicense(
        "Shark-en (this project)",
        "Project's own code",
        "GPL-3.0",
        "licenses/GPL-3.0.txt",
        "https://www.gnu.org/licenses/gpl-3.0.html"
    ),
    LocalLicense(
        "NOTICE",
        "Third-party sources, attribution and notices",
        "NOTICE",
        "licenses/NOTICE.txt",
        null
    ),
    LocalLicense(
        "SUSFS guard / Hybrid Mount",
        "Kernel modules shipped with the app",
        "GPL-2.0",
        "licenses/GPL-2.0.txt",
        "https://www.gnu.org/licenses/old-licenses/gpl-2.0.html"
    ),
    LocalLicense(
        "AzirX1337 CVE-2026-98260",
        "MIT-licensed reference implementation",
        "MIT",
        "licenses/MIT.txt",
        "https://github.com/AzirX1337/CVE-2026-98260-OnePlus16-PYB110-Jailbreak"
    ),
    LocalLicense(
        "YuKongA CVE-2026-98260",
        "MIT-licensed reference implementation",
        "MIT",
        "licenses/MIT.txt",
        "https://github.com/YuKongA/CVE-2026-98260"
    )
)

private fun Library.toLicenseItem(): LicenseItem = LicenseItem(
    name = name,
    version = artifactVersion,
    author = developers.joinToString(", ") { it.name.orEmpty() }
        .ifBlank { organization?.name.orEmpty() },
    website = website,
    licenses = licenses.map { LicenseText(it.name, it.url, it.licenseContent) },
)

private enum class AboutPage { HOME, LICENSES }

class MainActivity : ComponentActivity() {
    private val logs = mutableStateListOf<String>()
    private val timeFmt = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.US)
    private var busy by mutableStateOf(false)
    private var authorized by mutableStateOf(false)
    private var binderReady by mutableStateOf(false)
    private var ksuActive by mutableStateOf(false)
    private var exploit by mutableStateOf(ExploitKind.UNSUPPORTED)
    private var manager by mutableStateOf(ManagerKind.KERNELSU)
    private var kernelVersion by mutableStateOf("")
    private var deviceModel by mutableStateOf("")
    private var selinuxText by mutableStateOf("")
    private var antiRootGuard by mutableStateOf(true)
    private var softRebootAfter by mutableStateOf(false)
    private var softRebootDelayMin by mutableStateOf(0)
    private var softRebootJob: Job? = null
    private var autoRootOnBoot by mutableStateOf(false)
    private var autoRootRequested by mutableStateOf(false)
    private val softRebootDelays = listOf(0, 1, 2, 3)
    private var unloadGuard by mutableStateOf(true)
    private var susfsSupport by mutableStateOf(false)
    private var vfsSupport by mutableStateOf(false)
    private var dynamicSwitching by mutableStateOf(false)
    private var universalLoaded by mutableStateOf(false)
    private var hotManager by mutableStateOf(ManagerKind.KERNELSU)
    private var hotSwitchBusy by mutableStateOf(false)
    private var hotSwitchError by mutableStateOf<String?>(null)
    private var tab by mutableStateOf(AppTab.HOME)
    private var showManual by mutableStateOf(false)
    private var showExtras by mutableStateOf(false)
    private var showFanLights by mutableStateOf(false)
    private var fanState by mutableStateOf<FanLights.State?>(null)
    private var fanChoice by mutableStateOf(FanLights.FanChoice(false, "auto", 4, 70, "auto"))
    private var fanError by mutableStateOf<String?>(null)
    private var historyEntries by mutableStateOf(listOf<HistoryEntry>())
    private var historyDetail by mutableStateOf<HistoryEntry?>(null)
    private var historyDetailText by mutableStateOf("")
    private var pendingUpdate by mutableStateOf<UpdateInfo?>(null)
    private var updateDialogVisible by mutableStateOf(false)
    private var updateDownloading by mutableStateOf(false)
    private var updateProgress by mutableStateOf(0f)
    private var updateError by mutableStateOf<String?>(null)
    private var pendingApk by mutableStateOf<File?>(null)
    private var updateCheckedThisForeground = false
    private var droidspacesDialogVisible by mutableStateOf(false)
    private var droidspacesLoading by mutableStateOf(false)
    private var droidspacesRelease by mutableStateOf<DroidspacesRelease?>(null)
    private var droidspacesDownloading by mutableStateOf(false)
    private var droidspacesProgress by mutableStateOf(0f)
    private var droidspacesError by mutableStateOf<String?>(null)
    private var droidspacesSavedPath by mutableStateOf<String?>(null)
    private var pairingHelperEnabled by mutableStateOf(false)

    /* RM12 Root: step list, fixed adb port ("door") and its dialog. */
    private enum class StepState { PENDING, RUNNING, OK, FAIL }
    private data class FlowStep(val title: String, val state: StepState, val detail: String = "")
    private val stepTitles = listOf(
        "Check phone and system version",
        "Connect to the phone",
        "Check the root manager app",
        "Run the root",
        "Confirm root works"
    )
    private val steps = mutableStateListOf<FlowStep>()
    private var doorOpen by mutableStateOf(false)
    private var doorDialogVisible by mutableStateOf(false)
    private var doorBusy by mutableStateOf(false)
    private var doorMessage by mutableStateOf<String?>(null)
    private var doorConnectRunning = false
    private var helperDialogVisible by mutableStateOf(false)
    private var updatesBlocked by mutableStateOf(false)
    private var updateBlockBusy by mutableStateOf(false)
    private var updateBlockDialogVisible by mutableStateOf(false)
    private var managerDialogVisible by mutableStateOf(false)
    private var autoRun = false

    /* UI-only state hoisted for the COUI top bar / dialogs. */
    private var aboutPage by mutableStateOf(AboutPage.HOME)
    private var aboutLicense by mutableStateOf<LicenseItem?>(null)
    

    private val permissionListener = Shizuku.OnRequestPermissionResultListener { code, result ->
        if (code == REQ_SHIZUKU) onPermissionResult(result == PackageManager.PERMISSION_GRANTED)
    }
    private val stellarPermissionListener = Stellar.OnRequestPermissionResultListener { code, allowed, _ ->
        if (code == REQ_SHIZUKU) onPermissionResult(allowed)
    }
    private val binderListener = Shizuku.OnBinderReceivedListener {
        binderReady = PrivService.pick() != null
        refreshAuth()
        refreshKsuAsync()
        if (binderReady) ShellSupervisorService.start(this)
    }
    private val stellarBinderListener = Stellar.OnBinderReceivedListener {
        binderReady = PrivService.pick() != null
        refreshAuth()
        refreshKsuAsync()
        if (binderReady) ShellSupervisorService.start(this)
    }

    private fun onPermissionResult(ok: Boolean) {
        authorized = ok
        addLog(if (ok) "${PrivService.pick()?.label ?: "Backend"} authorized" else "permission denied")
        if (ok) refreshKsuAsync()
    }

    override fun onResume() {
        super.onResume()
        pairingHelperEnabled = isPairingAccessibilityEnabled()
    }

    override fun onStart() {
        super.onStart()
        pairingHelperEnabled = isPairingAccessibilityEnabled()
        tryDoorConnect()
        if (true) return // RM12 Root: no automatic check against the upstream project's releases
        if (updateCheckedThisForeground) return
        updateCheckedThisForeground = true
        if (updateDialogVisible || updateDownloading) return
        lifecycleScope.launch {
            when (val result = runCatching {
                UpdateChecker.check(applicationContext)
            }.getOrNull()) {
                is UpdateCheckResult.Available -> {
                    if (!updateDialogVisible) {
                        pendingUpdate = result.info
                        pendingApk = null
                        updateError = null
                        updateDialogVisible = true
                    }
                }
                else -> Unit
            }
        }
    }

    private fun checkForUpdatesManually() {
        if (updateDownloading) return
        Toast.makeText(this, getString(R.string.checking_updates), Toast.LENGTH_SHORT).show()
        lifecycleScope.launch {
            when (val result = runCatching {
                UpdateChecker.check(applicationContext)
            }.getOrNull()) {
                is UpdateCheckResult.Available -> {
                    pendingUpdate = result.info
                    pendingApk = null
                    updateError = null
                    updateDialogVisible = true
                }
                UpdateCheckResult.UpToDate -> {
                    Toast.makeText(this@MainActivity, getString(R.string.up_to_date), Toast.LENGTH_SHORT).show()
                }
                else -> {
                    Toast.makeText(this@MainActivity, getString(R.string.update_check_failed), Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun openDroidspacesDialog() {
        if (droidspacesDownloading) return
        droidspacesDialogVisible = true
        droidspacesRelease = null
        droidspacesSavedPath = null
        droidspacesError = null
        loadDroidspacesRelease()
    }

    private fun loadDroidspacesRelease() {
        droidspacesLoading = true
        droidspacesError = null
        lifecycleScope.launch {
            runCatching { DroidspacesModule.latest() }
                .onSuccess { droidspacesRelease = it }
                .onFailure {
                    droidspacesError = it.message ?: getString(R.string.release_fetch_failed)
                }
            droidspacesLoading = false
        }
    }

    private fun downloadDroidspacesModule() {
        val release = droidspacesRelease ?: return
        if (droidspacesDownloading) return
        droidspacesDownloading = true
        droidspacesProgress = 0f
        droidspacesError = null
        lifecycleScope.launch {
            runCatching {
                DroidspacesModule.download(applicationContext, release) { progress ->
                    droidspacesProgress = progress
                }
            }.onSuccess {
                droidspacesSavedPath = it
            }.onFailure {
                droidspacesError = it.message ?: getString(R.string.download_failed)
            }
            droidspacesDownloading = false
        }
    }

    private fun formatSize(bytes: Long): String = when {
        bytes <= 0 -> getString(R.string.unknown_size)
        bytes >= 1024 * 1024 -> "%.2f MB".format(bytes / 1024.0 / 1024.0)
        else -> "%.0f KB".format(bytes / 1024.0)
    }

    override fun onStop() {
        updateCheckedThisForeground = false
        super.onStop()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        window.isNavigationBarContrastEnforced = false
        super.onCreate(savedInstanceState)
        Shizuku.addRequestPermissionResultListener(permissionListener)
        Shizuku.addBinderReceivedListenerSticky(binderListener)
        Stellar.addRequestPermissionResultListener(stellarPermissionListener)
        Stellar.addBinderReceivedListenerSticky(stellarBinderListener)
        binderReady = PrivService.pick() != null
        refreshAuth()
        antiRootGuard = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("antiroot_guard", true)
        softRebootAfter = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("soft_reboot_after", false)
        softRebootDelayMin = getSharedPreferences("pyb110", MODE_PRIVATE).getInt("soft_reboot_delay_min", 0)
        autoRootOnBoot = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean(AutoRootBootReceiver.KEY_ENABLED, false)
        autoRootRequested = intent?.getBooleanExtra(AutoRootBootReceiver.EXTRA_AUTO_ROOT, false) == true
        if (autoRootRequested) {
            addLog("Auto root on boot: starting")
        }
        StellarSettings.init(this)
        resetSteps()
        requestShellBinder()
        doorOpen = WirelessAdb.connected && WirelessAdb.port == DOOR_PORT
        tryDoorConnect()
        if (intent?.getBooleanExtra(PairingAccessibilityService.EXTRA_CONTINUE_SETUP, false) == true &&
            PairingAccessibilityService.setupActive(this) && !WirelessAdb.connected
        ) {
            startWirelessAdbPairing()
        }
        if (WirelessAdb.connected || PrivService.pick() != null) {
            ShellSupervisorService.start(this)
        }
        val adbPairingPort = intent?.getIntExtra("adb_pairing_port", -1) ?: -1
        if (adbPairingPort > 0) {
            lifecycleScope.launch(Dispatchers.IO) {
                val ok = WirelessAdb.connect(applicationContext, "127.0.0.1", adbPairingPort)
                withContext(Dispatchers.Main) {
                    if (ok) {
                        addLog("Wireless ADB connected (port $adbPairingPort)")
                        binderReady = true
                        authorized = true
                        AdbPairingService.cancel(this@MainActivity)
                        maybeContinueSetup()
                    } else {
                        addLog("Wireless ADB connection failed (port $adbPairingPort)")
                    }
                }
            }
        }
        unloadGuard = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("unload_guard", true)
        susfsSupport = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("susfs_support", false)
        vfsSupport = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("vfs_support", false)
        val savedManager = getSharedPreferences("pyb110", MODE_PRIVATE).getString("manager", null)
        manager = runCatching { ManagerKind.valueOf(savedManager ?: "") }.getOrDefault(ManagerKind.KERNELSU)
        kernelVersion = runCatching { android.system.Os.uname().release }.getOrDefault(getString(R.string.unknown))
        val mapped = PROFILE_BY_RELEASE[kernelVersion] ?: ExploitKind.UNSUPPORTED
        val resolved = if (isBlockedDevice())
            ExploitKind.UNSUPPORTED
        else if (mapped == ExploitKind.V2562 && !isV2562Device())
            ExploitKind.UNSUPPORTED
        else mapped
        exploit = when (resolved) {
            ExploitKind.CVE66118_HYPEROS4 -> resolveHyperOs4Variant()
            ExploitKind.CVE66118 -> resolveOnePlus13Variant()
            else -> resolved
        }
        // K80 was promoted to stable in 2.5.23 and must not be gated by the
        // experimental-only build flag. Keep the remaining unverified profiles
        // behind that flag.
        if (!BuildConfig.ALLOW_EXPERIMENTAL_PROFILES &&
            (exploit == ExploitKind.CVE66118_X8PROMAX ||
                exploit == ExploitKind.CVE66118_PADMINI ||
                exploit == ExploitKind.CVE66118_HYPEROS4)
        ) {
            exploit = ExploitKind.UNSUPPORTED
        }
        // The CVE61157 family invokes its native runner with a hardcoded
        // "ksu" argument.  Do not offer FinaSU/Next/etc. there until the
        // native chain accepts a selectable manager; otherwise the app
        // stages KernelSU while the UI claims another manager.
        if (isCve61157Family() &&
            !(exploit == ExploitKind.CVE61157) &&
            manager != ManagerKind.KERNELSU) {
            manager = ManagerKind.KERNELSU
        }
        // The X300 Ultra chain loads the LKM extracted from the selected
        // manager, so every manager is selectable; only the X300 Pro chain
        // still pairs its bundled KernelSU-Next image exclusively.  A fresh
        // X300 Ultra install defaults to Next because it has the longest
        // on-device record on this kernel.
        if (exploit == ExploitKind.V2562 && savedManager == null) {
            manager = ManagerKind.NEXT
        }
        if (exploit == ExploitKind.CVE61258_X300PRO) {
            manager = ManagerKind.NEXT
        }
        if (manager == ManagerKind.DYNAMIC && !supportsUniversal()) {
            manager = ManagerKind.KERNELSU
        }
        dynamicSwitching = manager == ManagerKind.DYNAMIC
        hotManager = if (dynamicSwitching) ManagerKind.KERNELSU else manager
        deviceModel = resolveDeviceName()
        refreshStaticStateAsync()
        refreshKsuAsync()
        setContent {
            CouiTheme(darkTheme = isSystemInDarkTheme()) {
                AppRoot()
            }
        }
    }

    /* ===== Root chrome ===== */

    @Composable
    private fun AppRoot() {
        val dark = CouiTheme.isDark
        val overlayVisible = showManual || showExtras || showFanLights
        BackHandler(
            enabled = aboutLicense != null || showManual || showExtras || showFanLights ||
                (tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES)
        ) {
            when {
                aboutLicense != null -> aboutLicense = null
                showManual -> showManual = false
                showFanLights -> showFanLights = false
                showExtras -> showExtras = false
                tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES -> aboutPage = AboutPage.HOME
            }
        }
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                when {
                    showFanLights -> AppTopBar(stringResource(R.string.fl_title), onBack = { showFanLights = false })
                    showExtras -> AppTopBar(stringResource(R.string.extras), onBack = { showExtras = false })
                    showManual -> AppTopBar(stringResource(R.string.manual), onBack = { showManual = false })
                    tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES ->
                        AppTopBar(stringResource(R.string.licenses), onBack = { aboutPage = AboutPage.HOME })
                    else -> AppTopBar(
                        title = if (tab == AppTab.HOME) "RM12 Root" else stringResource(tab.labelRes),
                        large = tab == AppTab.HOME,
                        actions = if (tab == AppTab.LOGS) {
                            {
                                val label = stringResource(R.string.export_log)
                                TopAppBarButton(onClick = { shareCurrentLog() }) {
                                    AppIcon(Icons.Filled.Share, label, Modifier.size(24.dp))
                                }
                            }
                        } else {
                            null
                        }
                    )
                }
            },
            bottomBar = {
                if (!overlayVisible) {
                    AppBottomBar(selected = tab, onSelect = { tab = it })
                }
            }
        ) { inner ->
            Box(modifier = Modifier.fillMaxSize()) {
                AnimatedContent(
                    targetState = tab,
                    transitionSpec = {
                        val dir = if (targetState.ordinal >= initialState.ordinal) 1 else -1
                        (slideInHorizontally(tween(240)) { it / 4 * dir } + fadeIn(tween(240))) togetherWith
                            (slideOutHorizontally(tween(240)) { -it / 4 * dir } + fadeOut(tween(240)))
                    },
                    label = "tab",
                    modifier = Modifier.fillMaxSize()
                ) { current ->
                    when (current) {
                        AppTab.HOME -> HomeScreen(inner)
                        AppTab.LOGS -> LogScreen(inner)
                        AppTab.HISTORY -> HistoryScreen(inner)
                        AppTab.ABOUT -> AboutScreen(inner)
                    }
                }
                AnimatedVisibility(
                    visible = showManual,
                    enter = slideInHorizontally(tween(240)) { it } + fadeIn(tween(240)),
                    exit = slideOutHorizontally(tween(240)) { it } + fadeOut(tween(240))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(CouiTheme.colorScheme.background)
                            .pointerInput(Unit) { detectTapGestures { } }
                    ) {
                        ManualScreen(inner)
                    }
                }
                AnimatedVisibility(
                    visible = showExtras,
                    enter = slideInHorizontally(tween(240)) { it } + fadeIn(tween(240)),
                    exit = slideOutHorizontally(tween(240)) { it } + fadeOut(tween(240))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(CouiTheme.colorScheme.background)
                            .pointerInput(Unit) { detectTapGestures { } }
                    ) {
                        ExtrasScreen(inner)
                    }
                }
                AnimatedVisibility(
                    visible = showFanLights,
                    enter = slideInHorizontally(tween(240)) { it } + fadeIn(tween(240)),
                    exit = slideOutHorizontally(tween(240)) { it } + fadeOut(tween(240))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(CouiTheme.colorScheme.background)
                            .pointerInput(Unit) { detectTapGestures { } }
                    ) {
                        FanLightsScreen(inner)
                    }
                }
            }
        }
        UpdateDialog()
        DoorDialog()
        UpdateBlockDialog()
        ManagerDialog()
        HelperDialog()
        DroidspacesDialog()
        LicenseDetailDialog()

    }

    @Composable
    private fun AppTopBar(
        title: String,
        onBack: (() -> Unit)? = null,
        large: Boolean = false,
        actions: (@Composable androidx.compose.foundation.layout.RowScope.() -> Unit)? = null,
    ) {
        TopAppBar(
            title = {
                if (large) {
                    // 1.5x the PageTitle size, then trimmed to 90%: the home
                    // header is the app title. BasicText does not inherit the
                    // COUI content colour, so set it explicitly.
                    val style = rememberCouiTextStyle(CouiTextKind.PageTitle).copy(
                        fontSize = 43.sp,
                        lineHeight = 47.sp,
                        color = CouiTheme.colorScheme.onSurface
                    )
                    BasicText(
                        text = title,
                        style = style,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                } else {
                    Text(
                        text = title,
                        kind = CouiTextKind.Toolbar,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Start
                    )
                }
            },
            navigationIcon = { if (onBack != null) CouiBackButton(onBack) },
            actions = actions ?: {}
        )
    }

    @Composable
    private fun CouiBackButton(onBack: () -> Unit) {
        val backLabel = stringResource(R.string.back)
        if (Build.VERSION.SDK_INT >= 34) {
            TopAppBarButton(onClick = onBack) {
                AppIcon(CouiIcons.Back, backLabel, Modifier.size(24.dp))
            }
        } else {
            val dark = CouiTheme.isDark
            val source = remember { MutableInteractionSource() }
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CouiShape(24.dp, 2f))
                    .couiButtonFeedback(dark, source, true)
                    .clickable(source, indication = null, role = Role.Button, onClick = onBack)
                    .semantics { contentDescription = backLabel },
                contentAlignment = Alignment.Center
            ) {
                AppIcon(CouiIcons.Back, null, Modifier.size(24.dp))
            }
        }
    }

    @Composable
    private fun AppBottomBar(selected: AppTab, onSelect: (AppTab) -> Unit) {
        // Fixed bar, matching the original layout: the floating COUI material
        // looked different from the app's own screenshots.
        PlainBottomBar(selected = selected, onSelect = onSelect)
    }

    /* Floating bottom-bar material is unavailable on API 33, so use flat slots with the same COUI palette. */
    @Composable
    private fun PlainBottomBar(selected: AppTab, onSelect: (AppTab) -> Unit) {
        val dark = CouiTheme.isDark
        val scheme = CouiTheme.colorScheme
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(scheme.surface)
                .windowInsetsPadding(WindowInsets.navigationBars.only(WindowInsetsSides.Bottom))
                .height(64.dp)
                .selectableGroup(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppTab.entries.forEach { entry ->
                val source = remember { MutableInteractionSource() }
                val tint = if (entry == selected) scheme.accent else scheme.onSurfaceVariant
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(percent = 50))
                        .couiNavigationFeedback(dark, source)
                        .selectable(
                            selected = entry == selected,
                            interactionSource = source,
                            indication = null,
                            enabled = true,
                            role = Role.Tab
                        ) { onSelect(entry) }
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AppIcon(entry.icon, null, Modifier.size(24.dp), tint = tint)
                    Text(text = stringResource(entry.labelRes), kind = CouiTextKind.Category, color = tint)
                }
            }
        }
    }

    /* ===== Shared pieces ===== */

    @Composable
    private fun AppIcon(
        icon: ImageVector,
        contentDescription: String?,
        modifier: Modifier = Modifier,
        tint: Color = Color.Unspecified
    ) {
        val color = tint.takeOrElse {
            LocalCouiContentColor.current.takeOrElse { CouiTheme.colorScheme.onSurface }
        }
        Image(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = modifier,
            colorFilter = ColorFilter.tint(color)
        )
    }

    private fun itemDividerIndent(): Dp =
        CouiPageDefaults.rowPadding + CouiPageDefaults.iconSize + CouiPageDefaults.iconSpacing

    @Composable
    private fun Chevron() {
        val colors = CouiPageDefaults.themeColors()
        AppIcon(CouiIcons.Next, null, Modifier.padding(start = 4.dp).size(18.dp), tint = colors.summary)
    }

    /**
     * Shared settings row: icon + title + optional summary + trailing content.
     * Rows with a null onClick are read-only assemblies; the trailing control handles interaction.
     */
    @Composable
    private fun SettingItem(
        icon: ImageVector,
        title: String,
        summary: String? = null,
        enabled: Boolean = true,
        dark: Boolean = CouiTheme.isDark,
        modifier: Modifier = Modifier,
        onClick: (() -> Unit)? = null,
        trailing: @Composable () -> Unit = {}
    ) {
        val colors = CouiPageDefaults.themeColors()
        Item(
            modifier = modifier,
            icon = {
                AppIcon(
                    icon,
                    null,
                    Modifier.size(CouiPageDefaults.iconSize),
                    tint = if (enabled) colors.title else colors.disabled
                )
            },
            summary = if (summary == null) null else {
                {
                    Text(
                        text = summary,
                        kind = CouiTextKind.PreferenceSummary,
                        color = colors.summary,
                        textAlign = TextAlign.Start
                    )
                }
            },
            trailing = trailing,
            onClick = onClick,
            enabled = enabled,
            dark = dark
        ) {
            Text(
                text = title,
                kind = CouiTextKind.PreferenceTitle,
                color = if (enabled) colors.title else colors.disabled,
                textAlign = TextAlign.Start
            )
        }
    }

    @Composable
    private fun SettingSwitchItem(
        icon: ImageVector,
        title: String,
        checked: Boolean,
        onCheckedChange: (Boolean) -> Unit
    ) {
        SettingItem(
            icon = icon,
            title = title,
            onClick = { onCheckedChange(!checked) },
            trailing = {
                Switch(
                    checked = checked,
                    onCheckedChange = null,
                    onDragCheckedChange = null
                )
            }
        )
    }

    @Composable
    private fun CouiProgressBar(progress: Float) {
        val scheme = CouiTheme.colorScheme
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(scheme.onSurface.copy(alpha = 0.12f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress.coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .background(scheme.accent)
            )
        }
    }

    @Composable
    private fun DialogBody(text: String, monospace: Boolean = false) {
        val scheme = CouiTheme.colorScheme
        val style = rememberCouiTextStyle(CouiTextKind.Body).let {
            if (monospace) it.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp) else it
        }
        SelectionContainer {
            Box(modifier = Modifier.heightIn(max = 260.dp).verticalScroll(rememberScrollState())) {
                BasicText(
                    text = text,
                    style = style.copy(color = scheme.onSurface)
                )
            }
        }
    }

    @Composable
    private fun DialogLink(text: String, onClick: () -> Unit) {
        Text(
            text = text,
            kind = CouiTextKind.PreferenceTitle,
            color = CouiTheme.colorScheme.accent,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(vertical = 12.dp)
        )
    }

    /* ===== Dialogs ===== */

    @Composable
    private fun DroidspacesDialog() {
        val release = droidspacesRelease
        val savedPath = droidspacesSavedPath
        val scheme = CouiTheme.colorScheme
        val accent = scheme.accent
        val confirm = when {
            droidspacesDownloading -> CouiDialogAction(
                text = stringResource(R.string.droidspaces_downloading, (droidspacesProgress * 100).toInt()),
                onClick = {},
                enabled = false
            )
            droidspacesLoading -> CouiDialogAction(
                text = stringResource(R.string.close),
                onClick = { droidspacesDialogVisible = false }
            )
            release == null -> CouiDialogAction(
                text = stringResource(R.string.retry),
                onClick = { loadDroidspacesRelease() },
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            )
            savedPath != null -> CouiDialogAction(
                text = stringResource(R.string.open_kernelsu),
                onClick = {
                    droidspacesDialogVisible = false
                    launchManager()
                },
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            )
            else -> CouiDialogAction(
                text = stringResource(R.string.download),
                onClick = { downloadDroidspacesModule() },
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            )
        }
        val dismiss = if (droidspacesDownloading || droidspacesLoading) null else {
            CouiDialogAction(text = stringResource(R.string.close), onClick = { droidspacesDialogVisible = false })
        }
        Dialog(
            onDismissRequest = { if (!droidspacesDownloading) droidspacesDialogVisible = false },
            title = stringResource(R.string.droidspaces_module),
            confirmAction = confirm,
            dismissAction = dismiss,
            visible = droidspacesDialogVisible
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiDialogDefaults.contentPadding)
            ) {
                when {
                    droidspacesLoading -> Text(
                        text = stringResource(R.string.fetching_release),
                        kind = CouiTextKind.Body,
                        color = scheme.onSurfaceVariant,
                        textAlign = TextAlign.Start
                    )
                    release == null -> Text(
                        text = droidspacesError ?: stringResource(R.string.release_fetch_failed),
                        kind = CouiTextKind.Body,
                        color = scheme.onSurfaceVariant,
                        textAlign = TextAlign.Start
                    )
                    else -> {
                        Text(
                            text = stringResource(R.string.latest_version, release.version),
                            kind = CouiTextKind.PreferenceTitle,
                            color = scheme.onSurface,
                            textAlign = TextAlign.Start
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = "${release.assetName} · ${formatSize(release.assetSize)}",
                            kind = CouiTextKind.PreferenceSummary,
                            color = scheme.onSurfaceVariant,
                            textAlign = TextAlign.Start
                        )
                        Spacer(Modifier.height(12.dp))
                        if (savedPath == null) {
                            DialogBody(if (release.changelog.isBlank()) stringResource(R.string.no_changelog) else release.changelog)
                        } else {
                            Text(
                                text = stringResource(R.string.saved_to),
                                kind = CouiTextKind.PreferenceSummary,
                                color = scheme.onSurfaceVariant,
                                textAlign = TextAlign.Start
                            )
                            Spacer(Modifier.height(4.dp))
                            SelectionContainer {
                                BasicText(
                                    text = savedPath,
                                    style = rememberCouiTextStyle(CouiTextKind.Body).copy(
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 12.sp,
                                        color = scheme.onSurface
                                    )
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.droidspaces_flash_hint),
                                kind = CouiTextKind.Body,
                                color = scheme.onSurface,
                                textAlign = TextAlign.Start
                            )
                        }
                        droidspacesError?.let {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = it,
                                kind = CouiTextKind.Description,
                                color = Color(0xFFD32F2F),
                                textAlign = TextAlign.Start
                            )
                        }
                        if (droidspacesDownloading) {
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = stringResource(R.string.droidspaces_downloading, (droidspacesProgress * 100).toInt()),
                                kind = CouiTextKind.Body,
                                color = scheme.onSurface,
                                textAlign = TextAlign.Start
                            )
                            Spacer(Modifier.height(6.dp))
                            CouiProgressBar(droidspacesProgress)
                        }
                    }
                }
            }
        }
    }

    private fun installApk(file: File): Boolean {
        if (!packageManager.canRequestPackageInstalls()) {
            Toast.makeText(this, getString(R.string.allow_unknown_sources), Toast.LENGTH_LONG).show()
            runCatching {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                        Uri.parse("package:$packageName")
                    )
                )
            }
            return false
        }
        return runCatching {
            val uri = FileProvider.getUriForFile(this, "$packageName.fileprovider", file)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            startActivity(intent)
            true
        }.getOrElse {
            updateError = getString(R.string.installer_failed, it.message)
            false
        }
    }

    @Composable
    private fun UpdateDialog() {
        val info = pendingUpdate ?: return
        val scope = rememberCoroutineScope()
        val context = LocalContext.current
        val uriHandler = LocalUriHandler.current
        val scheme = CouiTheme.colorScheme
        val accent = scheme.accent
        Dialog(
            onDismissRequest = { if (!updateDownloading) updateDialogVisible = false },
            title = stringResource(R.string.update_found, info.version),
            confirmAction = CouiDialogAction(
                text = when {
                    updateDownloading -> stringResource(R.string.update_downloading, (updateProgress * 100).toInt())
                    pendingApk != null -> stringResource(R.string.install)
                    else -> stringResource(R.string.update_now)
                },
                onClick = {
                    val ready = pendingApk
                    if (ready != null) {
                        if (installApk(ready)) updateDialogVisible = false
                    } else {
                        updateDownloading = true
                        updateError = null
                        updateProgress = 0f
                        scope.launch {
                            val result = runCatching {
                                UpdateChecker.download(context, info) { p -> updateProgress = p }
                            }
                            updateDownloading = false
                            result.onSuccess { file ->
                                if (!UpdateChecker.verifySignature(context, file)) {
                                    file.delete()
                                    updateError = getString(R.string.signature_mismatch)
                                } else {
                                    pendingApk = file
                                    if (installApk(file)) updateDialogVisible = false
                                }
                            }.onFailure {
                                updateError = it.message ?: getString(R.string.download_failed)
                            }
                        }
                    }
                },
                enabled = !updateDownloading,
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            ),
            dismissAction = CouiDialogAction(
                text = stringResource(R.string.later),
                onClick = { updateDialogVisible = false },
                enabled = !updateDownloading
            ),
            visible = updateDialogVisible
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiDialogDefaults.contentPadding)
            ) {
                Text(
                    text = stringResource(R.string.version_source, BuildConfig.VERSION_NAME, info.source),
                    kind = CouiTextKind.PreferenceSummary,
                    color = scheme.onSurfaceVariant,
                    textAlign = TextAlign.Start
                )
                if (updateDownloading) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.update_downloading, (updateProgress * 100).toInt()),
                        kind = CouiTextKind.Body,
                        color = scheme.onSurface,
                        textAlign = TextAlign.Start
                    )
                    Spacer(Modifier.height(6.dp))
                    CouiProgressBar(updateProgress)
                } else {
                    Spacer(Modifier.height(12.dp))
                    DialogBody(if (info.changelog.isBlank()) stringResource(R.string.no_changelog) else info.changelog)
                    updateError?.let {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = it,
                            kind = CouiTextKind.Description,
                            color = Color(0xFFD32F2F),
                            textAlign = TextAlign.Start
                        )
                        DialogLink(stringResource(R.string.open_browser_download)) { uriHandler.openUri(info.pageUrl) }
                    }
                }
            }
        }
    }

    @Composable
    private fun LicenseDetailDialog() {
        val item = aboutLicense ?: return
        val context = LocalContext.current
        val uriHandler = LocalUriHandler.current
        val scheme = CouiTheme.colorScheme
        val accent = scheme.accent
        val contents = remember(item) {
            item.licenses.map { license ->
                val body = license.content?.takeIf { it.isNotBlank() }
                    ?: license.asset?.let { asset ->
                        runCatching {
                            context.assets.open(asset).bufferedReader().use { it.readText() }
                        }.getOrNull()
                    }
                license to body
            }
        }
        Dialog(
            onDismissRequest = { aboutLicense = null },
            title = item.name,
            confirmAction = CouiDialogAction(
                text = stringResource(R.string.close),
                onClick = { aboutLicense = null },
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            ),
            visible = true
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiDialogDefaults.contentPadding)
            ) {
                if (item.licenses.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        item.licenses.forEach { LicenseChip(it.name) }
                    }
                    Spacer(Modifier.height(12.dp))
                }
                SelectionContainer {
                    Box(modifier = Modifier.heightIn(max = 300.dp).verticalScroll(rememberScrollState())) {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            if (contents.isEmpty()) {
                                Text(
                                    text = stringResource(R.string.license_text_missing),
                                    kind = CouiTextKind.Body,
                                    color = scheme.onSurface,
                                    textAlign = TextAlign.Start
                                )
                            }
                            contents.forEach { (license, body) ->
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = license.name,
                                        kind = CouiTextKind.PreferenceTitle,
                                        color = accent,
                                        textAlign = TextAlign.Start
                                    )
                                    BasicText(
                                        text = body ?: stringResource(R.string.license_text_not_bundled),
                                        style = rememberCouiTextStyle(CouiTextKind.Body).copy(
                                            fontFamily = FontFamily.Monospace,
                                            fontSize = 12.sp,
                                            color = scheme.onSurface
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
                item.website?.let { url ->
                    DialogLink(stringResource(R.string.visit_homepage)) { uriHandler.openUri(url) }
                }
            }
        }
    }

    /* ===== Home ===== */

    @Composable
    private fun HomeScreen(inner: PaddingValues) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 4.dp,
                bottom = inner.calculateBottomPadding() + 8.dp
            )
        ) {
            item {
                StatusCard(granted = binderReady && authorized)
            }
            item {
                PrimaryActionCard()
            }
            if (!(binderReady && authorized)) {
                item {
                    BeforeStartCard()
                }
            }
            item {
                StepsCard()
            }
            item {
                DoorCard()
            }
            item {
                HomeEntriesCard()
            }
            item {
                InfoCard(
                    kernelVersion = kernelVersion,
                    exploitLabel = exploit.fullLabel,
                    deviceModel = deviceModel,
                    fingerprint = Build.FINGERPRINT,
                    selinux = selinuxText
                )
            }
        }
    }

    /** Bold circle + check, so the badge reads like the KernelSU one. */
    @Composable
    private fun StatusBadge(tint: Color, modifier: Modifier = Modifier) {
        Canvas(modifier) {
            val stroke = 12.dp.toPx()
            drawCircle(
                color = tint,
                radius = (size.minDimension - stroke) / 2f,
                style = Stroke(width = stroke)
            )
            val path = Path().apply {
                moveTo(size.width * 0.27f, size.height * 0.52f)
                lineTo(size.width * 0.43f, size.height * 0.68f)
                lineTo(size.width * 0.72f, size.height * 0.35f)
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
    }

    @Composable
    private fun StatusCard(granted: Boolean) {
        val dark = CouiTheme.isDark
        val colors = CouiPageDefaults.themeColors(dark)
        val backendName = if (WirelessAdb.connected && WirelessAdb.port == DOOR_PORT) "door" else PrivService.pick()?.label ?: "none yet"
        val green = if (dark) Color(0xFF1A3825) else Color(0xFFDFFAE4)
        val greenTint = Color(0xFF36D167)
        Group(colors = colors.copy(card = if (granted) green else colors.card)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    // KernelSU-style badge: the icon overhangs the card edge and
                    // gets clipped by the rounded corner.
                    .clip(CouiShape(28.dp, 2f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        // reserve the bottom-right icon's width so long English
                        // lines never run underneath it
                        .padding(start = 16.dp, top = 14.dp, end = 104.dp, bottom = 14.dp),
                    contentAlignment = Alignment.TopStart
                ) {
                    Column {
                        Text(
                            text = if (granted) stringResource(R.string.backend_authorized, backendName) else stringResource(R.string.backend_not_authorized, backendName),
                            kind = CouiTextKind.PageTitle,
                            color = colors.title,
                            textAlign = TextAlign.Start
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = if (granted) stringResource(R.string.connected_ready, backendName)
                            else stringResource(R.string.not_connected, backendName),
                            kind = CouiTextKind.Body,
                            color = colors.title,
                            textAlign = TextAlign.Start
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .offset(x = 13.dp, y = 19.dp),
                    contentAlignment = Alignment.BottomEnd
                ) {
                    StatusBadge(
                        tint = if (granted) greenTint else Color(0xFF9AA0A6),
                        modifier = Modifier.size(118.dp)
                    )
                }
            }
        }
    }

    @Composable
    private fun PrimaryActionCard() {
        val colors = CouiPageDefaults.themeColors()
        val scheme = CouiTheme.colorScheme
        val wirelessReady = WirelessAdb.connected
        val label = when {
            busy -> stringResource(R.string.running)
            !binderReady -> stringResource(R.string.one_click_root)
            !authorized -> stringResource(R.string.grant_shizuku)
            ksuActive -> stringResource(R.string.verify_or_reroot)
            else -> stringResource(R.string.one_click_root)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 0.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(0.5f)
                    .clip(CouiShape(28.dp, 2f))
                    .background(if (busy) colors.disabled else scheme.accent)
                    .clickable(enabled = !busy, role = Role.Button) {
                        startSetup()
                    }
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (wirelessReady) stringResource(R.string.wireless_adb_connected_button)
                    else stringResource(R.string.wireless_adb_button),
                    kind = CouiTextKind.SectionTitle,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
            }
            Box(
                modifier = Modifier
                    .weight(0.5f)
                    .clip(CouiShape(28.dp, 2f))
                    .background(if (busy) colors.disabled else scheme.accent)
                    .clickable(enabled = !busy, role = Role.Button) {
                        when {
                            !binderReady -> startSetup()
                            !authorized -> PrivService.request(REQ_SHIZUKU)
                            else -> runFlow()
                        }
                    }
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    kind = CouiTextKind.SectionTitle,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
            }
        }
    }

    @Composable
    private fun HomeEntriesCard() {
        Group {
            DropdownItem(
                icon = Icons.Filled.Tag,
                title = stringResource(R.string.root_manager),
                values = managerChoices(),
                selected = manager,
                label = { it.fullLabel }
            ) { selectManager(it) }
            Divider(startIndent = itemDividerIndent())
            SettingItem(
                icon = Icons.Filled.Air,
                title = stringResource(R.string.fl_title),
                onClick = { showFanLights = true },
                trailing = { Chevron() }
            )
            Divider(startIndent = itemDividerIndent())
            SettingItem(
                icon = Icons.Filled.Tune,
                title = stringResource(R.string.extras),
                onClick = { showExtras = true },
                trailing = { Chevron() }
            )
            Divider(startIndent = itemDividerIndent())
            SettingItem(
                icon = Icons.Filled.MenuBook,
                title = stringResource(R.string.manual),
                summary = stringResource(R.string.manual_summary),
                onClick = { showManual = true },
                trailing = { Chevron() }
            )
        }
    }

    @Composable
    private fun <T> DropdownItem(
        icon: ImageVector,
        title: String,
        values: List<T>,
        selected: T,
        label: (T) -> String,
        onSelect: (T) -> Unit
    ) {
        var expanded by remember { mutableStateOf(false) }
        val anchor = rememberCouiMenuAnchor()
        val colors = CouiPageDefaults.themeColors()
        Box {
            SettingItem(
                icon = icon,
                title = title,
                modifier = Modifier.couiMenuAnchor(anchor),
                trailing = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = label(selected),
                            kind = CouiTextKind.PreferenceValue,
                            color = colors.summary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Chevron()
                    }
                },
                onClick = { anchor.open { expanded = true } }
            )
            Menu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                items = values.map { CouiMenuItem(value = it, text = label(it), selected = it == selected) },
                onItemClick = { item ->
                    onSelect(item.value)
                    expanded = false
                },
                anchor = anchor
            )
        }
    }

    @Composable
    private fun InfoCard(
        kernelVersion: String,
        exploitLabel: String,
        deviceModel: String,
        fingerprint: String,
        selinux: String
    ) {
        val colors = CouiPageDefaults.themeColors()
        Group {
            SettingItem(Icons.Filled.DeveloperBoard, stringResource(R.string.kernel_version), summary = kernelVersion)
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingItem(Icons.Filled.BugReport, stringResource(R.string.exploit_method), summary = exploitLabel)
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingItem(Icons.Filled.Smartphone, stringResource(R.string.device_model), summary = deviceModel)
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingItem(Icons.Filled.Fingerprint, stringResource(R.string.system_fingerprint), summary = fingerprint)
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingItem(Icons.Filled.Security, stringResource(R.string.selinux_status), summary = selinux)
        }
        if (exploit == ExploitKind.V2562) {
            Group {
                SettingItem(
                    Icons.Filled.Warning,
                    stringResource(R.string.vivo_chain_warning_title),
                    summary = stringResource(R.string.vivo_chain_warning)
                )
            }
        }
        if (exploit == ExploitKind.CVE61258_X300PRO) {
            Group {
                SettingItem(
                    Icons.Filled.Warning,
                    stringResource(R.string.v2502_chain_warning_title),
                    summary = stringResource(R.string.v2502_chain_warning)
                )
            }
        }
    }

    /* ===== Extras ===== */

    @Composable
    private fun ExtrasScreen(inner: PaddingValues) {
        val colors = CouiPageDefaults.themeColors()
        LaunchedEffect(exploit) {
            if (!supportsUniversal()) {
                universalLoaded = false
                return@LaunchedEffect
            }
            val (rc, text) = withContext(Dispatchers.IO) {
                runRootCommand("cat /proc/kernelsu_manager", 20)
            }
            universalLoaded = rc == 0 && text.isNotEmpty()
            if (!universalLoaded) {
                addLog("Universal KO check failed: rc=$rc ${text.take(80)}")
            }
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 4.dp,
                bottom = inner.calculateBottomPadding() + 16.dp
            )
        ) {
            item {
                Group {
                    if (exploit != ExploitKind.UNSUPPORTED) {
                        if (!hidesOplusOnlyOptions()) {
                            SettingSwitchItem(
                                icon = Icons.Filled.NotificationsOff,
                                title = stringResource(R.string.after_root_disable_popup),
                                checked = antiRootGuard,
                                onCheckedChange = { updateAntiRootGuard(it) }
                            )
                            Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        }
                        SettingSwitchItem(
                            icon = Icons.Filled.RestartAlt,
                            title = stringResource(R.string.after_root_soft_reboot),
                            checked = softRebootAfter,
                            onCheckedChange = { updateSoftRebootAfter(it) }
                        )
                        if (softRebootAfter) {
                            val softRebootCtx = LocalContext.current
                            Divider(startIndent = itemDividerIndent(), color = colors.divider)
                            DropdownItem(
                                icon = Icons.Filled.Schedule,
                                title = stringResource(R.string.soft_reboot_time),
                                values = softRebootDelays,
                                selected = softRebootDelayMin,
                                label = { softRebootDelayLabel(softRebootCtx, it) },
                                onSelect = { updateSoftRebootDelay(it) }
                            )
                        }
                        SettingSwitchItem(
                            icon = Icons.Filled.PowerSettingsNew,
                            title = stringResource(R.string.auto_root_on_boot),
                            checked = autoRootOnBoot,
                            onCheckedChange = { updateAutoRootOnBoot(it) }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingItem(
                            icon = Icons.Filled.Wifi,
                            title = stringResource(R.string.wireless_adb_pairing),
                            summary = stringResource(R.string.wireless_adb_pairing_summary),
                            onClick = { startWirelessAdbPairing() }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingItem(
                            icon = Icons.Filled.Security,
                            title = stringResource(R.string.pairing_helper_title),
                            summary = stringResource(
                                if (pairingHelperEnabled) R.string.pairing_helper_enabled
                                else R.string.pairing_helper_disabled
                            ),
                            onClick = {
                                runCatching {
                                    startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                                }
                            }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        if (!hidesOplusOnlyOptions()) {
                            Divider(startIndent = itemDividerIndent(), color = colors.divider)
                            SettingSwitchItem(
                                icon = Icons.Filled.RemoveModerator,
                                title = stringResource(R.string.after_root_unload_guard),
                                checked = unloadGuard,
                                onCheckedChange = { updateUnloadGuard(it) }
                            )
                        }
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    }
                    if (supportsSusfs()) {
                        SettingSwitchItem(
                            icon = Icons.Filled.Extension,
                            title = stringResource(R.string.susfs_support),
                            checked = susfsSupport,
                            onCheckedChange = { updateSusfsSupport(it) }
                        )
                    }
                    if (exploit == ExploitKind.CVE61821) {
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingSwitchItem(
                            icon = Icons.Filled.AccountTree,
                            title = stringResource(R.string.vfs_support),
                            checked = vfsSupport,
                            onCheckedChange = { updateVfsSupport(it) }
                        )
                    }
                    if (supportsUniversal() && universalLoaded) {
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        DropdownItem(
                            icon = Icons.Filled.SwapHoriz,
                            title = stringResource(R.string.manager_hot_switch),
                            values = hotManagerChoices(),
                            selected = hotManager,
                            label = { it.fullLabel }
                        ) { target ->
                            hotManager = target
                            switchHotManager(target)
                        }
                    }
                }
            }
            item {
                hotSwitchError?.let {
                    Text(
                        text = it,
                        kind = CouiTextKind.Description,
                        color = Color(0xFFD32F2F),
                        textAlign = TextAlign.Start,
                        modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 6.dp)
                    )
                }
            }
            if (exploit == ExploitKind.CVE61821) {
                item {
                    Group {
                        SettingItem(
                            icon = Icons.Filled.Extension,
                            title = stringResource(R.string.droidspaces_support),
                            summary = stringResource(R.string.droidspaces_summary)
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingItem(
                            icon = Icons.Filled.Download,
                            title = stringResource(R.string.download_module),
                            onClick = { openDroidspacesDialog() },
                            trailing = { Chevron() }
                        )
                    }
                }
            }
        }
    }

    /* ===== Fan & lights ===== */

    private fun fanEffectLabel(key: String): String = when (key) {
        "steady" -> getString(R.string.fl_steady)
        "breathe" -> getString(R.string.fl_breathe)
        "flashing" -> getString(R.string.fl_flashing)
        "flow" -> getString(R.string.fl_flow)
        "burst_flash" -> getString(R.string.fl_burst)
        "audio_reactive" -> getString(R.string.fl_audio)
        else -> key
    }

    private fun fanColorLabel(key: String): String = when {
        key.startsWith("mix_color") -> getString(R.string.fl_mix, key.removePrefix("mix_color").toIntOrNull() ?: 0)
        else -> when (key) {
            "red" -> getString(R.string.fl_red)
            "rose" -> getString(R.string.fl_rose)
            "orange" -> getString(R.string.fl_orange)
            "yellow" -> getString(R.string.fl_yellow)
            "green_pure" -> getString(R.string.fl_bright_green)
            "green" -> getString(R.string.fl_green)
            "cyan" -> getString(R.string.fl_cyan)
            "blue" -> getString(R.string.fl_blue)
            "purple" -> getString(R.string.fl_purple)
            "white" -> getString(R.string.fl_white)
            "random_solid" -> getString(R.string.fl_random)
            "random_mix" -> getString(R.string.fl_random_mix)
            else -> key
        }
    }

    private fun customFanActive() = !fanChoice.off && fanChoice.mode == "pwm"

    /** The fan loop may have moved a stopped custom speed to a step; follow it. */
    private fun followFanTarget(st: FanLights.State) {
        if (customFanActive() && st.target.startsWith("level")) {
            fanChoice = FanLights.adoptTarget(this, st.target)
            addLog("Fan & lights: custom speed stopped the fan, now ${st.target}")
        }
    }

    private suspend fun refreshFanLights() {
        val (rc, out) = withContext(Dispatchers.IO) {
            val r = runRootCommand(FanLights.readScript(), 10)
            if (r.first == 0 && customFanActive()) {
                // The full read takes the adjusted speed; add the real one for custom speeds.
                val live = runRootCommand(FanLights.liveScript(true), 6)
                if (live.first == 0) r.first to (r.second + "\n" + live.second) else r
            } else r
        }
        val parsed = if (rc == 0) FanLights.parse(out) else null
        if (parsed != null) {
            fanState = parsed
            fanError = null
            followFanTarget(parsed)
        } else {
            fanError = getString(R.string.fl_need_root)
        }
    }

    private suspend fun refreshFanLive() {
        val st = fanState ?: return refreshFanLights()
        val (rc, out) = withContext(Dispatchers.IO) { runRootCommand(FanLights.liveScript(customFanActive()), 6) }
        if (rc == 0) {
            val next = FanLights.applyLive(fanState ?: st, out)
            fanState = next
            followFanTarget(next)
        }
    }

    private fun fanLightsAction(label: String, script: String?) {
        if (script == null) {
            addLog("Fan & lights: $label skipped (setting not found)")
            return
        }
        if (script.length > 3500) {
            // The adb door drops commands over 4096 bytes (with its wrapper) and never answers.
            addLog("Fan & lights: $label skipped (command too long: ${script.length})")
            fanError = getString(R.string.fl_need_root)
            return
        }
        lifecycleScope.launch {
            val (rc, out) = withContext(Dispatchers.IO) { runRootCommand(script, 15) }
            addLog("Fan & lights: $label rc=$rc ${out.take(80)}")
            if (rc != 0) fanError = getString(R.string.fl_need_root)
            refreshFanLights()
        }
    }

    private fun applyFanChoice(c: FanLights.FanChoice) {
        fanChoice = c
        FanLights.saveChoice(this, c)
        fanLightsAction("fan ${FanLights.target(c) ?: "auto"}", FanLights.applyScript(this, c))
    }

    /** Step slider: 0 = Auto (Red Magic), 1-5 = driver steps. Skips a no-change commit. */
    private fun commitFanNotch(raw: Int) {
        val n = raw.coerceIn(0, 5)
        val c = fanChoice
        if (c.off || c.mode == "pwm") return
        if (n == 0 && c.mode == "auto") return
        if (n > 0 && c.mode == "level" && c.level == n) return
        applyFanChoice(
            if (n == 0) c.copy(mode = "auto", notchMode = "auto")
            else c.copy(mode = "level", level = n, notchMode = "level")
        )
    }

    private fun commitFanPwm(raw: Int) {
        val v = raw.coerceIn(FanLights.PWM_MIN, FanLights.PWM_MAX)
        val c = fanChoice
        if (c.off || c.mode != "pwm" || c.pwm == v) return
        applyFanChoice(c.copy(pwm = v))
    }

    private fun fanNotchLabel(n: Int): String =
        if (n == 0) getString(R.string.fl_auto)
        else getString(R.string.fl_step, n, FanLights.levelRpm[n] ?: 0)

    private fun setBatteryLight(on: Boolean, effect: String, color: String) {
        val st = fanState ?: return
        fanState = st.copy(batteryOn = on, batteryEffect = effect, batteryColor = color)
        fanLightsAction("battery light $on $effect $color", FanLights.batteryScript(st.sceneJson, on, effect, color))
    }

    @Composable
    private fun FanSliderRow(
        title: String,
        value: String,
        enabled: Boolean,
        slider: @Composable () -> Unit
    ) {
        val colors = CouiPageDefaults.themeColors()
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    kind = CouiTextKind.PreferenceTitle,
                    color = if (enabled) colors.title else colors.disabled,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = value,
                    kind = CouiTextKind.PreferenceValue,
                    color = colors.summary,
                    maxLines = 1
                )
            }
            Box(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { slider() }
        }
    }

    @Composable
    private fun FanLightsScreen(inner: PaddingValues) {
        val colors = CouiPageDefaults.themeColors()
        LaunchedEffect(showFanLights) {
            if (!showFanLights) return@LaunchedEffect
            // Only while the app is on screen; a full read now and then, the speed every 2 s.
            this@MainActivity.repeatOnLifecycle(Lifecycle.State.RESUMED) {
                var n = 0
                while (true) {
                    if (n % 10 == 0) refreshFanLights() else refreshFanLive()
                    n++
                    delay(2000)
                }
            }
        }
        LaunchedEffect(showFanLights) {
            if (showFanLights) fanChoice = FanLights.choice(this@MainActivity)
        }
        val st = fanState
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 4.dp,
                bottom = inner.calculateBottomPadding() + 16.dp
            )
        ) {
            if (st == null) {
                item {
                    Text(
                        text = fanError ?: "…",
                        kind = CouiTextKind.Description,
                        color = colors.summary,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 12.dp)
                    )
                }
            } else {
                item {
                    Group {
                        val c = fanChoice
                        val fanOn = !c.off
                        SettingItem(
                            icon = Icons.Filled.Air,
                            title = stringResource(R.string.fl_fan),
                            summary = when {
                                st.guardHot -> stringResource(R.string.fl_guard_hot)
                                st.fallback && c.mode == "level" -> stringResource(R.string.fl_fallback, c.level)
                                else -> null
                            },
                            onClick = { applyFanChoice(c.copy(off = fanOn)) },
                            trailing = { Switch(checked = fanOn, onCheckedChange = null, onDragCheckedChange = null) }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingItem(
                            icon = Icons.Filled.Speed,
                            title = stringResource(R.string.fl_speed),
                            trailing = {
                                Text(
                                    text = st.fanRpm?.let { stringResource(R.string.fl_rpm, it) } ?: "–",
                                    kind = CouiTextKind.PreferenceValue,
                                    color = colors.summary,
                                    maxLines = 1
                                )
                            }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        val custom = c.mode == "pwm"
                        val notchNow = if (c.notchMode == "level") c.level else 0
                        var notchDrag by remember { mutableStateOf<Float?>(null) }
                        val notchShown = notchDrag?.roundToInt() ?: notchNow
                        val sliderScope = rememberCoroutineScope()
                        var notchJob by remember { mutableStateOf<Job?>(null) }
                        FanSliderRow(
                            title = stringResource(R.string.fl_steps),
                            value = fanNotchLabel(notchShown),
                            enabled = fanOn && !custom
                        ) {
                            Slider(
                                modifier = Modifier.fillMaxWidth(),
                                // The kit cancels its finish signal when the value passed in changes
                                // mid-gesture, so pass only the applied value and keep the drag for the label.
                                value = notchNow.toFloat(),
                                onValueChange = { v ->
                                    notchDrag = v
                                    notchJob?.cancel()
                                    notchJob = sliderScope.launch {
                                        delay(700)
                                        notchDrag = null
                                        commitFanNotch(v.roundToInt())
                                    }
                                },
                                valueRange = 0f..5f,
                                steps = 4,
                                showTickMarks = true,
                                enabled = fanOn && !custom,
                                onValueChangeFinished = {
                                    notchJob?.cancel()
                                    val n = (notchDrag ?: notchNow.toFloat()).roundToInt()
                                    notchDrag = null
                                    commitFanNotch(n)
                                }
                            )
                        }
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingSwitchItem(
                            icon = Icons.Filled.Tune,
                            title = stringResource(R.string.fl_custom),
                            checked = custom,
                            onCheckedChange = { on ->
                                applyFanChoice(if (on) c.copy(mode = "pwm") else c.copy(mode = c.notchMode))
                            }
                        )
                        if (custom) {
                            var pwmDrag by remember { mutableStateOf<Float?>(null) }
                            val pwmShown = pwmDrag?.roundToInt() ?: c.pwm
                            var pwmJob by remember { mutableStateOf<Job?>(null) }
                            FanSliderRow(
                                title = stringResource(R.string.fl_custom_speed),
                                value = stringResource(R.string.fl_percent, pwmShown),
                                enabled = fanOn
                            ) {
                                Slider(
                                    modifier = Modifier.fillMaxWidth(),
                                    value = c.pwm.toFloat(),
                                    onValueChange = { v ->
                                        val q = (v / 5f).roundToInt() * 5f
                                        pwmDrag = q
                                        pwmJob?.cancel()
                                        pwmJob = sliderScope.launch {
                                            delay(700)
                                            pwmDrag = null
                                            commitFanPwm(q.roundToInt())
                                        }
                                    },
                                    valueRange = FanLights.PWM_MIN.toFloat()..FanLights.PWM_MAX.toFloat(),
                                    steps = 15,
                                    enabled = fanOn,
                                    onValueChangeFinished = {
                                        pwmJob?.cancel()
                                        val v = (pwmDrag ?: c.pwm.toFloat()).roundToInt()
                                        pwmDrag = null
                                        commitFanPwm(v)
                                    }
                                )
                            }
                        }
                    }
                }
                item { SectionLabel(stringResource(R.string.fl_fan_light)) }
                item {
                    Group {
                        SettingSwitchItem(
                            icon = Icons.Filled.Lightbulb,
                            title = stringResource(R.string.fl_fan_light),
                            checked = st.fanLightOn,
                            onCheckedChange = { on ->
                                fanState = st.copy(fanLightOn = on)
                                fanLightsAction("fan light $on", FanLights.fanLightSwitchScript(on))
                            }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        DropdownItem(
                            icon = Icons.Filled.AutoAwesome,
                            title = stringResource(R.string.fl_effect),
                            values = FanLights.fanEffects,
                            selected = st.fanEffect,
                            label = { fanEffectLabel(it) }
                        ) { key ->
                            fanState = st.copy(fanEffect = key)
                            fanLightsAction("fan light effect $key", FanLights.fanEffectScript(key))
                        }
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        DropdownItem(
                            icon = Icons.Filled.Palette,
                            title = stringResource(R.string.fl_color),
                            values = FanLights.fanColors,
                            selected = st.fanColor,
                            label = { fanColorLabel(it) }
                        ) { key ->
                            fanState = st.copy(fanColor = key)
                            fanLightsAction("fan light colour $key", FanLights.fanColorScript(key))
                        }
                    }
                }
                if (st.batteryFound) item { SectionLabel(stringResource(R.string.fl_battery_light)) }
                if (st.batteryFound) item {
                    Group {
                        SettingSwitchItem(
                            icon = Icons.Filled.BatteryChargingFull,
                            title = stringResource(R.string.fl_battery_light),
                            checked = st.batteryOn,
                            onCheckedChange = { on -> setBatteryLight(on, st.batteryEffect, st.batteryColor) }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        DropdownItem(
                            icon = Icons.Filled.AutoAwesome,
                            title = stringResource(R.string.fl_effect),
                            values = FanLights.batteryEffects,
                            selected = st.batteryEffect,
                            label = { fanEffectLabel(FanLights.batteryEffectName(it)) }
                        ) { code -> setBatteryLight(st.batteryOn, code, st.batteryColor) }
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        DropdownItem(
                            icon = Icons.Filled.Palette,
                            title = stringResource(R.string.fl_color),
                            values = FanLights.batteryColors,
                            selected = st.batteryColor,
                            label = { fanColorLabel(FanLights.batteryColorName(it)) }
                        ) { code -> setBatteryLight(st.batteryOn, st.batteryEffect, code) }
                    }
                }
                fanError?.let { err ->
                    item {
                        Text(
                            text = err,
                            kind = CouiTextKind.Description,
                            color = Color(0xFFD32F2F),
                            textAlign = TextAlign.Start,
                            modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 6.dp)
                        )
                    }
                }
            }
        }
    }

    /* ===== Manual ===== */

    @Composable
    private fun ManualScreen(inner: PaddingValues) {
        val context = LocalContext.current
        val markdown = remember {
            runCatching {
                context.assets.open("manual.md").bufferedReader().use { it.readText() }
            }.getOrElse { "# Manual\n\nThe manual could not be loaded." }
        }
        val blocks = remember(markdown) { parseManualMarkdown(markdown) }
        val codeBackground = CouiTheme.colorScheme.onSurface.copy(alpha = 0.08f)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 16.dp,
                start = 20.dp,
                end = 20.dp,
                bottom = inner.calculateBottomPadding() + 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(blocks) { _, block ->
                MdBlockView(block, codeBackground)
            }
        }
    }

    /* ===== Logs ===== */

    @Composable
    private fun LogScreen(inner: PaddingValues) {
        val scheme = CouiTheme.colorScheme
        val state = logs.toList()
        if (state.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.no_logs),
                    kind = CouiTextKind.Body,
                    color = scheme.onSurfaceVariant
                )
            }
            return
        }
        val listState = rememberLazyListState()
        LaunchedEffect(state.size) {
            listState.scrollToItem(state.lastIndex)
        }
        val logStyle = rememberCouiTextStyle(CouiTextKind.Description).copy(
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
            lineHeight = 12.sp,
            letterSpacing = 0.sp,
            color = scheme.onSurface
        )
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 8.dp,
                bottom = inner.calculateBottomPadding() + 12.dp,
                start = 16.dp,
                end = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            items(state) { line -> BasicText(text = line, style = logStyle) }
        }
    }

    /* ===== History ===== */

    @Composable
    private fun HistoryScreen(inner: PaddingValues) {
        LaunchedEffect(Unit) { refreshHistory() }
        val entries = historyEntries
        val scheme = CouiTheme.colorScheme
        if (entries.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.no_history),
                    kind = CouiTextKind.Body,
                    color = scheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    top = inner.calculateTopPadding() + 4.dp,
                    bottom = inner.calculateBottomPadding() + 12.dp
                )
            ) {
                items(entries) { e ->
                    HistoryEntryCard(
                        entry = e,
                        onClick = {
                            val name = e.fileName
                            lifecycleScope.launch(Dispatchers.IO) {
                                val text = HistoryStore.read(applicationContext, name)
                                withContext(Dispatchers.Main) {
                                    historyDetailText = text
                                    historyDetail = e
                                }
                            }
                        },
                        onExport = { shareHistory(e) }
                    )
                }
            }
        }
        HistoryDetailDialog(
            entry = historyDetail,
            text = historyDetailText,
            onDismiss = { historyDetail = null },
            onDelete = {
                val name = historyDetail?.fileName
                if (name != null) {
                    lifecycleScope.launch(Dispatchers.IO) {
                        HistoryStore.delete(applicationContext, name)
                        withContext(Dispatchers.Main) {
                            historyDetail = null
                            refreshHistory()
                        }
                    }
                }
            }
        )
    }

    /* The export action slides out on the right; the card itself uses COUI card colors and list press feedback. */
    @Composable
    private fun HistoryEntryCard(entry: HistoryEntry, onClick: () -> Unit, onExport: () -> Unit) {
        val scheme = CouiTheme.colorScheme
        val colors = CouiPageDefaults.themeColors()
        val dark = CouiTheme.isDark
        val scope = rememberCoroutineScope()
        val offset = remember { Animatable(0f) }
        val density = LocalDensity.current
        val actionWidth = with(density) { 88.dp.toPx() }
        val source = remember { MutableInteractionSource() }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 12.dp)
        ) {
            val reveal = (-offset.value).coerceIn(0f, actionWidth)
            Box(
                modifier = Modifier.matchParentSize(),
                contentAlignment = Alignment.CenterEnd
            ) {
                Box(
                    modifier = Modifier
                        .width(with(density) { reveal.toDp() })
                        .fillMaxHeight()
                        .clipToBounds()
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .width(88.dp)
                            .fillMaxHeight()
                            .clip(CouiPageDefaults.shape)
                            .background(scheme.accent)
                            .clickable {
                                scope.launch { offset.animateTo(0f, tween(200)) }
                                onExport()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = stringResource(R.string.export), kind = CouiTextKind.PreferenceTitle, color = scheme.onAccent)
                    }
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer { translationX = offset.value }
                    .clip(CouiPageDefaults.shape)
                    .background(colors.card)
                    .couiButtonFeedback(dark, source, list = true)
                    .clickable {
                        if (offset.value < -1f) {
                            scope.launch { offset.animateTo(0f, tween(200)) }
                        } else {
                            onClick()
                        }
                    }
                    .pointerInput(entry.fileName) {
                        detectHorizontalDragGestures(
                            onDragEnd = {
                                val target = if (offset.value < -actionWidth / 2f) -actionWidth else 0f
                                scope.launch { offset.animateTo(target, tween(200)) }
                            },
                            onDragCancel = {
                                scope.launch { offset.animateTo(0f, tween(200)) }
                            },
                            onHorizontalDrag = { _, delta ->
                                scope.launch {
                                    offset.snapTo((offset.value + delta).coerceIn(-actionWidth, 0f))
                                }
                            }
                        )
                    }
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = entry.manager,
                            kind = CouiTextKind.PreferenceTitle,
                            color = colors.title,
                            maxLines = 1,
                            overflow = TextOverflow.Clip,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.basicMarquee()
                        )
                        Text(
                            text = entry.exploit,
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.summary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Start
                        )
                        Text(
                            text = entry.startTime,
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.summary,
                            maxLines = 1,
                            overflow = TextOverflow.Clip,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.basicMarquee()
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            val tagColors = listOf(
                                scheme.accent to scheme.onAccent,
                                scheme.accent.copy(alpha = 0.14f) to scheme.accent,
                                scheme.onSurface.copy(alpha = 0.08f) to scheme.onSurfaceVariant
                            )
                            historyTags(entry).forEachIndexed { index, tag ->
                                val (bg, fg) = tagColors.getOrElse(index) { tagColors.last() }
                                CouiStatusTag(label = tag, backgroundColor = bg, contentColor = fg)
                            }
                        }
                    }
                    Text(
                        text = historyValue(LocalContext.current, entry),
                        kind = CouiTextKind.PreferenceSummary,
                        color = colors.summary,
                        maxLines = 1,
                        overflow = TextOverflow.Clip,
                        textAlign = TextAlign.End,
                        modifier = Modifier.padding(start = 12.dp)
                    )
                    AppIcon(
                        CouiIcons.Next,
                        null,
                        Modifier.padding(start = 4.dp).size(18.dp),
                        tint = colors.summary
                    )
                }
            }
        }
    }

    @Composable
    private fun CouiStatusTag(label: String, backgroundColor: Color, contentColor: Color) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(backgroundColor)
                .padding(horizontal = 4.dp, vertical = 2.dp)
        ) {
            Text(
                text = label,
                kind = CouiTextKind.Category,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Clip
            )
        }
    }

    @Composable
    private fun HistoryDetailDialog(
        entry: HistoryEntry?,
        text: String,
        onDismiss: () -> Unit,
        onDelete: () -> Unit
    ) {
        var lastEntry by remember { mutableStateOf(entry) }
        if (entry != null) lastEntry = entry
        val displayEntry = lastEntry ?: return
        val scheme = CouiTheme.colorScheme
        Dialog(
            onDismissRequest = onDismiss,
            title = "${displayEntry.startTime}  ${displayEntry.manager}",
            confirmAction = CouiDialogAction(
                text = stringResource(R.string.ok),
                onClick = onDismiss,
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(scheme.accent)
            ),
            dismissAction = CouiDialogAction(text = stringResource(R.string.delete), onClick = onDelete),
            visible = entry != null
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiDialogDefaults.contentPadding)
            ) {
                SelectionContainer {
                    Box(modifier = Modifier.heightIn(max = 320.dp).verticalScroll(rememberScrollState())) {
                        BasicText(
                            text = if (text.isEmpty()) stringResource(R.string.no_logs) else text,
                            style = rememberCouiTextStyle(CouiTextKind.Body).copy(
                                fontFamily = FontFamily.Monospace,
                                fontSize = 12.sp,
                                lineHeight = 14.sp,
                                letterSpacing = 0.sp,
                                color = scheme.onSurface
                            )
                        )
                    }
                }
            }
        }
    }

    private fun historyTags(e: HistoryEntry): List<String> = listOfNotNull(
        e.model.takeIf { it.isNotBlank() },
        e.kernel.takeIf { it.isNotBlank() }?.substringBefore('-')
    )

    /* Right-swipe export: copy the run log to cache/export and open the
     * system share sheet through FileProvider. */
    private fun shareHistory(entry: HistoryEntry) {
        lifecycleScope.launch(Dispatchers.IO) {
            val text = HistoryStore.read(applicationContext, entry.fileName)
            val dir = File(cacheDir, "export").apply { mkdirs() }
            val out = File(dir, entry.fileName)
            out.writeText(text)
            val uri = runCatching {
                FileProvider.getUriForFile(
                    applicationContext,
                    "$packageName.fileprovider",
                    out
                )
            }.getOrNull()
            withContext(Dispatchers.Main) {
                if (uri == null) {
                    addLog("Failed to prepare log for sharing")
                    return@withContext
                }
                val send = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    putExtra(Intent.EXTRA_SUBJECT, "Shark-en log ${entry.startTime}")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                runCatching {
                    startActivity(Intent.createChooser(send, getString(R.string.export_log)))
                }.onFailure { addLog("Failed to open share sheet: $it") }
            }
        }
    }

    /** Share the live Logs tab contents; the tester-facing path until a dedicated report screen exists. */
    private fun shareCurrentLog() {
        val text = logs.joinToString("\n")
        if (text.isBlank()) {
            addLog("No log lines to export")
            return
        }
        lifecycleScope.launch(Dispatchers.IO) {
            val dir = File(cacheDir, "export").apply { mkdirs() }
            val out = File(dir, "shark-en-live-log-${System.currentTimeMillis()}.txt")
            out.writeText(text)
            val uri = runCatching {
                FileProvider.getUriForFile(
                    applicationContext,
                    "$packageName.fileprovider",
                    out
                )
            }.getOrNull()
            withContext(Dispatchers.Main) {
                if (uri == null) {
                    addLog("Failed to prepare log for sharing")
                    return@withContext
                }
                val send = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    putExtra(Intent.EXTRA_SUBJECT, "Shark-en live log")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                runCatching {
                    startActivity(Intent.createChooser(send, getString(R.string.export_log)))
                }.onFailure { addLog("Failed to open share sheet: $it") }
            }
        }
    }

    private fun historyValue(ctx: Context, e: HistoryEntry): String {
        val dur = e.durationMs?.let { String.format(java.util.Locale.US, "%.1fs", it / 1000.0) }
        return when {
            e.result == "SUCCESS" && dur != null -> ctx.getString(R.string.success_duration, dur)
            e.result == "SUCCESS" -> ctx.getString(R.string.success)
            e.result == "FAIL" && dur != null -> ctx.getString(R.string.failure_duration, dur)
            e.result == "FAIL" -> ctx.getString(R.string.failure)
            else -> ctx.getString(R.string.in_progress)
        }
    }

    /* ===== About ===== */

    @Composable
    private fun AboutScreen(inner: PaddingValues) {
        AnimatedContent(
            targetState = aboutPage,
            transitionSpec = {
                if (targetState == AboutPage.LICENSES) {
                    (slideInHorizontally(tween(240)) { it } + fadeIn(tween(240))) togetherWith
                        (slideOutHorizontally(tween(240)) { -it / 4 } + fadeOut(tween(240)))
                } else {
                    (slideInHorizontally(tween(240)) { -it / 4 } + fadeIn(tween(240))) togetherWith
                        (slideOutHorizontally(tween(240)) { it } + fadeOut(tween(240)))
                }
            },
            label = "aboutPage"
        ) { current ->
            if (current == AboutPage.HOME) {
                AboutHomeScreen(inner)
            } else {
                LicenseListScreen(inner)
            }
        }
    }

    @Composable
    private fun AboutHomeScreen(inner: PaddingValues) {
        val uriHandler = LocalUriHandler.current
        val colors = CouiPageDefaults.themeColors()
        val scheme = CouiTheme.colorScheme
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 4.dp,
                bottom = inner.calculateBottomPadding() + 12.dp
            )
        ) {
            item {
                Group {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.mipmap.ic_launcher_foreground),
                                contentDescription = "Shark-en",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(6.dp)
                            )
                        }
                        Text(
                            text = "Shark-en",
                            kind = CouiTextKind.SectionTitle,
                            color = colors.title
                        )
                        Text(
                            text = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.summary
                        )
                    }
                }
            }
            item {
                Group {
                    Item(
                        icon = {
                            AppIcon(Icons.Filled.Info, null, Modifier.size(20.dp), tint = scheme.accent)
                        },
                        onClick = { aboutPage = AboutPage.LICENSES }
                    ) {
                        Text(
                            text = stringResource(R.string.about_credit_note),
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.title,
                            textAlign = TextAlign.Start
                        )
                    }
                }
            }
            item {
                SectionLabel("Credits")
            }
            item {
                Group {
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "Shark-en",
                        summary = "The root tool this app is built on. By kpgc10kai and contributors. GPL-3.0",
                        onClick = { uriHandler.openUri("https://github.com/kpgc10kai/Shark-en") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "KernelSU",
                        summary = "Root manager, bundled unmodified (v3.3.1). By tiann (weishu) and contributors. GPL-3.0",
                        onClick = { uriHandler.openUri("https://github.com/tiann/KernelSU") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "CVE-2026-98260 root kit",
                        summary = "Original temporary-root work. By AzirX1337. MIT",
                        onClick = { uriHandler.openUri("https://github.com/AzirX1337/CVE-2026-98260-OnePlus16-PYB110-Jailbreak") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "YuKongA/CVE-2026-98260",
                        summary = "Reference work used by Shark-en. By YuKongA",
                        onClick = { uriHandler.openUri("https://github.com/YuKongA/CVE-2026-98260") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "Stellar",
                        summary = "Wireless debugging pairing and connection code. By roro2239",
                        onClick = { uriHandler.openUri("https://github.com/roro2239/Stellar") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "Shizuku API",
                        summary = "Remote process API. By RikkaApps. Apache-2.0",
                        onClick = { uriHandler.openUri("https://github.com/RikkaApps/Shizuku-API") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "COUI-Kit",
                        summary = "The interface kit. By ItosEO. MPL-2.0",
                        onClick = { uriHandler.openUri("https://github.com/ItosEO/COUI-Kit") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "susfs4ksu-lkm",
                        summary = "Kernel module shipped with the tool. By inforcqb. GPL-2.0",
                        onClick = { uriHandler.openUri("https://github.com/inforcqb/susfs4ksu-lkm") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "Hybrid Mount",
                        summary = "Kernel module shipped with the tool. By the Hybrid Mount project",
                        onClick = { uriHandler.openUri("https://github.com/Hybrid-Mount/meta-hybrid_mount") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "KernelSU-Next",
                        summary = "Supported manager and loader parts. By the KernelSU-Next project",
                        onClick = { uriHandler.openUri("https://github.com/KernelSU-Next/KernelSU-Next") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "AboutLibraries",
                        summary = "Licence list. By Mike Penz. Apache-2.0",
                        onClick = { uriHandler.openUri("https://github.com/mikepenz/AboutLibraries") },
                        trailing = { Chevron() }
                    )
                }
            }
            item {
                Group {
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = stringResource(R.string.view_source),
                        summary = stringResource(R.string.view_source_summary),
                        onClick = { uriHandler.openUri(PROJECT_URL) },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Forum,
                        title = stringResource(R.string.join_community),
                        summary = stringResource(R.string.join_telegram),
                        onClick = { uriHandler.openUri("https://t.me/kpgc10kai") },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.BugReport,
                        title = stringResource(R.string.feedback),
                        summary = stringResource(R.string.feedback_summary),
                        onClick = { uriHandler.openUri(PROJECT_URL) },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Refresh,
                        title = stringResource(R.string.check_updates),
                        summary = stringResource(R.string.current_version, BuildConfig.VERSION_NAME),
                        onClick = { checkForUpdatesManually() },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Copyright,
                        title = stringResource(R.string.licenses),
                        summary = stringResource(R.string.licenses_summary),
                        onClick = { aboutPage = AboutPage.LICENSES },
                        trailing = { Chevron() }
                    )
                }
            }
        }
    }

    @Composable
    private fun LicenseListScreen(inner: PaddingValues) {
        val context = LocalContext.current
        val libs by produceState(initialValue = Libs(emptyList(), emptySet()), context) {
            value = withContext(Dispatchers.IO) {
                runCatching {
                    val json = context.resources
                        .openRawResource(R.raw.aboutlibraries)
                        .bufferedReader()
                        .use { it.readText() }
                    Libs.Builder().withJson(json).build()
                }.getOrElse { Libs(emptyList(), emptySet()) }
            }
        }
        val localItems = remember {
            localLicenses.map { entry ->
                LicenseItem(
                    name = entry.title,
                    author = entry.summary,
                    website = entry.url,
                    licenses = listOf(
                        LicenseText(entry.licenseName, entry.url, asset = entry.asset)
                    )
                )
            }
        }
        val libraryItems = remember(libs) { libs.libraries.map { it.toLicenseItem() } }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 4.dp,
                bottom = inner.calculateBottomPadding() + 12.dp
            )
        ) {
            item { SectionLabel(stringResource(R.string.section_this_app)) }
            items(localItems) { item ->
                LicenseCard(item) { aboutLicense = item }
            }
            item {
                SectionLabel(
                    if (libraryItems.isEmpty()) stringResource(R.string.third_party_deps)
                    else stringResource(R.string.third_party_deps_count, libraryItems.size)
                )
            }
            items(libraryItems) { item ->
                LicenseCard(item) { aboutLicense = item }
            }
        }
    }

    @Composable
    private fun SectionLabel(text: String) {
        val colors = CouiPageDefaults.themeColors()
        Text(
            text = text,
            kind = CouiTextKind.GroupTitle,
            color = colors.summary,
            textAlign = TextAlign.Start,
            modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 12.dp, bottom = 4.dp)
        )
    }

    @Composable
    private fun LicenseChip(text: String) {
        val scheme = CouiTheme.colorScheme
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(scheme.accent.copy(alpha = 0.12f))
                .padding(horizontal = 8.dp, vertical = 2.dp)
        ) {
            Text(text = text, kind = CouiTextKind.Category, color = scheme.accent)
        }
    }

    @Composable
    private fun LicenseCard(item: LicenseItem, onClick: () -> Unit) {
        val colors = CouiPageDefaults.themeColors()
        val hasSummary = !item.author.isNullOrBlank() || item.licenses.isNotEmpty()
        Group {
            Item(
                onClick = onClick,
                summary = if (!hasSummary) null else {
                    {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            item.author?.takeIf { it.isNotBlank() }?.let { author ->
                                Text(
                                    text = author,
                                    kind = CouiTextKind.PreferenceSummary,
                                    color = colors.summary,
                                    textAlign = TextAlign.Start
                                )
                            }
                            if (item.licenses.isNotEmpty()) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    item.licenses.take(3).forEach { LicenseChip(it.name) }
                                }
                            }
                        }
                    }
                },
                trailing = {
                    item.version?.takeIf { it.isNotBlank() }?.let { version ->
                        Text(
                            text = version,
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.summary,
                            maxLines = 1
                        )
                    }
                }
            ) {
                Text(
                    text = item.name,
                    kind = CouiTextKind.PreferenceTitle,
                    color = colors.title,
                    textAlign = TextAlign.Start
                )
            }
        }
    }

    /* ===== RM12 Root additions ===== */

    private fun isKernelSuInstalled(): Boolean =
        runCatching { packageManager.getPackageInfo(ManagerKind.KERNELSU.pkg, 0); true }.getOrDefault(false)

    /** Copies the bundled, tested KernelSU manager out of the app and opens Android's install screen. */
    private fun installBundledKernelSu() {
        lifecycleScope.launch(Dispatchers.IO) {
            val file = runCatching {
                val dir = File(cacheDir, "update").apply { mkdirs() }
                val out = File(dir, "KernelSU.apk")
                assets.open(KSU_ASSET).use { input -> out.outputStream().use { input.copyTo(it) } }
                out
            }.getOrNull()
            withContext(Dispatchers.Main) {
                if (file == null) {
                    addLog("Could not unpack the bundled KernelSU")
                    Toast.makeText(this@MainActivity, "Could not unpack the built-in KernelSU", Toast.LENGTH_LONG).show()
                } else if (!installApk(file)) {
                    addLog("Allow installs from RM12 Root, then tap Install KernelSU again")
                    managerDialogVisible = true
                }
            }
        }
    }

    @Composable
    private fun ManagerDialog() {
        if (!managerDialogVisible) return
        Dialog(
            onDismissRequest = { managerDialogVisible = false },
            title = "Install KernelSU first",
            confirmAction = CouiDialogAction(
                text = "Install KernelSU",
                onClick = {
                    managerDialogVisible = false
                    installBundledKernelSu()
                }
            ),
            dismissAction = CouiDialogAction(
                text = "Not now",
                onClick = { managerDialogVisible = false }
            )
        ) {
            Column {
                Spacer(Modifier.height(12.dp))
                DialogBody(
                    "KernelSU is the app that manages root once the phone is rooted. It must be installed before rooting.\n\n" +
                        "RM12 Root carries the tested version (3.3.1). Tap Install KernelSU: the first time, Android asks you to allow installs from RM12 Root, then it shows the normal install screen.\n\n" +
                        "When it is installed, come back here and continue."
                )
            }
        }
    }

    private fun resetSteps() {
        steps.clear()
        stepTitles.forEach { steps.add(FlowStep(it, StepState.PENDING)) }
    }

    private fun setStep(index: Int, state: StepState, detail: String = "") {
        runOnUiThread {
            if (index in steps.indices) steps[index] = steps[index].copy(state = state, detail = detail)
        }
    }

    private fun backendPlain(): String = when {
        WirelessAdb.connected && WirelessAdb.port == DOOR_PORT -> "Connected through the door"
        WirelessAdb.connected -> "Connected through Wireless debugging"
        PrivService.pick() != null -> "Connected through ${PrivService.pick()?.label}"
        else -> "Not connected"
    }

    /**
     * Tries the fixed adb port on loopback. After a restart adbd can need a
     * while, so an auto-root start keeps trying for about a minute.
     */
    private fun tryDoorConnect() {
        if (WirelessAdb.connected || doorConnectRunning) return
        doorConnectRunning = true
        val tries = if (autoRootRequested) 30 else 2
        lifecycleScope.launch(Dispatchers.IO) {
            var ok = false
            for (i in 0 until tries) {
                if (WirelessAdb.connected) { ok = true; break }
                ok = WirelessAdb.connect(applicationContext, "127.0.0.1", DOOR_PORT)
                if (ok) break
                if (i == 0) {
                    exportPublicKey()
                    // Already rooted and allowed in the root manager: trust this app's key for the door.
                    val script = trustKeyScript(ownAdbPublicKey())
                    if (script.isNotEmpty()) runCatching {
                        val p = ProcessBuilder("/system/bin/su", "-c", script + "true").redirectErrorStream(true).start()
                        if (!p.waitFor(6, TimeUnit.SECONDS)) p.destroyForcibly()
                    }
                }
                delay(2000)
            }
            doorConnectRunning = false
            withContext(Dispatchers.Main) {
                if (ok) {
                    val viaDoor = WirelessAdb.port == DOOR_PORT
                    if (viaDoor && !doorOpen) addLog("Connected through the door (port $DOOR_PORT)")
                    doorOpen = viaDoor
                    binderReady = true
                    authorized = true
                    refreshKsuAsync()
                    maybeStartAutoRoot()
                } else if (autoRootRequested) {
                    addLog("Auto root: the door did not answer")
                    getSharedPreferences("pyb110", MODE_PRIVATE).edit()
                        .putBoolean(AutoRootBootReceiver.KEY_RUNNING, false).apply()
                }
            }
        }
    }

    private fun ownAdbPublicKey(): String = runCatching {
        StellarSettings.init(applicationContext)
        String(
            AdbKey(PreferenceAdbKeyStore(StellarSettings.getPreferences()), "stellar").adbPublicKey,
            Charsets.UTF_8
        ).trim('\u0000', ' ', '\n')
    }.getOrDefault("")

    private fun trustKeyScript(pub: String): String =
        if (pub.isNotEmpty() && !pub.contains('\''))
            "K=/data/misc/adb/adb_keys; touch \$K; grep -qF '${pub.substringBefore(' ')}' \$K || echo '$pub' >> \$K; " +
                "chown system:shell \$K; chmod 640 \$K; restorecon \$K; "
        else ""

    /** Writes this app's adb public key where a helper (or the user) can read it. */
    private fun exportPublicKey() {
        runCatching {
            val dir = getExternalFilesDir(null) ?: return
            val pub = ownAdbPublicKey()
            if (pub.isNotEmpty()) File(dir, "adb_pubkey.txt").writeText(pub + "\n")
        }
    }

    private fun readDoorProp(): Boolean = runCatching {
        val p = PrivService.newProcess(arrayOf("sh", "-c", "getprop persist.adb.tcp.port"), shizukuEnv(), "/")
        val out = p.getInputStream().bufferedReader().readText().trim()
        p.waitFor()
        out == DOOR_PORT.toString()
    }.getOrDefault(false)

    /** Opens or closes the door. Needs root, so it only works while rooted. */
    private fun setDoor(open: Boolean) {
        if (doorBusy) return
        doorBusy = true
        doorMessage = null
        lifecycleScope.launch(Dispatchers.IO) {
            val script = if (open) {
                val keyPart = trustKeyScript(ownAdbPublicKey())
                keyPart + "setprop persist.adb.tcp.port $DOOR_PORT && [ \"\$(getprop persist.adb.tcp.port)\" = $DOOR_PORT ]"
            } else {
                "setprop persist.adb.tcp.port '' && [ -z \"\$(getprop persist.adb.tcp.port)\" ]"
            }
            val (rc, out) = runRootCommand(script, 10)
            withContext(Dispatchers.Main) {
                doorBusy = false
                if (rc == 0) {
                    doorOpen = open
                    getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("door_asked", true).apply()
                    if (!open && autoRootOnBoot) updateAutoRootOnBoot(false)
                    doorMessage = if (open) "The door is open. It is used from the next restart on."
                    else "The door is closed. It stays closed from the next restart on."
                    addLog(if (open) "Door: opened (fixed adb port $DOOR_PORT, kept after restarts)" else "Door: closed")
                } else {
                    doorMessage = "Could not change the door. The phone must be rooted first, and this app must be allowed in the root manager."
                    addLog("Door change failed rc=$rc $out")
                }
            }
        }
    }

    private fun developerOptionsOn(): Boolean =
        Settings.Global.getInt(contentResolver, Settings.Global.DEVELOPMENT_SETTINGS_ENABLED, 0) == 1

    /** Shown until the app is connected: what a first-time user has to do before rooting. */
    @Composable
    private fun BeforeStartCard() {
        val colors = CouiPageDefaults.themeColors()
        val devOn = developerOptionsOn()
        Group {
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)) {
                Text(
                    text = "Before you start (first time only)",
                    kind = CouiTextKind.SectionTitle,
                    color = colors.title,
                    textAlign = TextAlign.Start
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = (if (devOn) "\u2713" else "\u25CB") + "  1. Turn on Developer options",
                    kind = CouiTextKind.Body,
                    color = if (devOn) Color(0xFF36D167) else colors.title,
                    textAlign = TextAlign.Start
                )
                if (!devOn) {
                    Text(
                        text = "      Settings > About phone > tap \"Build number\" 7 times. Rooting cannot start without it.",
                        kind = CouiTextKind.Description,
                        color = colors.title,
                        textAlign = TextAlign.Start
                    )
                    DialogLink("Open About phone") {
                        runCatching {
                            startActivity(Intent(Settings.ACTION_DEVICE_INFO_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "2. Tap One-click root",
                    kind = CouiTextKind.Body,
                    color = colors.title,
                    textAlign = TextAlign.Start
                )
                Text(
                    text = "      You switch on the RM12 Root helper once when Android asks. The app does the rest by itself: Wireless debugging, pairing, KernelSU and the root. Wi-Fi must be on.",
                    kind = CouiTextKind.Description,
                    color = colors.title,
                    textAlign = TextAlign.Start
                )
            }
        }
    }

    @Composable
    private fun StepsCard() {
        val colors = CouiPageDefaults.themeColors()
        Group {
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)) {
                Text(
                    text = "Steps",
                    kind = CouiTextKind.SectionTitle,
                    color = colors.title,
                    textAlign = TextAlign.Start
                )
                steps.forEachIndexed { i, st ->
                    Spacer(Modifier.height(8.dp))
                    val mark = when (st.state) {
                        StepState.PENDING -> "○"
                        StepState.RUNNING -> "…"
                        StepState.OK -> "✓"
                        StepState.FAIL -> "✗"
                    }
                    val tint = when (st.state) {
                        StepState.OK -> Color(0xFF36D167)
                        StepState.FAIL -> Color(0xFFD32F2F)
                        else -> colors.title
                    }
                    Text(
                        text = "$mark  ${i + 1}. ${st.title}",
                        kind = CouiTextKind.Body,
                        color = tint,
                        textAlign = TextAlign.Start
                    )
                    if (st.detail.isNotEmpty()) {
                        Text(
                            text = "      ${st.detail}",
                            kind = CouiTextKind.Description,
                            color = colors.title,
                            textAlign = TextAlign.Start
                        )
                    }
                }
            }
        }
    }

    @Composable
    private fun DoorCard() {
        val colors = CouiPageDefaults.themeColors()
        Group {
            SettingSwitchItem(
                icon = Icons.Filled.Tune,
                title = "Keep the door open",
                checked = doorOpen,
                onCheckedChange = { if (!ksuActive) doorMessage = "Root the phone first." else if (it) doorDialogVisible = true else setDoor(false) }
            )
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingSwitchItem(
                icon = Icons.Filled.PowerSettingsNew,
                title = "Auto root after restart",
                checked = autoRootOnBoot,
                onCheckedChange = {
                    if (it && !doorOpen) {
                        doorMessage = "Auto root needs the door. Turn on \"Keep the door open\" first."
                    } else updateAutoRootOnBoot(it)
                }
            )
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingSwitchItem(
                icon = Icons.Filled.Security,
                title = "Block system updates",
                checked = updatesBlocked,
                onCheckedChange = {
                    if (PrivService.pick() == null) doorMessage = "Connect first (One-click root)."
                    else if (it) updateBlockDialogVisible = true else setUpdateBlock(false)
                }
            )
            doorMessage?.let {
                Text(
                    text = it,
                    kind = CouiTextKind.Description,
                    color = colors.title,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }

    /** True when the phone's own updater app is switched off. */
    private fun readUpdateBlock(): Boolean = runCatching {
        val p = PrivService.newProcess(arrayOf("sh", "-c", "pm list packages -d 2>/dev/null"), shizukuEnv(), "/")
        val out = p.getInputStream().bufferedReader().readText()
        p.waitFor()
        out.lineSequence().any { it.trim() == "package:${UPDATE_PKGS.first()}" }
    }.getOrDefault(false)

    /**
     * Switches the REDMAGIC system updater (FOTA app + its helper) off or on.
     * Works through the adb connection, stays in force after restarts and needs no root to stay.
     * With root it also stops/starts the service that writes updates (until the next restart).
     */
    private fun setUpdateBlock(block: Boolean) {
        if (updateBlockBusy) return
        updateBlockBusy = true
        doorMessage = null
        lifecycleScope.launch(Dispatchers.IO) {
            val script = if (block) {
                UPDATE_PKGS.joinToString("; ") { "pm disable-user --user 0 $it" } +
                    "; settings put global ota_disable_automatic_update 1"
            } else {
                UPDATE_PKGS.joinToString("; ") { "pm enable --user 0 $it" }
            }
            runCatching {
                val p = PrivService.newProcess(arrayOf("sh", "-c", script), shizukuEnv(), "/")
                p.getInputStream().bufferedReader().readText()
                p.waitFor()
            }
            runCatching { runRootCommand(if (block) "setprop ctl.stop update_engine" else "setprop ctl.start update_engine", 6) }
            val now = readUpdateBlock()
            getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("block_updates", now).apply()
            withContext(Dispatchers.Main) {
                updateBlockBusy = false
                updatesBlocked = now
                doorMessage = when {
                    now == block && block -> "System updates are blocked. This stays after restarts until you switch it off."
                    now == block -> "System updates are allowed again."
                    else -> "Could not change the update block."
                }
                addLog("Update block: wanted=$block now=$now")
            }
        }
    }

    @Composable
    private fun UpdateBlockDialog() {
        if (!updateBlockDialogVisible) return
        Dialog(
            onDismissRequest = { updateBlockDialogVisible = false },
            title = "Block system updates?",
            confirmAction = CouiDialogAction(
                text = "Yes, block updates",
                onClick = {
                    updateBlockDialogVisible = false
                    setUpdateBlock(true)
                }
            ),
            dismissAction = CouiDialogAction(
                text = "No",
                onClick = { updateBlockDialogVisible = false }
            )
        ) {
            Column {
                Spacer(Modifier.height(12.dp))
                DialogBody(
                    "Rooting only works on the system version this phone has now. A system update would end it for good.\n\n" +
                        "YES: the phone's own updater is switched off. It no longer checks for, downloads or installs system updates. This stays after restarts.\n\n" +
                        "While blocked you also get no security fixes. Switch this off at any time to allow updates again."
                )
            }
        }
    }

    @Composable
    private fun DoorDialog() {
        if (!doorDialogVisible) return
        val scheme = CouiTheme.colorScheme
        Dialog(
            onDismissRequest = { doorDialogVisible = false },
            title = "Keep the door open?",
            confirmAction = CouiDialogAction(
                text = "Yes, keep it open",
                onClick = {
                    doorDialogVisible = false
                    setDoor(true)
                }
            ),
            dismissAction = CouiDialogAction(
                text = "No",
                onClick = {
                    doorDialogVisible = false
                    getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("door_asked", true).apply()
                }
            )
        ) {
            Column {
                Spacer(Modifier.height(12.dp))
                DialogBody(
                    "The door is a fixed debugging connection that this app uses to root the phone.\n\n" +
                        "YES (recommended): the door stays open for good, also after restarts. " +
                        "The app can then root again by itself, with no Wi-Fi, no pairing and no Wireless debugging. " +
                        "The door is also reachable from any Wi-Fi network the phone joins, but only devices holding a trusted key can use it.\n\n" +
                        "NO: nothing stays open. After every restart you turn on Wireless debugging and root from this app again.\n\n" +
                        "You can change this at any time on the main screen while the phone is rooted."
                )
            }
        }
    }

    private fun addLog(line: String) {
        Log.i("PYB110", line)
        val stamped = "${timeFmt.format(java.util.Date())}  $line"
        HistoryStore.append(stamped)
        runOnUiThread {
            logs.add(stamped)
            if (logs.size > 4000) logs.removeRange(0, logs.size - 4000)
        }
    }

    private fun refreshHistory() {
        lifecycleScope.launch(Dispatchers.IO) {
            val entries = HistoryStore.list(applicationContext)
            withContext(Dispatchers.Main) { historyEntries = entries }
        }
    }

    private fun refreshAuth() {
        authorized = PrivService.granted()
        maybeStartAutoRoot()
    }

    private fun maybeStartAutoRoot() {
        if (!autoRootRequested) return
        if (busy) return
        if (!binderReady || !authorized) return
        autoRootRequested = false
        autoRun = true
        addLog("Auto root on boot: running")
        runFlow()
    }

    private fun refreshKsuAsync() {
        if (PrivService.pick() == null) return
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val (active, se) = readDeviceState()
                val blocked = readUpdateBlock()
                withContext(Dispatchers.Main) {
                    updatesBlocked = blocked
                    ksuActive = active
                    selinuxText = se
                }
            } catch (t: Throwable) {
                // stay silent while the binder is not ready
            }
        }
    }

    private fun readDeviceState(): Pair<Boolean, String> {
        val p = PrivService.newProcess(
            arrayOf("sh", "-c", "if grep -qE '^kernels[uv] .* Live ' /proc/modules; then echo YES; elif timeout 3 su -c id 2>/dev/null | grep -q uid=0; then echo YES; else echo NO; fi; getenforce"),
            shizukuEnv(), "/"
        )
        val lines = p.getInputStream()
            .bufferedReader().readLines()
        p.waitFor()
        val active = lines.getOrNull(0)?.trim() == "YES"
        val se = mapSelinux(this, lines.getOrNull(1)?.trim().orEmpty())
        return active to se
    }

    private fun updateAntiRootGuard(value: Boolean) {
        antiRootGuard = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("antiroot_guard", value).apply()
        addLog("Anti-root guard: ${if (value) "on (stop riskdetect HAL; restored on reboot)" else "off"}")
    }

    private fun requestShellBinder() {
        lifecycleScope.launch(Dispatchers.IO) {
            val dir = getExternalFilesDir(null) ?: filesDir
            val result = runCatching {
                File(dir, "binder-request").writeText(System.currentTimeMillis().toString())
            }
            withContext(Dispatchers.Main) {
                addLog(
                    if (result.isSuccess) "Requested shell binder"
                    else "Shell binder request failed: ${result.exceptionOrNull()?.message}"
                )
            }
        }
    }

    private fun startWirelessAdbPairing() {
        StellarSettings.init(this)
        if (!isPairingAccessibilityEnabled()) {
            addLog("Pairing helper is not enabled")
            helperDialogVisible = true
            return
        }
        val wanted = mutableListOf<String>()
        if (Build.VERSION.SDK_INT >= 33) {
            wanted.add(Manifest.permission.POST_NOTIFICATIONS)
        }
        if (Build.VERSION.SDK_INT >= 37) {
            wanted.add("android.permission.ACCESS_LOCAL_NETWORK")
        }
        val missing = wanted.filter {
            checkSelfPermission(it) != PackageManager.PERMISSION_GRANTED
        }
        if (missing.isNotEmpty()) {
            addLog("Notification permission is required for the pairing code field")
            requestPermissions(missing.toTypedArray(), 1001)
            return
        }
        val notificationManager = getSystemService(android.app.NotificationManager::class.java)
        val notificationsEnabled = notificationManager.areNotificationsEnabled()
        val alertChannel = notificationManager.getNotificationChannel(
            AdbPairingService.alertNotificationChannel
        )
        val alertChannelBlocked =
            alertChannel != null && alertChannel.importance == android.app.NotificationManager.IMPORTANCE_NONE
        if (!notificationsEnabled || alertChannelBlocked) {
            addLog("Pairing notifications are disabled; cannot show the code field")
            android.app.AlertDialog.Builder(this)
                .setTitle(R.string.pairing_notification_required_title)
                .setMessage(R.string.pairing_notification_required_message)
                .setPositiveButton(R.string.pairing_notification_settings) { _, _ ->
                    runCatching {
                        startActivity(
                            Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                                .putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
                        )
                    }
                }
                .setNegativeButton(R.string.accessibility_prompt_skip, null)
                .show()
            return
        }
        addLog("Wireless ADB pairing: searching for the pairing service…")
        startForegroundService(AdbPairingService.startIntent(this))
        runCatching {
            startActivity(
                Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    // Lets Settings scroll to and highlight "Wireless debugging".
                    putExtra(":settings:fragment_args_key", "toggle_adb_wireless")
                }
            )
        }
    }

    /** One button for the whole first-time path: helper switch, pairing, KernelSU, root. */
    private fun startSetup() {
        if (binderReady && authorized) { runFlow(); return }
        if (!developerOptionsOn()) {
            Toast.makeText(this, "Turn on Developer options first: Settings > About phone > tap Build number 7 times.", Toast.LENGTH_LONG).show()
            return
        }
        PairingAccessibilityService.startSetup(this)
        startWirelessAdbPairing()
    }

    /** Connected during a guided setup: carry straight on with the root. */
    private fun maybeContinueSetup() {
        if (!PairingAccessibilityService.setupActive(this)) return
        if (busy || !binderReady || !authorized) return
        PairingAccessibilityService.stopSetup(this)
        addLog("Setup: connected, starting the root")
        runFlow()
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 1001 && PairingAccessibilityService.setupActive(this) &&
            grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }
        ) {
            startWirelessAdbPairing()
        }
    }

    private fun openHelperSettings() {
        runCatching {
            val comp = "$packageName/com.shark.kty.PairingAccessibilityService"
            startActivity(
                Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).apply {
                    putExtra(":settings:fragment_args_key", comp)
                    putExtra(":settings:show_fragment_args", android.os.Bundle().apply { putString(":settings:fragment_args_key", comp) })
                }
            )
        }
    }

    @Composable
    private fun HelperDialog() {
        if (!helperDialogVisible) return
        Dialog(
            onDismissRequest = { helperDialogVisible = false },
            title = "One switch, then it is automatic",
            confirmAction = CouiDialogAction(
                text = "Open",
                onClick = {
                    helperDialogVisible = false
                    openHelperSettings()
                }
            ),
            dismissAction = CouiDialogAction(
                text = "Not now",
                onClick = {
                    helperDialogVisible = false
                    PairingAccessibilityService.stopSetup(this)
                }
            )
        ) {
            Column {
                Spacer(Modifier.height(12.dp))
                DialogBody(
                    "Android only lets you switch this on yourself. On the next screen:\n\n" +
                        "1. Tap \"RM12 Root helper\"\n2. Switch it on\n3. Tap Allow\n\n" +
                        "The app then comes back by itself and does the rest: Wireless debugging, pairing, KernelSU and the root. Keep Wi-Fi on and do not touch the screen while it works.\n\n" +
                        "Greyed out (\"Controlled by Restricted Setting\")? Tap it once and OK, then Settings > Apps > RM12 Root > \u22EE > Allow restricted settings, and tap One-click root again."
                )
            }
        }
    }

    /** Installs the bundled KernelSU through the adb connection: no install screen, no extra permission. */
    private fun installKernelSuSilently(): Boolean = runCatching {
        val dir = getExternalFilesDir(null) ?: return false
        val out = File(dir, "KernelSU.apk")
        assets.open(KSU_ASSET).use { input -> out.outputStream().use { input.copyTo(it) } }
        val tmp = "/data/local/tmp/rm12root-ksu.apk"
        val p = PrivService.newProcess(
            arrayOf("sh", "-c", "cp '${out.absolutePath}' $tmp && pm install -r $tmp; rc=\$?; rm -f $tmp; exit \$rc"),
            shizukuEnv(), "/"
        )
        val text = p.getInputStream().bufferedReader().readText().trim()
        val rc = p.waitFor()
        out.delete()
        addLog("KernelSU install: rc=$rc $text")
        rc == 0
    }.getOrElse { addLog("KernelSU install failed: $it"); false }

    private fun isPairingAccessibilityEnabled(): Boolean {
        val enabled = runCatching {
            Settings.Secure.getString(
                contentResolver,
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            )
        }.getOrNull() ?: return false
        val target = "$packageName/com.shark.kty.PairingAccessibilityService"
        return enabled.split(':').any { it.equals(target, ignoreCase = true) }
    }

    private fun updateAutoRootOnBoot(value: Boolean) {
        autoRootOnBoot = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit()
            .putBoolean(AutoRootBootReceiver.KEY_ENABLED, value).apply()
        if (!value) {
            getSharedPreferences("pyb110", MODE_PRIVATE).edit()
                .putBoolean(AutoRootBootReceiver.KEY_RUNNING, false).apply()
        }
        addLog("Auto root on boot: ${if (value) "on" else "off"}")
        if (value) {
            // The helper connects as soon as it is enabled; mark this boot as
            // handled so it only starts a root run after the NEXT restart.
            val boot = Settings.Global.getInt(contentResolver, Settings.Global.BOOT_COUNT, -1)
            getSharedPreferences("pyb110", MODE_PRIVATE).edit().putInt("auto_root_boot_count", boot).commit()
        }
        // RM12 Root: the boot trigger is this app's accessibility helper (the
        // phone blocks normal boot start-up). Switch it on or off through the
        // connection, so the user has nothing to do in Settings.
        lifecycleScope.launch(Dispatchers.IO) {
            val c = "$packageName/com.shark.kty.PairingAccessibilityService"
            val script = if (value)
                "C='$c'; E=\$(settings get secure enabled_accessibility_services); " +
                    "case \"\$E\" in *\"\$C\"*) ;; null|'') settings put secure enabled_accessibility_services \"\$C\";; " +
                    "*) settings put secure enabled_accessibility_services \"\$E:\$C\";; esac; " +
                    "settings put secure accessibility_enabled 1; settings get secure enabled_accessibility_services | grep -qF \"\$C\""
            else
                "C='$c'; E=\$(settings get secure enabled_accessibility_services); " +
                    "N=\$(echo \"\$E\" | tr ':' '\\n' | grep -vxF \"\$C\" | grep -vx null | paste -sd: -); " +
                    "settings put secure enabled_accessibility_services \"\$N\"; true"
            val rc = runCatching {
                PrivService.newProcess(arrayOf("sh", "-c", script), shizukuEnv(), "/").waitFor()
            }.getOrDefault(-1)
            withContext(Dispatchers.Main) {
                if (value && rc != 0) {
                    doorMessage = "Could not switch on the start-up helper. Connect first, then try again."
                    addLog("Auto root helper enable failed rc=$rc")
                } else {
                    doorMessage = if (value) "Auto root is on. After a restart the phone roots itself in about a minute." else null
                }
                pairingHelperEnabled = isPairingAccessibilityEnabled()
            }
        }
    }

    private fun updateSoftRebootAfter(value: Boolean) {
        softRebootAfter = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("soft_reboot_after", value).apply()
        if (!value) {
            softRebootJob?.cancel()
            softRebootJob = null
        }
        addLog("Soft reboot after jailbreak: ${if (value) "on" else "off"}")
    }

    private fun updateSoftRebootDelay(minutes: Int) {
        softRebootDelayMin = minutes
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putInt("soft_reboot_delay_min", minutes).apply()
        addLog("Soft reboot time: ${softRebootDelayLabel(this, minutes)}")
    }

    private fun softRebootDelayLabel(ctx: Context, minutes: Int): String = when (minutes) {
        0 -> ctx.getString(R.string.soft_reboot_now)
        else -> ctx.getString(R.string.soft_reboot_in_min, minutes)
    }

    private fun updateUnloadGuard(value: Boolean) {
        unloadGuard = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("unload_guard", value).apply()
        addLog("Unload kernel security guard after jailbreak: ${if (value) "on" else "off"}")
    }

    private fun updateSusfsSupport(value: Boolean) {
        susfsSupport = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("susfs_support", value).apply()
        addLog("SUSFS support: ${if (value) "on (load ko after jailbreak)" else "off"}")
    }

    private fun updateVfsSupport(value: Boolean) {
        vfsSupport = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("vfs_support", value).apply()
        addLog("VFS support: ${if (value) "on (load hybridmount ko after jailbreak)" else "off"}")
    }

    private fun selectManager(kind: ManagerKind) {
        manager = kind
        dynamicSwitching = kind == ManagerKind.DYNAMIC
        if (dynamicSwitching) {
            hotManager = ManagerKind.KERNELSU
        }
        getSharedPreferences("pyb110", MODE_PRIVATE).edit()
            .putString("manager", kind.name)
            .putBoolean("dynamic_switching", dynamicSwitching)
            .apply()
        addLog(
            if (dynamicSwitching) "ROOT manager selected: Dynamic Switching (universal LKM, initial KernelSU)"
            else "ROOT manager selected: ${kind.fullLabel}"
        )
    }

    /**
     * Prefer the App's own KernelSU grant; fall back to Shizuku/Stellar.
     * The hot-switch card must not disappear just because the privileged
     * backend is not running while the App itself already has root.
     */
    private fun runRootCommand(script: String, timeoutSeconds: Long = 8): Pair<Int, String> {
        var directFailure: Pair<Int, String>? = null
        runCatching {
            val p = ProcessBuilder("/system/bin/su", "-c", script).redirectErrorStream(true).start()
            if (p.waitFor(timeoutSeconds, TimeUnit.SECONDS)) {
                val out = p.inputStream.bufferedReader().readText().trim()
                val result = p.exitValue() to out
                if (result.first == 0) return result
                directFailure = result
            } else {
                p.destroyForcibly()
                directFailure = -2 to "su timeout"
            }
        }
        val fallback = runCatching {
            val p = PrivService.newProcess(arrayOf("su", "-c", script), shizukuEnv(), "/")
            val out = p.getInputStream().bufferedReader().readText().trim()
            p.waitFor() to out
        }.getOrElse { -1 to (it.message ?: "root command failed") }
        return if (fallback.first == 0) fallback else (directFailure ?: fallback)
    }

    private fun switchHotManager(kind: ManagerKind) {
        if (hotSwitchBusy || kind == ManagerKind.DYNAMIC) return
        hotSwitchBusy = true
        lifecycleScope.launch(Dispatchers.IO) {
            val pkg = kind.pkg
            val appInfo = runCatching {
                packageManager.getPackageInfo(pkg, 0).applicationInfo
            }.getOrNull()
            if (appInfo == null) {
                withContext(Dispatchers.Main) {
                    hotSwitchBusy = false
                    addLog("Hot switch -> ${kind.fullLabel} failed: package not installed")
                }
                return@launch
            }
            val apk = appInfo.sourceDir
            val uid = appInfo.uid
            val script = "printf '%s %u %s' '$pkg' $uid '$apk' > /proc/kernelsu_manager"
            val (rc, out) = runRootCommand(script, 20)
            if (rc == 0) {
                runRootCommand("am force-stop '$pkg'", 10)
            }
            withContext(Dispatchers.Main) {
                hotSwitchBusy = false
                if (rc == 0) {
                    hotSwitchError = null
                    addLog("Hot switch -> ${kind.fullLabel} (rc=0)")
                    val intent = packageManager.getLaunchIntentForPackage(pkg)
                    if (intent != null) {
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED)
                        runCatching { startActivity(intent) }
                            .onFailure { addLog("Failed to open ${kind.fullLabel}: $it") }
                    } else {
                        addLog("Manager launch entry not found: $pkg")
                    }
                } else {
                    hotSwitchError = getString(R.string.switch_failed, rc, out.take(120))
                    addLog("Hot switch -> ${kind.fullLabel} failed rc=$rc ${out.take(120)}")
                }
            }
        }
    }

    private fun resolveDeviceName(): String {
        val marketName = when (Build.MANUFACTURER.orEmpty().lowercase()) {
            "xiaomi" -> getSystemProperty("ro.product.marketname")
            "oppo", "oneplus", "realme", "oplus" -> getSystemProperty("ro.vendor.oplus.market.name")
            "honor", "huawei" -> getSystemProperty("ro.config.marketing_name")
            "zte", "nubia" -> getSystemProperty("ro.vendor.product.ztename")
            else -> ""
        }.trim().takeIf {
            it.isNotEmpty() && !it.equals(Build.UNKNOWN, ignoreCase = true) && !it.equals("null", ignoreCase = true)
        }
        if (marketName != null) return marketName
        return buildString {
            append(Build.MANUFACTURER)
            if (!Build.BRAND.equals(Build.MANUFACTURER, ignoreCase = true)) append(" ").append(Build.BRAND)
            append(" ").append(Build.MODEL)
        }
    }

    private fun getSystemProperty(key: String): String = try {
        val props = Class.forName("android.os.SystemProperties")
        props.getMethod("get", String::class.java).invoke(null, key) as? String ?: ""
    } catch (t: Throwable) {
        ""
    }

    private fun refreshStaticStateAsync() {
        lifecycleScope.launch(Dispatchers.IO) {
            val raw = getSELinuxStatusRaw()
            withContext(Dispatchers.Main) { selinuxText = mapSelinux(this@MainActivity, raw) }
        }
    }

    private fun getSELinuxStatusRaw(): String = try {
        val process = ProcessBuilder("getenforce").start()
        val stdout = process.inputStream.bufferedReader().readText().trim()
        val stderr = process.errorStream.bufferedReader().readText().trim()
        val ok = process.waitFor() == 0
        if (ok) {
            when (stdout) {
                "Enforcing", "Permissive", "Disabled" -> stdout
                else -> "Unknown"
            }
        } else if (stderr.endsWith("Permission denied")) {
            "Enforcing"
        } else {
            "Unknown"
        }
    } catch (t: Throwable) {
        "Unknown"
    }

    private fun mapSelinux(ctx: Context, raw: String): String = when (raw) {
        "Enforcing" -> ctx.getString(R.string.selinux_enforcing)
        "Permissive" -> ctx.getString(R.string.selinux_permissive)
        "Disabled" -> ctx.getString(R.string.selinux_disabled)
        else -> ctx.getString(R.string.unknown)
    }

    private fun shizukuEnv(): Array<String> = arrayOf(
        "PATH=/system/bin:/system/xbin:/data/adb/ksu/bin",
        "HOME=/"
    )

    private fun launchManager() {
        val intent = packageManager.getLaunchIntentForPackage(manager.pkg)
        if (intent == null) {
            addLog("Manager launch entry not found: ${manager.pkg}")
            return
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED)
        runCatching { startActivity(intent) }
            .onFailure { addLog("Failed to open manager: $it") }
    }

    private fun runFlow() {
        busy = true
        resetSteps()
        val wasAuto = autoRun
        autoRun = false
        val softReboot = softRebootAfter
        val startedAt = System.currentTimeMillis()
        HistoryStore.start(applicationContext, manager.fullLabel, exploit.fullLabel, kernelVersion, deviceModel)
        lifecycleScope.launch(Dispatchers.IO) {
            var success = false
            var exit = -1
            try {
                setStep(0, StepState.RUNNING)
                if (exploit == ExploitKind.UNSUPPORTED) {
                    setStep(0, StepState.FAIL, "This system version is not supported: $kernelVersion")
                    withContext(Dispatchers.Main) {
                        android.widget.Toast.makeText(
                            applicationContext,
                            applicationContext.getString(R.string.unsupported_kernel, kernelVersion),
                            android.widget.Toast.LENGTH_LONG
                        ).show()
                    }
                    return@launch
                }
                setStep(0, StepState.OK, deviceModel)
                setStep(1, StepState.RUNNING)
                if (PrivService.pick() == null) {
                    setStep(1, StepState.FAIL, if (developerOptionsOn()) "No connection. Use First-time setup (Wireless debugging) once." else "Developer options are off. Turn them on first: Settings > About phone > tap Build number 7 times.")
                    addLog("No privileged backend (Stellar/Shizuku) running")
                    return@launch
                }
                val (alreadyActive, _) = readDeviceState()
                setStep(1, StepState.OK, backendPlain())
                setStep(2, StepState.RUNNING)
                if (manager == ManagerKind.KERNELSU && !isKernelSuInstalled()) {
                    setStep(2, StepState.RUNNING, "Installing KernelSU")
                    installKernelSuSilently()
                }
                val ksudPreflight = PrivService.newProcess(
                    arrayOf("sh", "-c",
                        "[ -n \"$(pm path '${manager.pkg}' 2>/dev/null)\" ] || [ -x /data/adb/ksu/bin/ksud ] || [ -x /data/adb/ksud ]"),
                    shizukuEnv(), "/"
                ).waitFor()
                if (ksudPreflight != 0) {
                    setStep(2, StepState.FAIL, "Install the ${manager.fullLabel} app first.")
                    if (manager == ManagerKind.KERNELSU) withContext(Dispatchers.Main) { managerDialogVisible = true }
                    addLog("Manager not installed: ${manager.pkg}. Install the manager APK first; ksud is executed from its APK, no bundled copy.")
                    return@launch
                }
                setStep(2, StepState.OK, manager.fullLabel)
                setStep(3, StepState.RUNNING, if (alreadyActive) "Root was already active; checking again" else "Takes up to a minute. Rarely the phone restarts by itself here: if so, open the app and try again.")
                val nativeDir = applicationInfo.nativeLibraryDir
                addLog("Starting ${exploit.fullLabel}")
                val cmd = when (exploit) {
                    ExploitKind.CVE61821 -> arrayOf(
                        when (kernelVersion) {
                            "6.18.21-android17-5-g284297031c53-abogki555938958-4k" ->
                                "$nativeDir/libk61821p.so"
                            "6.18.21-android17-5-g284297031c53-abogki553682993-4k" ->
                                "$nativeDir/libk61821p553.so"
                            "6.18.21-android17-5-g805aa6adea19-abogki576585092-4k" ->
                                "$nativeDir/libk61821g805.so"
                            "6.18.21-android17-5-g805aa6adea19-abogki565292102-4k" ->
                                "$nativeDir/libk61821g805b.so"
                            else -> "$nativeDir/libk61821.so"
                        },
                        "run"
                    )
                    ExploitKind.WACOM61821R -> arrayOf(
                        "$nativeDir/libk61821r.so",
                        "--mode=real_cred"
                    )
                    ExploitKind.CVE61269 -> arrayOf("$nativeDir/libk61269.so", "run")
                    ExploitKind.CVE61269_NOTE15 -> arrayOf("$nativeDir/libk61269.so", "run")
                    ExploitKind.CVE61238 -> arrayOf("$nativeDir/libk61238.so", "run")
                    ExploitKind.CVE61258 -> arrayOf("$nativeDir/libk61258.so", "run")
                    ExploitKind.V2562 -> arrayOf("$nativeDir/libv2562.so", "run")
                    ExploitKind.CVE61258_X300PRO -> arrayOf("$nativeDir/libv2502.so", "run")
                    ExploitKind.CVE66118 -> arrayOf("$nativeDir/libk66118.so", "run")
                    ExploitKind.CVE66118_X8PROMAX -> arrayOf("$nativeDir/libk66118.so", "run")
                    ExploitKind.CVE66118_X7PRO -> arrayOf("$nativeDir/libk66118.so", "run")
                    ExploitKind.CVE66118_F7 -> arrayOf("$nativeDir/libk66118.so", "run")
                    ExploitKind.CVE66118_PADMINI -> arrayOf("$nativeDir/libk66118.so", "run")
                    ExploitKind.CVE66118_HYPEROS4 -> arrayOf("$nativeDir/libk66118.so", "run")
                    ExploitKind.CVE66118_ANNIBALE -> arrayOf("$nativeDir/libk66118.so", "run")
                    ExploitKind.CVE61157 -> arrayOf("$nativeDir/libk61157.so", "ksu")
                    ExploitKind.CVE61157_K80 -> arrayOf("$nativeDir/libk61157k80.so", "ksu")
                    ExploitKind.CVE61157_ACE5 -> arrayOf("$nativeDir/libkace5.so", "ksu")
                    ExploitKind.CVE61157_FLOURITE -> arrayOf("$nativeDir/libflourite.so", "ksu")
                    ExploitKind.CVE61157_FLOURITE_308 -> arrayOf("$nativeDir/libflourite308.so", "ksu")
            ExploitKind.CVE61157_NOTE14PRO -> arrayOf("$nativeDir/libnote14pro.so", "ksu")
            ExploitKind.CVE61157_LAPIS -> arrayOf("$nativeDir/liblapis.so", "ksu")
            ExploitKind.CVE61157_PADGO2 -> arrayOf("$nativeDir/libpadgo2.so", "ksu")
            ExploitKind.CVE61157_XIAOMI14TPRO -> arrayOf("$nativeDir/libxiaomi14tpro.so", "ksu")
            ExploitKind.CVE61157_OP12G00D -> arrayOf("$nativeDir/libop12g00d.so", "ksu")
                    ExploitKind.UNSUPPORTED -> null
                } ?: run {
                    withContext(Dispatchers.Main) {
                        android.widget.Toast.makeText(
                            applicationContext,
                            applicationContext.getString(R.string.unsupported_kernel, kernelVersion),
                            android.widget.Toast.LENGTH_LONG
                        ).show()
                    }
                    return@launch
                }
                val rc = runStreaming(cmd, nativeDir)
                exit = rc
                addLog("exploit exit=$rc")
                val (active, se) = readDeviceState()
                success = rc == 0 && active
                setStep(3, if (rc == 0) StepState.OK else StepState.FAIL, if (rc == 0) "" else "The root tool stopped with code $rc. See the Logs tab.")
                setStep(4, if (active) StepState.OK else StepState.FAIL, if (active) "The phone is rooted until the next restart" else "Root did not come up")
                val doorNow = if (active) readDoorProp() else doorOpen
                val blockedNow = readUpdateBlock()
                runOnUiThread { updatesBlocked = blockedNow }
                if (active && blockedNow) runCatching { runRootCommand("setprop ctl.stop update_engine", 6) }
                val fanAfterRoot = FanLights.choice(this@MainActivity)
                if (active && FanLights.needsControl(fanAfterRoot)) runCatching {
                    val (frc, fout) = runRootCommand(FanLights.applyScript(this@MainActivity, fanAfterRoot), 10)
                    addLog("Fan control again after root (${FanLights.target(fanAfterRoot)}): rc=$frc $fout")
                }
                withContext(Dispatchers.Main) {
                    ksuActive = active
                    selinuxText = se
                    if (active) {
                        doorOpen = doorNow
                        val asked = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("door_asked", false)
                        if (!doorNow && !asked && !wasAuto) doorDialogVisible = true
                    }
                }
                addLog(if (active) "KernelSU module loaded" else "KernelSU module not loaded")
                if (active) {
                    // Issue #3: PROBE_TRACE can leave ftrace enlarged. Restore it
                    // after a successful run, but never block the flow on a
                    // manager root prompt: give it 3 seconds, then move on.
                    // The HONOR 600 runner restores the original per-CPU size
                    // before it parks, so leave the buffer alone there; resetting
                    // it to 1 here would undo that restore.
                    val plantRestoresTrace =
                        kernelVersion == "6.6.118-android15-8-gc901ea41aa32-ab15981388-4k"
                    val restoreTrace = "echo 0 > /sys/kernel/tracing/tracing_on 2>/dev/null; " +
                        (if (plantRestoresTrace) "" else
                            "echo 1 > /sys/kernel/tracing/buffer_size_kb 2>/dev/null; ") +
                        "echo 0 > /sys/kernel/debug/tracing/tracing_on 2>/dev/null; " +
                        (if (plantRestoresTrace) "" else
                            "echo 1 > /sys/kernel/debug/tracing/buffer_size_kb 2>/dev/null")
                    Thread {
                        val process = runCatching {
                            PrivService.newProcess(
                                arrayOf("su", "-c", restoreTrace),
                                shizukuEnv(), "/"
                            )
                        }.getOrNull()
                        if (process != null) {
                            val waiter = Thread { runCatching { process.waitFor() } }
                            waiter.start()
                            waiter.join(3000)
                            if (waiter.isAlive) {
                                addLog("ftrace restore timed out (approve root in the manager)")
                                runCatching { process.getInputStream().close() }
                            } else {
                                addLog("Restored ftrace state")
                            }
                        }
                    }.apply { isDaemon = true }.start()
                }
                if (rc == 0 && active && !wasAuto) {
                    // The root tool opens the root manager by itself: come back to this app.
                    runCatching {
                        PrivService.newProcess(
                            arrayOf("sh", "-c", "for d in 0 0.4 0.8 1.5; do sleep \$d; am start -a android.intent.action.MAIN -c android.intent.category.LAUNCHER -n $packageName/com.shark.kty.MainActivity >/dev/null 2>&1; done"),
                            shizukuEnv(), "/"
                        )
                    }
                }
                if (wasAuto) {
                    withContext(Dispatchers.Main) {
                        runCatching {
                            startActivity(
                                Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
                                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            )
                        }
                    }
                }
                if (softReboot && rc == 0 && active) {
                    val delayMin = softRebootDelayMin

                    softRebootJob?.cancel()
                    softRebootJob = lifecycleScope.launch(Dispatchers.IO) {
                        if (delayMin > 0) {
                            addLog("Jailbreak complete; restarting zygote in ${softRebootDelayLabel(this@MainActivity, delayMin)}")
                            delay(delayMin * 60_000L)
                        } else {
                            addLog("Jailbreak complete; restarting zygote")
                        }
                        val rebootRc = runCatching {
                            PrivService.newProcess(
                                arrayOf("su", "-c", "setprop ctl.restart zygote"),
                                shizukuEnv(), "/"
                            ).waitFor()
                        }.getOrDefault(-1)
                        if (rebootRc != 0) addLog("Soft reboot failed rc=$rebootRc")
                    }
                }
            } catch (t: Throwable) {
                addLog("ERROR: $t")
            } finally {
                HistoryStore.finish(success, exit, System.currentTimeMillis() - startedAt)
                getSharedPreferences("pyb110", MODE_PRIVATE).edit()
                    .putBoolean(AutoRootBootReceiver.KEY_RUNNING, false).apply()
                withContext(Dispatchers.Main) { busy = false }
            }
        }
    }

    private fun runStreaming(cmd: Array<String>, dir: String): Int {
        val susfsKo = if (exploit == ExploitKind.CVE61821) {
            "${applicationInfo.nativeLibraryDir}/libsusfs_guard_lkm.so"
        } else {
            "${applicationInfo.nativeLibraryDir}/libsusfs_guard_lkm_612.so"
        }
        val susfsActive = susfsSupport && supportsSusfs()
        val universal = dynamicSwitching && supportsUniversal()
        val initialManager = if (manager == ManagerKind.DYNAMIC) ManagerKind.KERNELSU else manager
        val env = shizukuEnv() + "PYB110_DIR=$dir" + "PYB110_MANAGER=${initialManager.manager}" +
            "PYB110_MANAGER_PKG=${initialManager.pkg}" +
            "PYB110_LATE_LOAD=1" +
            "PYB110_UNLOAD_GUARD=${if (unloadGuard) "1" else "0"}" +
            "PYB110_GATE=${if (isGateKernel()) "1" else "0"}" +
            "PYB110_SOFT_REBOOT=${if (softRebootAfter) "1" else "0"}" +
            "PYB110_DISABLE_ANTIROOT=${if (antiRootGuard) "1" else "0"}" +
            "PYB110_SUSFS=${if (susfsActive) "1" else "0"}" +
            "PYB110_VFS=${if (vfsSupport) "1" else "0"}" +
            "PYB110_UNIVERSAL=${if (universal) "1" else "0"}" +
            "PYB110_UNIVERSAL_KSUD=${applicationInfo.nativeLibraryDir}/libksud_universal.so" +
            "PYB110_FILES_DIR=${filesDir.absolutePath}" +
            "PYB110_SUSFS_KO=$susfsKo" +
            "PYB110_VFS_KO=${applicationInfo.nativeLibraryDir}/libhybridmount.so" +
            if (exploit == ExploitKind.CVE61157 || exploit == ExploitKind.CVE61157_K80 || exploit == ExploitKind.CVE61157_ACE5 || exploit == ExploitKind.CVE61157_FLOURITE || exploit == ExploitKind.CVE61157_FLOURITE_308 || exploit == ExploitKind.CVE61157_NOTE14PRO || exploit == ExploitKind.CVE61157_LAPIS || exploit == ExploitKind.CVE61157_PADGO2 || exploit == ExploitKind.CVE61157_XIAOMI14TPRO || exploit == ExploitKind.CVE61157_OP12G00D) "PAYLOAD_CMD=sh /data/local/tmp/ksu_stage.sh" else ""
        val p = PrivService.newProcess(cmd, env, dir)
        val out = p.getInputStream()
        val err = p.getErrorStream()
        val t1 = Thread {
            try {
                out.bufferedReader().forEachLine { addLog(it) }
            } catch (t: Throwable) {
                // stream closed by waitFor() cleanup
            }
        }.apply { isDaemon = true; start() }
        val t2 = Thread {
            try {
                err.bufferedReader().forEachLine { addLog(it) }
            } catch (t: Throwable) {
                // stream closed by waitFor() cleanup
            }
        }.apply { isDaemon = true; start() }
        var rc = -1
        val waiter = Thread { rc = p.waitFor() }.apply {
            isDaemon = true
            start()
        }
        // The 98260 chains normally finish in seconds; 120 s is a generous
        // upper bound for a slow boot and matches V2562's own ladder bound.
        waiter.join(120_000)
        val timedOut = waiter.isAlive
        if (timedOut) {
            addLog("exploit did not exit within 120s; temp root failed")
            runCatching { out.close() }
            runCatching { err.close() }
        }
        runCatching { out.close() }
        runCatching { err.close() }
        t1.join(2000)
        t2.join(2000)
        return if (timedOut) -1 else rc
    }

    override fun onDestroy() {
        Shizuku.removeRequestPermissionResultListener(permissionListener)
        Shizuku.removeBinderReceivedListener(binderListener)
        Stellar.removeRequestPermissionResultListener(stellarPermissionListener)
        Stellar.removeBinderReceivedListener(stellarBinderListener)
        super.onDestroy()
    }

    private enum class AppTab(val labelRes: Int, val icon: ImageVector) {
        HOME(R.string.tab_home, Icons.Filled.Home),
        LOGS(R.string.tab_logs, Icons.Filled.Notes),
        HISTORY(R.string.tab_history, Icons.Filled.History),
        ABOUT(R.string.tab_about, Icons.Filled.Info)
    }

    private enum class ExploitKind(val fullLabel: String) {
        CVE61821("CVE-2026-98260-6.18"),
        WACOM61821R("CVE-2026-99491-6.18 real_cred"),
        CVE61269("CVE-2026-98260-6.12.69"),
        CVE61269_NOTE15("CVE-2026-98260-6.12.69-Note15"),
        CVE61238("CVE-2026-98260-6.12.38"),
        CVE61258("CVE-2026-98260-6.12.58"),
        CVE61258_X300PRO("CVE-2026-98260-6.12.58-vivoX300Pro"),
        CVE66118("CVE-2026-98260-6.6.118"),
        V2562("CVE-2026-98260-6.12.58 vivo"),
        CVE66118_X8PROMAX("CVE-2026-98260-6.6.118-X8ProMax"),
        CVE66118_X7PRO("CVE-2026-98260-6.6.118-X7Pro"),
        CVE66118_F7("CVE-2026-98260-6.6.118-F7"),
        CVE66118_PADMINI("CVE-2026-98260-6.6.118-PadMini"),
        CVE66118_HYPEROS4("CVE-2026-98260-6.6.118-HyperOS4"),
        CVE66118_ANNIBALE("CVE-2026-98260-6.6.118-Annibale"),
        CVE61157("CVE-2026-98260-6.1.157"),
        CVE61157_K80("CVE-2026-98260-6.1.157-K80"),
        CVE61157_ACE5("CVE-2026-98260-6.1.157-Ace5/13R"),
        CVE61157_FLOURITE("CVE-2026-98260-6.1.157-flourite"),
        CVE61157_FLOURITE_308("CVE-2026-98260-6.1.157-flourite308"),
        CVE61157_NOTE14PRO("CVE-2026-98260-6.1.157-Note14Pro"),
        CVE61157_LAPIS("CVE-2026-98260-6.1.157-lapis"),
        CVE61157_PADGO2("CVE-2026-98260-6.1.157-PadGo2"),
        CVE61157_XIAOMI14TPRO("CVE-2026-98260-6.1.157-Xiaomi14TPro"),
        CVE61157_OP12G00D("CVE-2026-98260-6.1.157-OP12-g00d"),
        UNSUPPORTED("Unsupported device")
    }

    private enum class ManagerKind(val fullLabel: String, val pkg: String, val manager: String) {
        KERNELSU("KernelSU", "me.weishu.kernelsu", "kernelsu"),
        FINASU("FinaSU", "me.yuki.fina", "finasu"),
        NEXT("KernelSU Next", "com.rifsxd.ksunext", "next"),
        BAKASU("BakaSU", "com.resukisu.resukisu", "bakasu"),
        SUKISU("SukiSU Ultra", "com.sukisu.ultra", "sukisu"),
        YUKISU("YukiSU", "org.rouyashiki.yukisu", "yukisu"),
        NOVA("SukiSU Nova", "com.sukisu.nova", "nova"),
        DYNAMIC("Dynamic Switching", "me.weishu.kernelsu", "kernelsu")
    }

    private fun resolveOnePlus13Variant(): ExploitKind {
        val identity = "${Build.MODEL} ${Build.DEVICE} ${Build.PRODUCT}".uppercase()
        return if (identity.contains("X8") || identity.contains("X8PRO")) {
            ExploitKind.CVE66118_X8PROMAX
        } else {
            ExploitKind.CVE66118
        }
    }

    private fun resolveHyperOs4Variant(): ExploitKind {
        val identity = "${Build.MODEL} ${Build.DEVICE} ${Build.PRODUCT}".uppercase()
        return when {
            identity.contains("ANNIBALE") -> ExploitKind.CVE66118_ANNIBALE
            identity.contains("ONYX") || identity.contains("F7") -> ExploitKind.CVE66118_F7
            identity.contains("PAD MINI") || identity.contains("PADMINI") ||
                identity.contains("TURNER") -> ExploitKind.CVE66118_PADMINI
            identity.contains("RODIN") || identity.contains("X7") -> ExploitKind.CVE66118_X7PRO
            else -> ExploitKind.CVE66118_HYPEROS4
        }
    }

    /**
     * The 6.12.58 V2562 engine is layout-specific to the vivo V2562.
     * V2514 shares the same kernel release string but has a different timer /
     * cred layout; using the V2562 engine there ends in a timerqueue panic.
     */
    private fun isV2562Device(): Boolean =
        "${Build.MODEL} ${Build.DEVICE} ${Build.PRODUCT}".uppercase().contains("V2562")

    /**
     * Devices explicitly known to be unsafe with every mapped profile.
     * `kunzite` (Redmi Note 15 5G) shares a 6.6.118 release string with the
     * CVE66118 family but is not a supported target; selecting that engine
     * caused lag/reboots in #123.
     */
    private fun isBlockedDevice(): Boolean =
        "${Build.MODEL} ${Build.DEVICE} ${Build.PRODUCT}".uppercase().contains("KUNZITE")

    /** The CVE61157 native runners currently take a fixed "ksu" argument. */
    private fun isCve61157Family(): Boolean = exploit.name.startsWith("CVE61157")

    /** The OPPO anti-root actions are meaningless on the Xiaomi-port kernels. */
    private fun isXiaomiPortKernel(): Boolean =
        kernelVersion == "6.12.69-android16-6-g586bfab1b9c5-abogki536749445-4k" ||
            kernelVersion == "6.18.21-android17-5-g284297031c53-abogki555938958-4k"

    private fun hidesOplusOnlyOptions(): Boolean =
        isXiaomiPortKernel() || exploit == ExploitKind.V2562 || exploit == ExploitKind.CVE61258_X300PRO

    /** No gate kernels remain. */
    private fun isGateKernel(): Boolean = false

    private fun supportsUniversal(): Boolean =
        exploit == ExploitKind.CVE61821 ||
            exploit == ExploitKind.CVE61269 ||
            exploit == ExploitKind.CVE61238 ||
            exploit == ExploitKind.CVE61258

    private fun supportsSusfs(): Boolean =
        !isGateKernel() && exploit != ExploitKind.CVE66118 &&
            exploit != ExploitKind.V2562 &&
            exploit != ExploitKind.CVE61258_X300PRO &&
            exploit != ExploitKind.UNSUPPORTED

    private fun managerChoices(): List<ManagerKind> =
        when {
            // The X300 Ultra chain loads each manager's own LKM, so all of
            // them are offered.  Dynamic switching is the universal-LKM
            // feature and does not apply here.
            exploit == ExploitKind.V2562 ->
                ManagerKind.entries.filter { it != ManagerKind.DYNAMIC }
            // The X300 Pro chain still pairs its bundled Next image only.
            exploit == ExploitKind.CVE61258_X300PRO -> listOf(ManagerKind.NEXT)
            // The 6.1.157 runner can stage KernelSU, and the base OP12
            // variant can also stage FinaSU. Other 6.1.157 variants use
            // their own native libraries, which still hardcode KernelSU.
            isCve61157Family() ->
                if (exploit == ExploitKind.CVE61157)
                    listOf(ManagerKind.KERNELSU, ManagerKind.FINASU)
                else listOf(ManagerKind.KERNELSU)
            supportsUniversal() -> ManagerKind.entries
            else -> ManagerKind.entries.filter { it != ManagerKind.DYNAMIC }
        }

    private fun hotManagerChoices(): List<ManagerKind> =
        if (isCve61157Family())
            if (exploit == ExploitKind.CVE61157)
                listOf(ManagerKind.KERNELSU, ManagerKind.FINASU)
            else listOf(ManagerKind.KERNELSU)
        else ManagerKind.entries.filter { it != ManagerKind.DYNAMIC }

    companion object {
        private const val REQ_SHIZUKU = 1001
        private const val DOOR_PORT = 5555
        private val UPDATE_PKGS = listOf("com.zte.zdm", "com.zte.zdmdaemon")
        private const val KSU_ASSET = "kernelsu-v3.3.1.apk"
        private val PROFILE_BY_RELEASE: Map<String, ExploitKind> = mapOf(
            "6.18.21-android17-5-gf957accaf563-ab15926176-4k" to ExploitKind.CVE61821,
            "6.18.21-android17-5-g7fcbffcad3e1-ab16353812-4k" to ExploitKind.CVE61821,
            "6.18.21-android17-5-g5489049a8442-ab16881216-4k" to ExploitKind.WACOM61821R,
            "6.18.21-android17-5-g284297031c53-abogki555938958-4k" to ExploitKind.CVE61821,
            "6.18.21-android17-5-g284297031c53-abogki553682993-4k" to ExploitKind.CVE61821,
            "6.18.21-android17-5-g1d099fcb35e0-abogki540753930-4k" to ExploitKind.CVE61821,
            "6.18.21-android17-5-g805aa6adea19-abogki576585092-4k" to ExploitKind.CVE61821,
            "6.18.21-android17-5-g805aa6adea19-abogki565292102-4k" to ExploitKind.CVE61821,
            "6.18.21-android17-5-g73d8f0bd19e0-ab16191870-4k" to ExploitKind.CVE61821,
            "6.18.21-android17-5-gedb80646c73d-ab16663371-4k" to ExploitKind.CVE61821,
            "6.12.69-android16-6-g242e1a07f878-ab15865446-4k" to ExploitKind.CVE61269,
            "6.12.69-android16-6-g5fd39602326e-ab16372235-4k" to ExploitKind.CVE61269,
            "6.12.69-android16-6-g586bfab1b9c5-abogki536749445-4k" to ExploitKind.CVE61269,
            "6.12.69-android16-6-g014ca48a80ee-ab15889839-4k" to ExploitKind.CVE61269_NOTE15,
            "6.12.69-android16-6-g0a1dc0413ec7-ab16271006-4k" to ExploitKind.CVE61269_NOTE15,
            "6.12.30-android16-5-g6e872b4863d6-ab13847919-4k" to ExploitKind.CVE61269,
            "6.12.38-android16-5-g844001fb8721-ab14552068-4k" to ExploitKind.CVE61238,
            "6.12.58-android16-6-g7704a1ae279b-ab15213644-4k" to ExploitKind.CVE61258,
            "6.12.58-android16-6-g09eda8c8505a-ab15950084-4k" to ExploitKind.V2562,
            "6.12.58-android16-6-g7dd0640b94c9-abogki583693127-4k" to ExploitKind.CVE61258_X300PRO,
            "6.12.58-android16-6-g925a103d123c-ab15898589-4k" to ExploitKind.CVE61258,
            "6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-gf72a02f47f4b-abogki551678766-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-ge56cf6b09cca-ab15511674-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-g0908354dac1b-ab16143355-4k" to ExploitKind.CVE66118_HYPEROS4,
            "6.6.118-android15-8-gb1422e39c313-abogki552867473-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-gb9cc6ec16bc8-abogki536571621-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-gc901ea41aa32-ab15981388-4k" to ExploitKind.CVE66118,
            "6.6.127-android15-8-abA566BXXSFDZK1-4k" to ExploitKind.CVE66118,
            "6.6.127-android15-8-g94150e51ff28-ab16242081-4k" to ExploitKind.CVE66118,
            "6.1.157-android14-11-o-g3d5d51510424" to ExploitKind.CVE61157,
            "6.1.157-android14-11-o-ge6e1b4945763" to ExploitKind.CVE61157,
            "6.1.157-android14-11-o-g7cdd565ce1ed" to ExploitKind.CVE61157_ACE5,
            "6.1.157-android14-11-o-gaf313efe1149" to ExploitKind.CVE61157_ACE5,
            "6.1.157-android14-11-g14047afecd8b-ab16012876" to ExploitKind.CVE61157_FLOURITE,
            "6.1.157-android14-11-g78a0a76cd7b7-ab15497637" to ExploitKind.CVE61157_FLOURITE_308,
            "6.1.157-android14-11-g22bc711aead3-ab15897457" to ExploitKind.CVE61157_NOTE14PRO,
            "6.1.157-android14-11-gb3d4cdadf339-ab16160610" to ExploitKind.CVE61157_LAPIS,
            "6.1.157-android14-11-o-g0d62917f9b14" to ExploitKind.CVE61157_PADGO2,
            "6.1.157-android14-11-g2de7246565ac-mi" to ExploitKind.CVE61157_K80,
            "6.1.157-android14-11-g0baf70f2581d-ab15659624" to ExploitKind.CVE61157_XIAOMI14TPRO,
        )
    }
}



