package com.selach.kty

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
import androidx.compose.material.icons.filled.Palette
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
import com.selach.kty.ui.FalcateSpacing
import com.selach.kty.ui.theme.FalcateTheme

// Split from MainActivity.kt for maintainability; UI only, same behavior.

    @Composable
    internal fun MainActivity.AboutScreen(inner: PaddingValues) {
        AnimatedContent(
            targetState = aboutPage,
            transitionSpec = {
                if (targetState == AboutPage.LICENSES) {
                    (slideInHorizontally(tween(160, easing = M3Easing)) { it } + fadeIn(tween(160, easing = M3Easing))) togetherWith
                        (slideOutHorizontally(tween(160, easing = M3Easing)) { -it / 4 } + fadeOut(tween(160, easing = M3Easing)))
                } else {
                    (slideInHorizontally(tween(160, easing = M3Easing)) { -it / 4 } + fadeIn(tween(160, easing = M3Easing))) togetherWith
                        (slideOutHorizontally(tween(160, easing = M3Easing)) { it } + fadeOut(tween(160, easing = M3Easing)))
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
    internal fun MainActivity.AboutHomeScreen(inner: PaddingValues) {
        val uriHandler = LocalUriHandler.current
        val colors = CouiPageDefaults.themeColors()
        val scheme = CouiTheme.colorScheme
        val aboutListState = rememberLazyListState()
        ScrollToTopOnReselect(AppTab.ABOUT, aboutListState)
        LazyColumn(
            state = aboutListState,
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + FalcateSpacing.screenTop,
                start = FalcateSpacing.screenInset,
                end = FalcateSpacing.screenInset,
                bottom = inner.calculateBottomPadding() + FalcateSpacing.screenBottomExtra
            )
        ) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth().m3Tonal(),
                    shape = MaterialTheme.shapes.extraLarge,
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = FalcateSpacing.cardPaddingHorizontal, vertical = FalcateSpacing.cardPaddingVertical),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            M3Text(
                                text = stringResource(R.string.app_name),
                                style = MaterialTheme.typography.headlineMedium
                            )
                            M3Text(
                                text = stringResource(R.string.app_descriptor),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            M3Text(
                                text = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth().m3Tonal(),
                    shape = MaterialTheme.shapes.extraLarge,
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = FalcateSpacing.cardPaddingHorizontal, vertical = FalcateSpacing.cardPaddingVertical),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PanelTitle(text = stringResource(R.string.about_developer))
                        M3Text(
                            text = stringResource(R.string.about_developer_role),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        M3Text(
                            text = stringResource(R.string.about_origin),
                            style = MaterialTheme.typography.bodyMedium
                        )
                        M3Text(
                            text = stringResource(R.string.about_icon_credit),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        M3Text(
                            text = stringResource(R.string.about_design_credit),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            item {
                M3Group {
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = stringResource(R.string.view_source),
                        summary = stringResource(R.string.view_source_summary),
                        onClick = { uriHandler.openUri(PROJECT_URL) },
                        trailing = { ForwardArrow() }
                    )
                    SettingItem(
                        icon = Icons.Filled.BugReport,
                        title = stringResource(R.string.feedback),
                        summary = stringResource(R.string.feedback_summary),
                        onClick = { uriHandler.openUri(PROJECT_URL) },
                        trailing = { ForwardArrow() }
                    )
                    SettingItem(
                        icon = Icons.Filled.Refresh,
                        title = stringResource(R.string.check_updates),
                        summary = stringResource(R.string.current_version, BuildConfig.VERSION_NAME),
                        onClick = { checkForUpdatesManually() },
                        trailing = { ForwardArrow() }
                    )
                    SettingItem(
                        icon = Icons.Filled.Copyright,
                        title = stringResource(R.string.licenses),
                        summary = stringResource(R.string.licenses_summary),
                        onClick = { aboutPage = AboutPage.LICENSES },
                        trailing = { ForwardArrow() }
                    )
                }
            }
        }
    }

    @Composable
    internal fun MainActivity.LicenseListScreen(inner: PaddingValues) {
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
        val licenseListState = rememberLazyListState()
        ScrollToTopOnReselect(AppTab.ABOUT, licenseListState)
        LazyColumn(
            state = licenseListState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + FalcateSpacing.screenTop,
                start = FalcateSpacing.screenInset,
                end = FalcateSpacing.screenInset,
                bottom = inner.calculateBottomPadding() + FalcateSpacing.screenBottomExtra
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp)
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
    internal fun MainActivity.SectionLabel(text: String) {
        val colors = CouiPageDefaults.themeColors()
        val accent = CouiTheme.colorScheme.accent
        Row(
            modifier = Modifier
                .padding(start = 8.dp, end = 8.dp, top = 12.dp, bottom = 2.dp)
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.background, MaterialTheme.shapes.medium)
                .m3Tonal(MaterialTheme.colorScheme.outline, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.medium)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(width = 8.dp, height = 8.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(accent, RoundedCornerShape(10.dp))
            )
            Spacer(Modifier.width(9.dp))
            Text(
                text = text,
                kind = CouiTextKind.GroupTitle,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Start
            )
        }
    }

    @Composable
    internal fun MainActivity.LicenseChip(text: String) {
        val scheme = CouiTheme.colorScheme
        Box(
            modifier = Modifier
                .background(scheme.accent.copy(alpha = if (CouiTheme.isDark) 0.20f else 0.13f), MaterialTheme.shapes.medium)
                .m3Tonal(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.medium)
                .padding(horizontal = 11.dp, vertical = 6.dp)
        ) {
            Text(text = text, kind = CouiTextKind.Category, color = scheme.accent)
        }
    }

    @Composable
    internal fun MainActivity.LicenseCard(item: LicenseItem, onClick: () -> Unit) {
        val colors = CouiPageDefaults.themeColors()
        val hasSummary = !item.author.isNullOrBlank() || item.licenses.isNotEmpty()
        M3Group {
          Box(
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 3.dp)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.shapes.large)
                .m3Tonal(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.large)
          ) {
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
                                Row(horizontalArrangement = Arrangement.spacedBy(FalcateSpacing.chipGap)) {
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
    }
