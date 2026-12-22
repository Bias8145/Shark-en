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
import androidx.compose.foundation.border
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.foundation.layout.statusBars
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
import androidx.compose.ui.draw.shadow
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
import androidx.lifecycle.lifecycleScope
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
import com.itos.coui.layout.Group
import com.itos.coui.layout.Item
import com.itos.coui.menu.CouiMenuDefaults
import com.itos.coui.menu.CouiMenuItem
import com.itos.coui.menu.Menu
import com.itos.coui.menu.couiMenuAnchor
import com.itos.coui.menu.rememberCouiMenuAnchor
import com.itos.coui.navigation.CouiNavigationItem
import com.itos.coui.shape.CouiShape
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import com.itos.coui.text.rememberCouiTextStyle
import com.itos.coui.theme.CouiTheme
import com.itos.coui.theme.LocalCouiContentColor
import android.content.Context
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold as M3Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch as M3Switch
import androidx.compose.material3.Text as M3Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar as M3TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import com.shark.kty.ui.FalcateAnim
import com.shark.kty.ui.FalcateSpacing
import androidx.compose.foundation.shape.RoundedCornerShape
import com.shark.kty.ui.FalcateLottie
import androidx.compose.material3.FilterChip
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import android.content.ClipData
import android.content.ClipboardManager
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import com.shark.kty.ui.theme.FalcateTheme

// Split from MainActivity.kt for maintainability; UI only, same behavior.

    @Composable
    internal fun MainActivity.DroidspacesDialog() {
        val release = droidspacesRelease
        val savedPath = droidspacesSavedPath
        val scheme = CouiTheme.colorScheme
        val accent = scheme.accent
        val confirm = when {
            droidspacesDownloading -> M3DialogAction(
                text = stringResource(R.string.droidspaces_downloading, (droidspacesProgress * 100).toInt()),
                onClick = {},
                enabled = false
            )
            droidspacesLoading -> M3DialogAction(
                text = stringResource(R.string.close),
                onClick = { droidspacesDialogVisible = false }
            )
            release == null -> M3DialogAction(
                text = stringResource(R.string.retry),
                onClick = { loadDroidspacesRelease() } ,
                primary = true
            )
            savedPath != null -> M3DialogAction(
                text = stringResource(R.string.open_kernelsu),
                onClick = {
                    droidspacesDialogVisible = false
                    launchManager()
                } ,
                primary = true
            )
            else -> M3DialogAction(
                text = stringResource(R.string.download),
                onClick = { downloadDroidspacesModule() } ,
                primary = true
            )
        }
        val dismiss = if (droidspacesDownloading || droidspacesLoading) null else {
            M3DialogAction(text = stringResource(R.string.close), onClick = { droidspacesDialogVisible = false })
        }
        M3Dialog(
            onDismissRequest = { if (!droidspacesDownloading) droidspacesDialogVisible = false },
            title = stringResource(R.string.droidspaces_module),
            confirmAction = confirm,
            dismissAction = dismiss,
            visible = droidspacesDialogVisible
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    
            ) {
                when {
                    droidspacesLoading -> Text(
                        text = stringResource(R.string.fetching_release),
                        kind = CouiTextKind.Body,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Start
                    )
                    release == null -> Text(
                        text = droidspacesError ?: stringResource(R.string.release_fetch_failed),
                        kind = CouiTextKind.Body,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Start
                    )
                    else -> {
                        Text(
                            text = stringResource(R.string.latest_version, release.version),
                            kind = CouiTextKind.PreferenceTitle,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Start
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = "${release.assetName} · ${formatSize(release.assetSize)}",
                            kind = CouiTextKind.PreferenceSummary,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Start
                        )
                        Spacer(Modifier.height(12.dp))
                        if (savedPath == null) {
                            DialogBody(if (release.changelog.isBlank()) stringResource(R.string.no_changelog) else release.changelog)
                        } else {
                            Text(
                                text = stringResource(R.string.saved_to),
                                kind = CouiTextKind.PreferenceSummary,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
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
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Start
                            )
                        }
                        droidspacesError?.let {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = it,
                                kind = CouiTextKind.Description,
                                color = MaterialTheme.colorScheme.error,
                                textAlign = TextAlign.Start
                            )
                        }
                        if (droidspacesDownloading) {
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = stringResource(R.string.droidspaces_downloading, (droidspacesProgress * 100).toInt()),
                                kind = CouiTextKind.Body,
                                color = MaterialTheme.colorScheme.onSurface,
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

    @Composable
    internal fun MainActivity.UpdateDialog() {
        val info = pendingUpdate ?: return
        val scope = rememberCoroutineScope()
        val context = LocalContext.current
        val uriHandler = LocalUriHandler.current
        val scheme = CouiTheme.colorScheme
        val accent = scheme.accent
        M3Dialog(
            onDismissRequest = { if (!updateDownloading) updateDialogVisible = false },
            title = stringResource(R.string.update_found, info.version),
            confirmAction = M3DialogAction(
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
                enabled = !updateDownloading ,
                primary = true
            ),
            dismissAction = M3DialogAction(
                text = stringResource(R.string.later),
                onClick = { updateDialogVisible = false },
                enabled = !updateDownloading
            ),
            visible = updateDialogVisible
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    
            ) {
                Text(
                    text = stringResource(R.string.version_source, BuildConfig.VERSION_NAME, info.source),
                    kind = CouiTextKind.PreferenceSummary,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Start
                )
                if (updateDownloading) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.update_downloading, (updateProgress * 100).toInt()),
                        kind = CouiTextKind.Body,
                        color = MaterialTheme.colorScheme.onSurface,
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
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Start
                        )
                        DialogLink(stringResource(R.string.open_browser_download)) { uriHandler.openUri(info.pageUrl) }
                    }
                }
            }
        }
    }

    @Composable
    internal fun MainActivity.LicenseDetailDialog() {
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
        M3Dialog(
            onDismissRequest = { aboutLicense = null },
            title = item.name,
            confirmAction = M3DialogAction(
                text = stringResource(R.string.close),
                onClick = { aboutLicense = null } ,
                primary = true
            ),
            visible = true
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    
            ) {
                if (item.licenses.isNotEmpty()) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        item.licenses.forEach { LicenseChip(it.name) }
                    }
                    Spacer(Modifier.height(12.dp))
                }
                SelectionContainer {
                    Box(modifier = Modifier.heightIn(max = 300.dp).verticalScroll(rememberScrollState())) {
                        Column(verticalArrangement = Arrangement.spacedBy(FalcateSpacing.sectionGap)) {
                            if (contents.isEmpty()) {
                                Text(
                                    text = stringResource(R.string.license_text_missing),
                                    kind = CouiTextKind.Body,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Start
                                )
                            }
                            contents.forEach { (license, body) ->
                                Column(verticalArrangement = Arrangement.spacedBy(FalcateSpacing.chipGap)) {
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
    internal fun MainActivity.ManualScreen(inner: PaddingValues) {
        val context = LocalContext.current
        val markdown = remember {
            runCatching {
                context.assets.open("manual.md").bufferedReader().use { it.readText() }
            }.getOrElse { "# Manual\n\nThe manual could not be loaded." }
        }
        val blocks = remember(markdown) { parseManualMarkdown(markdown) }
        val codeBackground = MaterialTheme.colorScheme.surfaceContainerHigh
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + FalcateSpacing.screenTop,
                start = FalcateSpacing.screenInset,
                end = FalcateSpacing.screenInset,
                bottom = inner.calculateBottomPadding() + FalcateSpacing.screenBottomExtra
            ),
            verticalArrangement = Arrangement.spacedBy(FalcateSpacing.sectionGap)
        ) {
            item {
M3Group {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = FalcateSpacing.cardPaddingHorizontal, vertical = FalcateSpacing.cardPaddingVertical),
                        verticalArrangement = Arrangement.spacedBy(FalcateSpacing.chipGap)
                    ) {
                        PanelTitle(text = stringResource(R.string.manual))
                        Text(
                            text = stringResource(R.string.manual_summary),
                            kind = CouiTextKind.Description,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Start
                        )
                    }
                }
            }
            itemsIndexed(blocks) { _, block ->
                MdBlockView(block, codeBackground)
            }
        }
    }

    /* ===== Logs ===== */

    internal fun filterLogLines(lines: List<String>, query: String, level: String): List<String> =
        lines.filter { line ->
            (query.isBlank() || line.contains(query, ignoreCase = true)) &&
                when (level) {
                    "error" -> line.contains("error", true) || line.contains("fail", true)
                    "warning" -> line.contains("warn", true)
                    else -> true
                }
        }


    /** Best-effort parse of a history start time for the boot summary. */
    internal fun parseHistoryTimeMs(value: String): Long? {
        val patterns = listOf(
            "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm", "yyyy/MM/dd HH:mm:ss",
            "dd MMM yyyy HH:mm:ss", "dd MMM yyyy HH:mm", "MMM dd, yyyy HH:mm:ss",
            "yyyy-MM-dd'T'HH:mm:ss"
        )
        for (pattern in patterns) {
            val parsed = runCatching {
                java.text.SimpleDateFormat(pattern, java.util.Locale.US)
                    .apply { isLenient = false }
                    .parse(value.trim())?.time
            }.getOrNull()
            if (parsed != null) return parsed
        }
        return value.trim().toLongOrNull()?.takeIf { it > 1_000_000_000_000L }
    }

    internal fun filterHistoryEntries(entries: List<HistoryEntry>, result: String): List<HistoryEntry> =
        if (result == "all") entries else entries.filter { it.result == result }

    @OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
    @Composable
    internal fun MainActivity.LogScreen(inner: PaddingValues) {
        val scheme = CouiTheme.colorScheme
        val state = logs.toList()
        if (state.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(28.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .m3Tonal()
                        .background(MaterialTheme.colorScheme.surfaceContainer, MaterialTheme.shapes.extraLarge)
                        .padding(horizontal = 24.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(FalcateSpacing.rowGap)
                ) {
                    FalcateLottie(
                        anim = FalcateAnim.SEARCH,
                        modifier = Modifier.size(96.dp),
                        contentDescription = null,
                        reduceMotion = uiSettings.reduceAnimation
                    )
                    Text(text = stringResource(R.string.no_logs), kind = CouiTextKind.SectionTitle,
                        color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center)
                    M3Text(
                        text = stringResource(R.string.no_logs_summary),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
            return
        }
        var query by remember { mutableStateOf("") }
        var level by remember { mutableStateOf("all") }
        val filtered = filterLogLines(state, query, level)
        val listState = rememberLazyListState()
        ReportLargeTitleCollapse(listState)
        ScrollToTopOnReselect(AppTab.LOGS, listState)
        LaunchedEffect(filtered.size) {
            if (filtered.isNotEmpty()) listState.scrollToItem(filtered.lastIndex)
        }
        val logStyle = rememberCouiTextStyle(CouiTextKind.Description).copy(
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            lineHeight = 15.sp,
            letterSpacing = 0.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.88f)
        )
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + FalcateSpacing.screenTop,
                bottom = inner.calculateBottomPadding() + FalcateSpacing.screenBottomExtra,
                start = FalcateSpacing.screenInset,
                end = FalcateSpacing.screenInset
            ),
            verticalArrangement = Arrangement.spacedBy(FalcateSpacing.labelGap)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(FalcateSpacing.rowGap)) {
                    // iOS search: blue Cancel while active.
                    var searchFocused by remember { mutableStateOf(false) }
                    val focusManager = LocalFocusManager.current
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // iOS search field: gray rounded rect, magnifier,
                        // clear button while typing. No border, no shadow.
                        TextField(
                            value = query,
                            onValueChange = { query = it },
                            singleLine = true,
                            shape = RoundedCornerShape(10.dp),
                            placeholder = {
                                M3Text(
                                    stringResource(R.string.search_logs),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            },
                            leadingIcon = {
                                AppIcon(
                                    Icons.Filled.Search, null, Modifier.size(20.dp),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            },
                            trailingIcon = if (query.isNotEmpty()) {
                                {
                                    IconButton(
                                        onClick = { query = "" },
                                        modifier = Modifier.size(32.dp).clip(FalcateChipShape)
                                    ) {
                                        AppIcon(
                                            Icons.Filled.Close, null, Modifier.size(18.dp),
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            } else {
                                null
                            },
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                disabledIndicatorColor = Color.Transparent,
                                cursorColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.weight(1f)
                                .onFocusChanged { searchFocused = it.isFocused }
                        )
                        AnimatedVisibility(visible = searchFocused || query.isNotEmpty()) {
                            TextButton(
                                onClick = {
                                    query = ""
                                    focusManager.clearFocus()
                                }
                            ) {
                                M3Text(
                                    text = stringResource(R.string.search_cancel),
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                    IosSegmentedControl(
                        options = listOf(
                            "all" to stringResource(R.string.filter_all),
                            "error" to stringResource(R.string.filter_error),
                            "warning" to stringResource(R.string.filter_warning)
                        ),
                        selected = level,
                        onSelect = { level = it }
                    )
                }
            }
            if (filtered.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceContainer, MaterialTheme.shapes.extraLarge)
                            .padding(horizontal = 24.dp, vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(FalcateSpacing.rowGap)
                    ) {
                        FalcateLottie(
                            anim = FalcateAnim.SEARCH,
                            modifier = Modifier.size(96.dp),
                            contentDescription = null,
                            reduceMotion = uiSettings.reduceAnimation
                        )
                        Text(text = stringResource(R.string.no_logs), kind = CouiTextKind.SectionTitle,
                            color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center)
                        M3Text(
                            text = stringResource(R.string.no_logs_summary),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
            items(filtered) { line ->
                LogSwipeRow(line = line, logStyle = logStyle)
            }
        }
    }

    /**
     * Log row swipe actions (iOS style): swipe right copies the line,
     * swipe left exports the whole log. Row snaps back; nothing is
     * deleted and the root flow is untouched.
     */
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    internal fun MainActivity.LogSwipeRow(
        line: String,
        logStyle: androidx.compose.ui.text.TextStyle
    ) {
        val swipeHaptics = LocalHapticFeedback.current
        val dismissState = rememberSwipeToDismissBoxState(
            confirmValueChange = { value ->
                when (value) {
                    SwipeToDismissBoxValue.StartToEnd -> {
                        if (uiSettings.haptics) {
                            swipeHaptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                        val cm = getSystemService(ClipboardManager::class.java)
                        cm?.setPrimaryClip(ClipData.newPlainText("log", line))
                        Toast.makeText(this@LogSwipeRow, R.string.copied, Toast.LENGTH_SHORT).show()
                    }
                    SwipeToDismissBoxValue.EndToStart -> {
                        if (uiSettings.haptics) {
                            swipeHaptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                        shareCurrentLog()
                    }
                    SwipeToDismissBoxValue.Settled -> Unit
                }
                false
            }
        )
        SwipeToDismissBox(
            state = dismissState,
            backgroundContent = {
                val direction = dismissState.dismissDirection
                val isCopy = direction == SwipeToDismissBoxValue.StartToEnd
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(MaterialTheme.shapes.large)
                        .background(
                            if (isCopy) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.tertiary,
                            MaterialTheme.shapes.large
                        )
                        .padding(horizontal = 16.dp),
                    contentAlignment = if (isCopy) Alignment.CenterStart else Alignment.CenterEnd
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        AppIcon(
                            if (isCopy) Icons.Filled.ContentCopy else Icons.Filled.Share,
                            null,
                            Modifier.size(20.dp),
                            tint = if (isCopy) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onTertiary
                        )
                        M3Text(
                            text = stringResource(
                                if (isCopy) R.string.copy_log_line else R.string.export
                            ),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isCopy) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onTertiary
                        )
                    }
                }
            }
        ) {
            BasicText(
                text = line,
                style = logStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainer, MaterialTheme.shapes.large)
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            )
        }
    }

    /* ===== History ===== */

    @OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
    @Composable
    internal fun MainActivity.HistoryScreen(inner: PaddingValues) {
        LaunchedEffect(Unit) { refreshHistory() }
        val entries = historyEntries
        val scheme = CouiTheme.colorScheme
        if (entries.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(28.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .m3Tonal()
                        .background(MaterialTheme.colorScheme.surfaceContainer, MaterialTheme.shapes.extraLarge)
                        .padding(horizontal = 24.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(FalcateSpacing.rowGap)
                ) {
                    FalcateLottie(
                        anim = FalcateAnim.HISTORY,
                        modifier = Modifier.size(96.dp),
                        contentDescription = null,
                        reduceMotion = uiSettings.reduceAnimation
                    )
                    Text(text = stringResource(R.string.no_history), kind = CouiTextKind.SectionTitle,
                        color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center)
                    M3Text(
                        text = stringResource(R.string.no_history_summary),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            var resultFilter by remember { mutableStateOf("all") }
            val filteredEntries = filterHistoryEntries(entries, resultFilter)
            val historyListState = rememberLazyListState()
            ReportLargeTitleCollapse(historyListState)
            ScrollToTopOnReselect(AppTab.HISTORY, historyListState)
            LazyColumn(
                state = historyListState,
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(FalcateSpacing.rowGap),
                contentPadding = PaddingValues(
                    top = inner.calculateTopPadding() + FalcateSpacing.screenTop,
                    start = FalcateSpacing.screenInset,
                    end = FalcateSpacing.screenInset,
                    bottom = inner.calculateBottomPadding() + FalcateSpacing.screenBottomExtra
                )
            ) {
                item {
                    // This-boot summary: attempts since the device booted,
                    // from entry start times vs elapsed realtime.
                    val bootTimeMs = System.currentTimeMillis() -
                        android.os.SystemClock.elapsedRealtime()
                    val bootEntries = entries.filter { e ->
                        val parsed = parseHistoryTimeMs(e.startTime)
                        parsed != null && parsed >= bootTimeMs
                    }
                    val bootSuccess = bootEntries.count { it.result == "SUCCESS" }
                    val bootFail = bootEntries.count { it.result == "FAIL" }
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.extraLarge,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .background(
                                            when {
                                                bootSuccess > 0 -> Color(0xFF34C759)
                                                bootFail > 0 -> Color(0xFFFF3B30)
                                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                                            },
                                            FalcatePillShape
                                        )
                                )
                                M3Text(
                                    text = stringResource(R.string.tab_history),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            M3Text(
                                text = stringResource(
                                    R.string.history_attempts, bootEntries.size
                                ) + " \u00b7 " + stringResource(R.string.success) +
                                    " " + bootSuccess + " \u00b7 " +
                                    stringResource(R.string.failure) + " " + bootFail,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                item {
                    IosSegmentedControl(
                        options = listOf(
                            "all" to stringResource(R.string.filter_all),
                            "SUCCESS" to stringResource(R.string.success),
                            "FAIL" to stringResource(R.string.failure)
                        ),
                        selected = resultFilter,
                        onSelect = { resultFilter = it }
                    )
                }
                if (filteredEntries.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surfaceContainer, MaterialTheme.shapes.extraLarge)
                                .padding(horizontal = 24.dp, vertical = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(FalcateSpacing.rowGap)
                        ) {
                            FalcateLottie(
                                anim = FalcateAnim.HISTORY,
                                modifier = Modifier.size(96.dp),
                                contentDescription = null,
                                reduceMotion = uiSettings.reduceAnimation
                            )
                            Text(text = stringResource(R.string.no_history), kind = CouiTextKind.SectionTitle,
                                color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center)
                            M3Text(
                                text = stringResource(R.string.no_history_summary),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
                items(filteredEntries.chunked(2)) { rowEntries ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowEntries.forEach { e ->
                            Box(modifier = Modifier.weight(1f)) {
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
                        if (rowEntries.size == 1) Spacer(Modifier.weight(1f))
                    }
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
    internal fun MainActivity.HistoryEntryCard(entry: HistoryEntry, onClick: () -> Unit, onExport: () -> Unit) {
        val scheme = CouiTheme.colorScheme
        val colors = CouiPageDefaults.themeColors()
        val dark = CouiTheme.isDark
        val historySurface = MaterialTheme.colorScheme.surfaceContainer
        val scope = rememberCoroutineScope()
        val offset = remember { Animatable(0f) }
        val density = LocalDensity.current
        val actionWidth = with(density) { 88.dp.toPx() }
        val source = remember { MutableInteractionSource() }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
                .padding(top = 2.dp)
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
                            .clip(RoundedCornerShape(28.dp))
                            .background(scheme.accent, RoundedCornerShape(28.dp))
                            .clickable {
                                scope.launch { offset.animateTo(0f, tween(160, easing = M3Easing)) }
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
                    .m3Tonal()
                    .clip(RoundedCornerShape(28.dp))
                    .background(historySurface, RoundedCornerShape(28.dp))
                    .couiButtonFeedback(dark, source, list = true)
                    .clickable {
                        if (offset.value < -1f) {
                            scope.launch { offset.animateTo(0f, tween(160, easing = M3Easing)) }
                        } else {
                            onClick()
                        }
                    }
                    .pointerInput(entry.fileName) {
                        detectHorizontalDragGestures(
                            onDragEnd = {
                                val target = if (offset.value < -actionWidth / 2f) -actionWidth else 0f
                                scope.launch { offset.animateTo(target, tween(160, easing = M3Easing)) }
                            },
                            onDragCancel = {
                                scope.launch { offset.animateTo(0f, tween(160, easing = M3Easing)) }
                            },
                            onHorizontalDrag = { _, delta ->
                                scope.launch {
                                    offset.snapTo((offset.value + delta).coerceIn(-actionWidth, 0f))
                                }
                            }
                        )
                    }
                    .padding(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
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
                        Icons.Filled.KeyboardArrowRight,
                        null,
                        Modifier.padding(start = 4.dp).size(18.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
                    )
                }
            }
        }
    }

    @Composable
    internal fun MainActivity.CouiStatusTag(label: String, backgroundColor: Color, contentColor: Color) {
        Box(
            modifier = Modifier
                .background(backgroundColor, MaterialTheme.shapes.small)
                .m3Tonal(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.small)
                .padding(horizontal = 8.dp, vertical = 4.dp)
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
    internal fun MainActivity.HistoryDetailDialog(
        entry: HistoryEntry?,
        text: String,
        onDismiss: () -> Unit,
        onDelete: () -> Unit
    ) {
        val scheme = CouiTheme.colorScheme
        var lastEntry by remember { mutableStateOf(entry) }
        if (entry != null) lastEntry = entry
        val displayEntry = lastEntry ?: return
        M3Dialog(
            onDismissRequest = onDismiss,
            title = "${displayEntry.startTime}  ${displayEntry.manager}",
            confirmAction = M3DialogAction(
                text = stringResource(R.string.ok),
                onClick = onDismiss ,
                primary = true
            ),
            dismissAction = M3DialogAction(text = stringResource(R.string.delete), onClick = onDelete),
            visible = entry != null
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    
            ) {
                DialogBody(
                    text = if (text.isEmpty()) stringResource(R.string.no_logs) else text,
                    monospace = true,
                    maxHeight = 340.dp
                )
            }
        }
    }

    internal fun MainActivity.historyTags(e: HistoryEntry): List<String> = listOfNotNull(
        e.model.takeIf { it.isNotBlank() },
        e.kernel.takeIf { it.isNotBlank() }?.substringBefore('-')
    )

    /* Right-swipe export: copy the run log to cache/export and open the
     * system share sheet through FileProvider. */
    internal fun MainActivity.shareHistory(entry: HistoryEntry) {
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
                    putExtra(Intent.EXTRA_SUBJECT, "Selach log ${entry.startTime}")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                runCatching {
                    startActivity(Intent.createChooser(send, getString(R.string.export_log)))
                }.onFailure { addLog("Failed to open share sheet: $it") }
            }
        }
    }

    /** Share the live Logs tab contents; the tester-facing path until a dedicated report screen exists. */
    internal fun MainActivity.shareCurrentLog() {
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
                    putExtra(Intent.EXTRA_SUBJECT, "Selach live log")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                runCatching {
                    startActivity(Intent.createChooser(send, getString(R.string.export_log)))
                }.onFailure { addLog("Failed to open share sheet: $it") }
            }
        }
    }

    internal fun MainActivity.historyValue(ctx: Context, e: HistoryEntry): String {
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
