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
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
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
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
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
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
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
import androidx.compose.ui.window.Dialog as WindowDialog
import androidx.compose.ui.window.DialogProperties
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
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.IntrinsicSize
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
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.SelectableChipColors
import androidx.compose.material3.SelectableChipElevation
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold as M3Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text as M3Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar as M3TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import com.selach.kty.ui.FalcateSpacing
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.RadioButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import android.content.ClipData
import android.content.ClipboardManager
import com.selach.kty.ui.theme.FalcateTheme
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.LayoutDirection
import com.selach.kty.ui.FALCATE_PREFS
import com.selach.kty.ui.FalcateBlurStyle
import com.selach.kty.ui.FalcateDensity
import com.selach.kty.ui.FalcateLanguage
import com.selach.kty.ui.FalcateNavStyle
import com.selach.kty.ui.FalcateUiSettings
import com.selach.kty.ui.loadFalcateUiSettings
import com.selach.kty.ui.morphBlurRadiusDp
import com.selach.kty.ui.saveFalcateUiSettings
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.Density
import android.content.res.Configuration
import java.util.Locale

internal const val PROJECT_URL = "https://github.com/Bias8145/Shark-en"

/**
 * iOS 27 tokens: full pill for buttons, chips and the tab indicator;
 * plain surfaces only, no border, no hard shadow.
 */
internal val M3Easing = androidx.compose.animation.core.CubicBezierEasing(0.32f, 0.72f, 0f, 1f)

internal val FalcatePillShape = RoundedCornerShape(50)
internal val FalcateChipShape = RoundedCornerShape(50)
internal val FalcateGroupedShape = RoundedCornerShape(12.dp)
internal val FalcatePillShadow = 0.dp
internal val FalcatePillTonalElevation = 1.dp

/**
 * No border: plain iOS surface only, no hairline or edge anywhere.
 * Parameters kept so existing call sites stay unchanged.
 */
@Suppress("UNUSED_PARAMETER")
internal fun Modifier.m3Tonal(border: Color, shadow: Color, shape: Shape = FalcatePillShape): Modifier = this

@Composable
internal fun Modifier.m3Tonal(): Modifier {
    val scheme = MaterialTheme.colorScheme
    return m3Tonal(scheme.outlineVariant, scheme.surfaceContainerLowest, MaterialTheme.shapes.extraLarge)
}

/** iOS grouped list container: plain grouped surface, large radius. */
@Composable
internal fun M3Group(content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = FalcateGroupedShape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Column { content() }
    }
}

/** Slim iOS segmented control: single-line labels, gray track, raised selected segment. */
@Composable
internal fun <T> IosSegmentedControl(
    options: List<Pair<T, String>>,
    selected: T,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainerHigh, RoundedCornerShape(9.dp))
            .padding(2.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        options.forEach { (value, text) ->
            val isSelected = value == selected
            Surface(
                shape = RoundedCornerShape(7.dp),
                color = if (isSelected) {
                    if (CouiTheme.isDark) Color(0xFF636366) else MaterialTheme.colorScheme.surface
                } else Color.Transparent,
                contentColor = MaterialTheme.colorScheme.onSurface,
                shadowElevation = if (isSelected) 2.dp else 0.dp,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(7.dp))
                    .clickable { onSelect(value) }
            ) {
                M3Text(
                    text = text,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 7.dp)
                )
            }
        }
    }
}

internal data class M3DialogAction(
    val text: String,
    val onClick: () -> Unit,
    val enabled: Boolean = true,
    val primary: Boolean = false,
    val destructive: Boolean = false,
)

/**
 * iOS alert: centered 17sp Semibold title, centered message,
 * hairline divider, then text actions split by a vertical
 * hairline (dismiss | confirm, equal weight; a single action
 * spans full width). Blue text, Semibold when primary, iOS red
 * when destructive, dimmed when disabled. Same API and
 * visible/onDismiss semantics as before; WindowDialog avoids
 * the COUI Dialog name clash.
 */
@Composable
internal fun M3Dialog(
    onDismissRequest: () -> Unit,
    title: String,
    confirmAction: M3DialogAction,
    dismissAction: M3DialogAction? = null,
    visible: Boolean = true,
    content: @Composable () -> Unit,
) {
    if (!visible) return
    val scheme = MaterialTheme.colorScheme
    val hairline = scheme.outlineVariant.copy(alpha = 0.55f)

    @Composable
    fun DialogActionButton(action: M3DialogAction, modifier: Modifier = Modifier) {
        val base = if (action.destructive) Color(0xFFFF3B30) else scheme.primary
        Box(
            modifier = modifier
                .heightIn(min = 44.dp)
                .clickable(enabled = action.enabled, role = Role.Button) { action.onClick() }
                .padding(horizontal = 12.dp, vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            M3Text(
                text = action.text,
                fontSize = 17.sp,
                fontWeight = if (action.primary) FontWeight.SemiBold else FontWeight.Normal,
                color = base.copy(alpha = if (action.enabled) 1f else 0.35f),
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }

    WindowDialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = scheme.surface,
            contentColor = scheme.onSurface,
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .widthIn(min = 270.dp, max = 320.dp)
        ) {
            Column {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    M3Text(
                        text = title,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = scheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    content()
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(0.5.dp)
                        .background(hairline)
                )
                if (dismissAction != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min)
                    ) {
                        DialogActionButton(dismissAction, Modifier.weight(1f))
                        Box(
                            modifier = Modifier
                                .width(0.5.dp)
                                .fillMaxHeight()
                                .background(hairline)
                        )
                        DialogActionButton(confirmAction, Modifier.weight(1f))
                    }
                } else {
                    DialogActionButton(confirmAction, Modifier.fillMaxWidth())
                }
            }
        }
    }
}

/** iOS filter chip colors: plain surface, blue tint when selected. */
@Composable
internal fun falcatePillChipColors(): SelectableChipColors {
    val scheme = MaterialTheme.colorScheme
    return FilterChipDefaults.filterChipColors(
        containerColor = scheme.surface,
        labelColor = scheme.onSurfaceVariant,
        iconColor = scheme.onSurfaceVariant,
        selectedContainerColor = scheme.primary.copy(alpha = 0.14f),
        selectedLabelColor = scheme.primary,
        selectedLeadingIconColor = scheme.primary,
        selectedTrailingIconColor = scheme.primary
    )
}

@Composable
internal fun falcatePillChipElevation(): SelectableChipElevation =
    FilterChipDefaults.filterChipElevation(
        elevation = 0.dp,
        pressedElevation = 0.dp,
        disabledElevation = 0.dp
    )

/** No border on chips: plain filled surface only. */
@Composable
internal fun falcatePillChipBorder(selected: Boolean) =
    FilterChipDefaults.filterChipBorder(
        enabled = true,
        selected = selected,
        borderColor = Color.Transparent,
        selectedBorderColor = Color.Transparent,
        disabledBorderColor = Color.Transparent,
        disabledSelectedBorderColor = Color.Transparent,
        borderWidth = 0.dp,
        selectedBorderWidth = 0.dp
    )

/** iOS Switch. */
@Composable
internal fun M3Switch(checked: Boolean, onCheckedChange: ((Boolean) -> Unit)? = null) {
    // iOS switch: green track when on, gray track when off, white thumb.
    val scheme = MaterialTheme.colorScheme
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = androidx.compose.material3.SwitchDefaults.colors(
            checkedTrackColor = if (CouiTheme.isDark) Color(0xFF30D158) else Color(0xFF34C759),
            checkedThumbColor = Color.White,
            checkedBorderColor = Color.Transparent,
            uncheckedTrackColor = if (CouiTheme.isDark) Color(0xFF39393D) else Color(0xFFE9E9EA),
            uncheckedThumbColor = Color.White,
            uncheckedBorderColor = Color.Transparent,
        )
    )
}

internal data class LicenseText(
    val name: String,
    val url: String?,
    val content: String? = null,
    val asset: String? = null,
)

internal data class LicenseItem(
    val name: String,
    val version: String? = null,
    val author: String? = null,
    val website: String? = null,
    val licenses: List<LicenseText> = emptyList(),
)

internal data class LocalLicense(
    val title: String,
    val summary: String,
    val licenseName: String,
    val asset: String,
    val url: String?,
)

internal val localLicenses = listOf(
    LocalLicense(
        "Selach (this project)",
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

internal fun Library.toLicenseItem(): LicenseItem = LicenseItem(
    name = name,
    version = artifactVersion,
    author = developers.joinToString(", ") { it.name.orEmpty() }
        .ifBlank { organization?.name.orEmpty() },
    website = website,
    licenses = licenses.map { LicenseText(it.name, it.url, it.licenseContent) },
)

internal enum class AboutPage { HOME, LICENSES }

internal enum class AppTab(val labelRes: Int, val icon: ImageVector) {
    HOME(R.string.tab_home, Icons.Filled.Home),
    LOGS(R.string.tab_logs, Icons.Filled.Notes),
    HISTORY(R.string.tab_history, Icons.Filled.History),
    ABOUT(R.string.tab_about, Icons.Filled.Info)
}

internal enum class ExploitKind(val fullLabel: String) {
    CVE61821("CVE-2026-98260-6.18"),
    WACOM61821R("CVE-2026-99491-6.18 real_cred"),
    CVE61269("CVE-2026-98260-6.12.69"),
    CVE61269_NOTE15("CVE-2026-98260-6.12.69-Note15"),
    CVE61238("CVE-2026-98260-6.12.38"),
    CVE61258("CVE-2026-98260-6.12.58"),
    CVE61258_X300PRO("CVE-2026-98260-6.12.58-vivoX300Pro"),
    CVE66118("CVE-2026-98260-6.6.118"),
    V2562("CVE-2026-99491-6.12.58 vivo"),
    CPH2841("CVE-2026-99491-6.12.69 CPH2841"),
    CVE99491_X300PRO("CVE-2026-99491-6.12.81-vivoX300Pro"),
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

internal enum class ManagerKind(val fullLabel: String, val pkg: String, val manager: String) {
    KERNELSU("KernelSU", "me.weishu.kernelsu", "kernelsu"),
    FINASU("FinaSU", "me.yuki.fina", "finasu"),
    NEXT("KernelSU Next", "com.rifsxd.ksunext", "next"),
    BAKASU("BakaSU", "com.resukisu.resukisu", "bakasu"),
    SUKISU("SukiSU Ultra", "com.sukisu.ultra", "sukisu"),
    YUKISU("YukiSU", "org.rouyashiki.yukisu", "yukisu"),
    NOVA("SukiSU Nova", "com.sukisu.nova", "nova"),
    DYNAMIC("Dynamic Switching", "me.weishu.kernelsu", "kernelsu")
}


/** Which pairing prompt M3Dialog shows (replaces native AlertDialogs). */
internal enum class PairingPrompt { NOTIFICATIONS, ACCESSIBILITY }

class MainActivity : ComponentActivity() {
    internal val logs = mutableStateListOf<String>()
    internal val timeFmt = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.US)
    internal var busy by mutableStateOf(false)
    internal var authorized by mutableStateOf(false)
    internal var binderReady by mutableStateOf(false)
    internal var ksuActive by mutableStateOf(false)
    internal var exploit by mutableStateOf(ExploitKind.UNSUPPORTED)
    internal var manager by mutableStateOf(ManagerKind.KERNELSU)
    internal var kernelVersion by mutableStateOf("")
    internal var deviceModel by mutableStateOf("")
    internal var selinuxText by mutableStateOf("")
    internal var antiRootGuard by mutableStateOf(true)
    internal var softRebootAfter by mutableStateOf(false)
    internal var softRebootDelayMin by mutableStateOf(0)
    internal var softRebootJob: Job? = null
    internal var autoRootOnBoot by mutableStateOf(false)
    internal var autoRootRequested by mutableStateOf(false)
    internal val softRebootDelays = listOf(0, 1, 2, 3)
    internal var unloadGuard by mutableStateOf(true)
    internal var susfsSupport by mutableStateOf(false)
    internal var vfsSupport by mutableStateOf(false)
    internal var dynamicSwitching by mutableStateOf(false)
    internal var universalLoaded by mutableStateOf(false)
    internal var hotManager by mutableStateOf(ManagerKind.KERNELSU)
    internal var hotSwitchBusy by mutableStateOf(false)
    internal var hotSwitchError by mutableStateOf<String?>(null)
    internal var tab by mutableStateOf(AppTab.HOME)
    // Paket A (iOS feel): unseen error-log badge for the Log tab,
    // cleared when Log is opened; derived from existing log lines.
    internal var unseenLogErrors by mutableStateOf(0)
    // Re-tapping the selected tab requests scroll-to-top (iOS).
    internal var tabReselectTick by mutableStateOf(0L)
    internal var tabReselectTarget by mutableStateOf<AppTab?>(null)
    internal var showManual by mutableStateOf(false)
    internal var showExtras by mutableStateOf(false)
    internal var showManager by mutableStateOf(false)
    internal var showManagerSheet by mutableStateOf(false)
    internal var showManagerContext by mutableStateOf(false)
    internal var pairingPrompt by mutableStateOf<PairingPrompt?>(null)
    internal var historyEntries by mutableStateOf(listOf<HistoryEntry>())
    internal var historyDetail by mutableStateOf<HistoryEntry?>(null)
    internal var historyDetailText by mutableStateOf("")
    internal var pendingUpdate by mutableStateOf<UpdateInfo?>(null)
    internal var updateDialogVisible by mutableStateOf(false)
    internal var updateDownloading by mutableStateOf(false)
    internal var updateProgress by mutableStateOf(0f)
    internal var updateError by mutableStateOf<String?>(null)
    internal var pendingApk by mutableStateOf<File?>(null)
    internal var updateCheckedThisForeground = false
    internal var droidspacesDialogVisible by mutableStateOf(false)
    internal var droidspacesLoading by mutableStateOf(false)
    internal var droidspacesRelease by mutableStateOf<DroidspacesRelease?>(null)
    internal var droidspacesDownloading by mutableStateOf(false)
    internal var droidspacesProgress by mutableStateOf(0f)
    internal var droidspacesError by mutableStateOf<String?>(null)
    internal var droidspacesSavedPath by mutableStateOf<String?>(null)
    internal var pairingHelperEnabled by mutableStateOf(false)
    internal var monetEnabled by mutableStateOf(false)
    internal var showPreflight by mutableStateOf(false)
    internal var uiSettings by mutableStateOf(FalcateUiSettings())
    internal val hazeState = HazeState()
    internal var previousManager by mutableStateOf<ManagerKind?>(null)
    // Incremented on every manager selection that shows the undo toast;
    // the auto-dismiss timer is keyed on this id so each selection
    // restarts the countdown instead of inheriting a stale effect.
    internal var managerToastEventId by mutableStateOf(0L)
    // iOS large-title collapse (0 = large, 1 = compact nav title),
    // driven by the visible list scroll; UI-only.
    internal var largeTitleCollapse by mutableStateOf(0f)
    // Backend status check / pull-to-refresh; UI-only refresh of the
    // existing auth/device reads, root flow untouched.
    internal var backendChecking by mutableStateOf(true)
    internal var backendRefreshing by mutableStateOf(false)
    internal var successHapticTick by mutableStateOf(0)
    internal var failureHapticTick by mutableStateOf(0)
    // Root process/result presentation only; the flow itself is untouched.
    internal var rootStartedAtMs by mutableStateOf(0L)
    internal var rootResult by mutableStateOf<Boolean?>(null)
    internal var rootResultSeconds by mutableStateOf(0L)
    // Dynamic Island result state: null while running/idle.
    internal var islandResult by mutableStateOf<Boolean?>(null)

    override fun attachBaseContext(newBase: Context) {
        val lang = loadFalcateUiSettings(
            newBase.getSharedPreferences(FALCATE_PREFS, MODE_PRIVATE)
        ).language
        val locale = when (lang) {
            FalcateLanguage.INDONESIAN -> Locale("in")
            FalcateLanguage.ENGLISH -> Locale.ENGLISH
            FalcateLanguage.SYSTEM -> null
        }
        if (locale == null) {
            super.attachBaseContext(newBase)
        } else {
            Locale.setDefault(locale)
            val config = Configuration(newBase.resources.configuration)
            config.setLocale(locale)
            super.attachBaseContext(newBase.createConfigurationContext(config))
        }
    }

    internal fun updateUiSettings(next: FalcateUiSettings) {
        val languageChanged = next.language != uiSettings.language
        uiSettings = next
        saveFalcateUiSettings(getSharedPreferences(FALCATE_PREFS, MODE_PRIVATE), next)
        if (languageChanged) recreate()
    }

    /* UI-only state hoisted for the COUI top bar / dialogs. */
    internal var aboutPage by mutableStateOf(AboutPage.HOME)
    internal var aboutLicense by mutableStateOf<LicenseItem?>(null)
    

    internal val permissionListener = Shizuku.OnRequestPermissionResultListener { code, result ->
        if (code == REQ_SHIZUKU) onPermissionResult(result == PackageManager.PERMISSION_GRANTED)
    }
    internal val stellarPermissionListener = Stellar.OnRequestPermissionResultListener { code, allowed, _ ->
        if (code == REQ_SHIZUKU) onPermissionResult(allowed)
    }
    internal val binderListener = Shizuku.OnBinderReceivedListener {
        binderReady = PrivService.pick() != null
        refreshAuth()
        refreshKsuAsync()
        if (binderReady) ShellSupervisorService.start(this)
    }
    internal val stellarBinderListener = Stellar.OnBinderReceivedListener {
        binderReady = PrivService.pick() != null
        refreshAuth()
        refreshKsuAsync()
        if (binderReady) ShellSupervisorService.start(this)
    }

    internal fun onPermissionResult(ok: Boolean) {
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
        if (BuildConfig.VERSION_NAME.contains("exp", ignoreCase = true)) return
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

    internal fun checkForUpdatesManually() {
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

    internal fun openDroidspacesDialog() {
        if (droidspacesDownloading) return
        droidspacesDialogVisible = true
        droidspacesRelease = null
        droidspacesSavedPath = null
        droidspacesError = null
        loadDroidspacesRelease()
    }

    internal fun loadDroidspacesRelease() {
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

    internal fun downloadDroidspacesModule() {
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

    internal fun formatSize(bytes: Long): String = when {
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
        requestShellBinder()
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
                    } else {
                        addLog("Wireless ADB connection failed (port $adbPairingPort)")
                    }
                }
            }
        }
        unloadGuard = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("unload_guard", true)
        // Monet is opt-in only: a fresh key so installs that stored the
        // old default-on value start with Monet off until explicitly enabled.
        monetEnabled = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("falcate_monet_v2", false)
        uiSettings = loadFalcateUiSettings(getSharedPreferences(FALCATE_PREFS, MODE_PRIVATE))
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
        if (exploit == ExploitKind.CPH2841 && savedManager == null) {
            manager = ManagerKind.KERNELSU
        }
        if (exploit == ExploitKind.CVE99491_X300PRO && savedManager == null) {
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
            val dark = uiSettings.darkTheme(isSystemInDarkTheme())
            val baseDensity = LocalDensity.current
            val density = Density(
                density = baseDensity.density *
                    if (uiSettings.density == FalcateDensity.COMPACT) 0.92f else 1f,
                fontScale = (baseDensity.fontScale * uiSettings.textScale).coerceIn(0.85f, 1.6f),
            )
            CompositionLocalProvider(LocalDensity provides density) {
            FalcateTheme(
                darkTheme = dark,
                monetEnabled = monetEnabled,
                highContrast = uiSettings.highContrast,
            ) {
                // COUI screens read the M3 scheme, so Monet applies app-wide.
                val m3 = MaterialTheme.colorScheme
                val base = CouiTheme.colorSchemeFor(dark)
                val mappedScheme = base.copy(
                    accent = m3.primary,
                    onAccent = m3.onPrimary,
                    surface = m3.surface,
                    container = m3.surfaceContainer,
                    onSurface = m3.onSurface,
                    onSurfaceVariant = m3.onSurfaceVariant,
                    outlineVariant = m3.outlineVariant,
                    background = m3.background,
                    card = m3.surfaceContainer,
                    menuSurface = m3.surfaceContainerHigh,
                    menuCheckboxAccent = m3.primary
                )
                CouiTheme(darkTheme = dark, colorScheme = mappedScheme) {
                    AppRoot()
                }
            }
            }
        }
    }

    /* ===== Root chrome ===== */

    @Composable
    internal fun AppRoot() {
        val dark = CouiTheme.isDark
        val rootHaptics = LocalHapticFeedback.current
        LaunchedEffect(tab) {
            largeTitleCollapse = 0f
            if (tab == AppTab.LOGS) unseenLogErrors = 0
        }
        LaunchedEffect(successHapticTick) {
            if (successHapticTick > 0 && uiSettings.haptics) {
                rootHaptics.performHapticFeedback(HapticFeedbackType.Confirm)
            }
        }
        LaunchedEffect(failureHapticTick) {
            if (failureHapticTick > 0 && uiSettings.haptics) {
                rootHaptics.performHapticFeedback(HapticFeedbackType.Reject)
            }
        }
        // Dynamic Island result lingers 3s, then clears itself.
        LaunchedEffect(islandResult) {
            if (islandResult != null) {
                delay(3_000)
                islandResult = null
            }
        }
        val overlayVisible = showManual || showExtras || showManager
        BackHandler(
            enabled = aboutLicense != null || showManual || showExtras || showManager ||
                (tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES)
        ) {
            when {
                aboutLicense != null -> aboutLicense = null
                showManual -> showManual = false
                showExtras -> showExtras = false
                showManager -> showManager = false
                tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES -> aboutPage = AboutPage.HOME
            }
        }
        // Overlay chrome: header/nav float ABOVE the content (hazeSource),
        // so backdrop blur has real content behind it. In a Scaffold slot
        // the bars sit outside the content area and blur samples nothing.
        val density = LocalDensity.current
        var headerHeightPx by remember { mutableStateOf(0) }
        var navHeightPx by remember { mutableStateOf(with(density) { 104.dp.roundToPx() }) }
        val inner = PaddingValues(
            top = with(density) { headerHeightPx.toDp() },
            bottom = with(density) { navHeightPx.toDp() }
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .hazeSource(state = hazeState)
            ) {
                AnimatedContent(
                    targetState = tab,
                    transitionSpec = {
                        val dir = if (targetState.ordinal >= initialState.ordinal) 1 else -1
                        // iOS push: incoming page slides over, outgoing
                        // parallaxes a third of the width and dims.
                        if (uiSettings.reduceAnimation) {
                            fadeIn(tween(160, easing = M3Easing)) togetherWith
                                fadeOut(tween(160, easing = M3Easing))
                        } else {
                            (slideInHorizontally(spring(dampingRatio = 0.92f, stiffness = 380f)) { it * dir } + fadeIn(tween(200, easing = M3Easing))) togetherWith
                                (slideOutHorizontally(spring(dampingRatio = 0.92f, stiffness = 380f)) { -it / 3 * dir } + fadeOut(tween(280, easing = M3Easing)))
                        }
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
                    enter = slideInHorizontally(spring(dampingRatio = 0.92f, stiffness = 380f)) { it } + fadeIn(tween(200, easing = M3Easing)),
                    exit = slideOutHorizontally(spring(dampingRatio = 0.92f, stiffness = 380f)) { it } + fadeOut(tween(280, easing = M3Easing))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.background)
                            .pointerInput(Unit) { detectTapGestures { } }
                    ) {
                        ManualScreen(inner)
                    }
                }
                AnimatedVisibility(
                    visible = showExtras,
                    enter = slideInHorizontally(spring(dampingRatio = 0.92f, stiffness = 380f)) { it } + fadeIn(tween(200, easing = M3Easing)),
                    exit = slideOutHorizontally(spring(dampingRatio = 0.92f, stiffness = 380f)) { it } + fadeOut(tween(280, easing = M3Easing))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.background)
                            .pointerInput(Unit) { detectTapGestures { } }
                    ) {
                        ExtrasScreen(inner)
                    }
                }
                AnimatedVisibility(
                    visible = showManager,
                    enter = slideInHorizontally(spring(dampingRatio = 0.92f, stiffness = 380f)) { it } + fadeIn(tween(200, easing = M3Easing)),
                    exit = slideOutHorizontally(spring(dampingRatio = 0.92f, stiffness = 380f)) { it } + fadeOut(tween(280, easing = M3Easing))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.background)
                            .pointerInput(Unit) { detectTapGestures { } }
                    ) {
                        ManagerScreen(inner)
                    }
                }
            }
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .onSizeChanged { headerHeightPx = it.height }
            ) {
                when {
                    showManager -> AppTopBar(stringResource(R.string.root_manager), onBack = { showManager = false })
                    showExtras -> AppTopBar(stringResource(R.string.extras), onBack = { showExtras = false })
                    showManual -> AppTopBar(stringResource(R.string.manual), onBack = { showManual = false })
                    tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES ->
                        AppTopBar(stringResource(R.string.licenses), onBack = { aboutPage = AboutPage.HOME })
                    else -> AppTopBar(
                        title = if (tab == AppTab.HOME) stringResource(R.string.app_name) else stringResource(tab.labelRes),
                        large = true,
                        showDescriptor = tab == AppTab.HOME,
                        collapse = largeTitleCollapse,
                        actions = if (tab == AppTab.LOGS) {
                            {
                                val label = stringResource(R.string.export_log)
                                IconButton(onClick = { shareCurrentLog() }, modifier = Modifier.clip(FalcateChipShape)) {
                                    AppIcon(Icons.Filled.Share, label, Modifier.size(24.dp))
                                }
                            }
                        } else {
                            null
                        }
                    )
                }
            }
            if (!overlayVisible) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .onSizeChanged { navHeightPx = it.height }
                ) {
                    AppBottomBar(selected = tab, onSelect = { entry ->
                        if (entry == tab) {
                            tabReselectTarget = entry
                            tabReselectTick++
                        } else {
                            tab = entry
                        }
                    })
                }
            }
            // iOS toast for manager choice: the raw Snackbar composable
            // has no built-in timeout, so dismiss it explicitly. The
            // timer is keyed on the selection event id (incremented by
            // selectManager on every change that shows the toast), so
            // each selection restarts the 1s countdown; keying on
            // previousManager/manager alone let the toast persist on
            // device. Navigation, undo and close also dismiss it.
            LaunchedEffect(managerToastEventId) {
                if (managerToastEventId > 0L && previousManager != null) {
                    val eventId = managerToastEventId
                    delay(1_000)
                    if (managerToastEventId == eventId) previousManager = null
                }
            }
            LaunchedEffect(tab, showManager, showExtras, showManual) {
                previousManager = null
            }
            previousManager?.let { prev ->
                Snackbar(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .m3Tonal()
                        .padding(
                            start = FalcateSpacing.screenInset, end = FalcateSpacing.screenInset,
                            bottom = with(density) { navHeightPx.toDp() } + 16.dp
                        ),
                    shape = FalcatePillShape,
                    containerColor = MaterialTheme.colorScheme.inverseSurface,
                    contentColor = MaterialTheme.colorScheme.inverseOnSurface,
                    actionContentColor = MaterialTheme.colorScheme.inversePrimary,
                    dismissActionContentColor = MaterialTheme.colorScheme.inverseOnSurface,
                    action = {
                        androidx.compose.material3.TextButton(
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = MaterialTheme.colorScheme.inversePrimary
                            ),
                            onClick = {
                            val restore = prev
                            previousManager = null
                            // Undo restores silently: no new toast.
                            selectManager(restore, showToast = false)
                            previousManager = null
                            }
                        ) {
                            M3Text(stringResource(R.string.undo))
                        }
                    },
                    dismissAction = {
                        IconButton(onClick = { previousManager = null }, modifier = Modifier.clip(FalcateChipShape)) {
                            AppIcon(Icons.Filled.Close, stringResource(R.string.dismiss), Modifier.size(24.dp))
                        }
                    }
                ) {
                    M3Text(
                        stringResource(R.string.manager_selected, manager.fullLabel),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
        if (busy || islandResult != null) {
            // Dynamic Island: black capsule pinned top-center,
            // spring-expanding with its content. Running shows the
            // spinner + elapsed; the result shows a green check /
            // red x for 3s and tapping it opens the Log tab.
            var elapsedSec by remember { mutableStateOf(0L) }
            LaunchedEffect(rootStartedAtMs, busy) {
                if (busy) {
                    while (true) {
                        elapsedSec = ((System.currentTimeMillis() - rootStartedAtMs) / 1000L)
                            .coerceAtLeast(0L)
                        delay(500)
                    }
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(top = 8.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                Surface(
                    shape = FalcatePillShape,
                    color = Color.Black,
                    contentColor = Color.White,
                    shadowElevation = 8.dp,
                    modifier = Modifier
                        .animateContentSize(
                            animationSpec = spring(dampingRatio = 0.82f, stiffness = 380f)
                        )
                        .clickable(enabled = islandResult != null, role = Role.Button) {
                            tab = AppTab.LOGS
                            islandResult = null
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val result = islandResult
                        when {
                            busy -> {
                                BreathingDot(
                                    color = Color.White,
                                    kind = StatusMarkKind.RUNNING,
                                    periodMs = 900,
                                    reduceMotion = uiSettings.reduceAnimation
                                )
                                M3Text(
                                    text = stringResource(R.string.root_running_elapsed, elapsedSec),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            result == true -> {
                                AppIcon(
                                    Icons.Filled.Check,
                                    null,
                                    Modifier.size(20.dp),
                                    tint = Color(0xFF30D158)
                                )
                                M3Text(
                                    text = stringResource(R.string.root_success_title),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            else -> {
                                AppIcon(
                                    Icons.Filled.Close,
                                    null,
                                    Modifier.size(20.dp),
                                    tint = Color(0xFFFF453A)
                                )
                                M3Text(
                                    text = stringResource(R.string.root_failed_title),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }
        ManagerSheet()
        ManagerContextSheet()
        PairingPromptDialog()
        PreflightSheet()
        RootResultSheet()
        UpdateDialog()
        DroidspacesDialog()
        LicenseDetailDialog()

    }

    /**
     * Rounded tonal/blur surface for floating chrome (header, navigation,
     * sheet). Real backdrop blur via Haze (RenderEffect, API 31+); tonal
     * solid fallback when blur is off, reduce motion is on, or API < 31.
     * Morph style animates the blur radius with state via state.
     */
    @Composable
    internal fun Modifier.blurSurface(shape: Shape): Modifier {
        // iOS 27 Liquid Glass: translucent backdrop blur, no border;
        // solid glass tint fallback when blur is off,
        // reduce motion is on, or the API cannot blur.
        val scheme = MaterialTheme.colorScheme
        val glass = scheme.surface.copy(alpha = 0.62f)
        if (!uiSettings.blurEnabled || uiSettings.reduceAnimation) {
            return this.clip(shape).background(glass, shape)
        }
        val morphTarget = when {
            busy -> 1f
            showManual || showExtras || showManager -> 0.7f
            tab != AppTab.HOME -> 0.45f
            else -> 0.15f
        }
        val morph by animateFloatAsState(
            targetValue = morphTarget,
            animationSpec = if (uiSettings.reduceAnimation) {
                androidx.compose.animation.core.snap()
            } else {
                spring(dampingRatio = 0.75f, stiffness = 220f)
            },
            label = "liquidGlassMorph",
        )
        val radius = if (uiSettings.blurStyle == FalcateBlurStyle.MORPH) {
            morphBlurRadiusDp(morph)
        } else {
            uiSettings.blurRadiusDp()
        }
        return this.clip(shape).hazeEffect(
            state = hazeState,
            style = HazeStyle(
                backgroundColor = scheme.surface,
                tints = listOf(HazeTint(glass)),
                blurRadius = radius.dp,
                noiseFactor = 0.01f,
                fallbackTint = HazeTint(scheme.surface),
            ),
        )
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    internal fun AppTopBar(
        title: String,
        onBack: (() -> Unit)? = null,
        large: Boolean = false,
        showDescriptor: Boolean = true,
        collapse: Float = 0f,
        actions: (@Composable androidx.compose.foundation.layout.RowScope.() -> Unit)? = null,
    ) {
        if (large) {
            // iOS large title: wordmark only — no brand logo inside the
            // app. Title shrinks toward nav-title size and the descriptor
            // fades as the list scrolls; container height stays fixed so
            // content padding never jumps.
            val collapseAnim by animateFloatAsState(
                targetValue = collapse.coerceIn(0f, 1f),
                animationSpec = if (uiSettings.reduceAnimation) {
                    androidx.compose.animation.core.snap()
                } else {
                    spring(dampingRatio = 0.9f, stiffness = 420f)
                },
                label = "largeTitleCollapse",
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(horizontal = FalcateSpacing.screenInset, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    M3Text(
                        text = title,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.graphicsLayer {
                            val scale = 1f - 0.24f * collapseAnim
                            scaleX = scale
                            scaleY = scale
                            transformOrigin = TransformOrigin(0f, 0.5f)
                        }
                    )
                    if (showDescriptor) Row(
                        modifier = Modifier.graphicsLayer { alpha = 1f - collapseAnim },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        M3Text(
                            text = stringResource(R.string.app_descriptor),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                actions?.invoke(this)
            }
        } else {
            M3TopAppBar(
                modifier = Modifier.background(MaterialTheme.colorScheme.background),
                title = {
                    M3Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack, modifier = Modifier.clip(FalcateChipShape)) {
                            AppIcon(
                                Icons.Filled.KeyboardArrowLeft,
                                stringResource(R.string.back),
                                Modifier.size(28.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                actions = actions ?: {},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    scrolledContainerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.primary,
                    actionIconContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    }

    @Composable
    internal fun AppBottomBar(selected: AppTab, onSelect: (AppTab) -> Unit) {
        val haptics = LocalHapticFeedback.current
        val floating = uiSettings.navStyle == FalcateNavStyle.FLOATING
        val scheme = MaterialTheme.colorScheme
        val dark = CouiTheme.isDark
        // Latest-iOS tab bar: floating Liquid Glass pill container.
        // The selected pill FULLY covers the selected icon + label
        // (not a small highlight behind the icon only); active icon
        // filled iOS blue, inactive gray, small labels inside the pill.
        val bar: @Composable () -> Unit = {
            // Selected pill slides between tabs with an iOS spring
            // (instant when reduce-animation is on).
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 6.dp, vertical = 6.dp)
            ) {
                val tabWidth = maxWidth / AppTab.entries.size
                val pillOffset by animateDpAsState(
                    targetValue = tabWidth * selected.ordinal,
                    animationSpec = if (uiSettings.reduceAnimation) {
                        tween(0)
                    } else {
                        spring(dampingRatio = 0.82f, stiffness = 380f)
                    },
                    label = "tabPillOffset"
                )
                Box(
                    modifier = Modifier
                        .offset(x = pillOffset)
                        .width(tabWidth)
                        .fillMaxHeight()
                        .background(
                            if (dark) Color(0xFF636366).copy(alpha = 0.55f)
                            else Color(0xFF767680).copy(alpha = 0.16f),
                            FalcatePillShape
                        )
                )
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AppTab.entries.forEach { entry ->
                        val isSelected = entry == selected
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clip(FalcatePillShape)
                                .clickable {
                                    if (uiSettings.haptics) {
                                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    }
                                    onSelect(entry)
                                }
                                .semantics { contentDescription = entry.name },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Box {
                                AppIcon(
                                    entry.icon, null, Modifier.size(24.dp),
                                    tint = if (isSelected) scheme.primary
                                    else scheme.onSurfaceVariant
                                )
                                if (entry == AppTab.LOGS && unseenLogErrors > 0) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .offset(x = 12.dp, y = (-5).dp)
                                            .background(
                                                if (dark) Color(0xFFFF453A) else Color(0xFFFF3B30),
                                                FalcatePillShape
                                            )
                                            .padding(horizontal = 5.dp, vertical = 1.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        M3Text(
                                            text = if (unseenLogErrors > 99) "99+"
                                            else unseenLogErrors.toString(),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color.White,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                            M3Text(
                                text = stringResource(entry.labelRes),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                                color = if (isSelected) scheme.primary
                                else scheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
        if (floating) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    shape = FalcatePillShape,
                    color = Color.Transparent,
                    tonalElevation = 0.dp,
                    shadowElevation = 8.dp,
                    modifier = Modifier.blurSurface(FalcatePillShape)
                ) { bar() }
            }
        } else {
            // Fixed variant: same full-cover selected pill on a plain
            // translucent bar with an iOS hairline on top.
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(scheme.surface.copy(alpha = 0.85f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(0.5.dp)
                        .background(scheme.outlineVariant.copy(alpha = 0.7f))
                )
                Box(modifier = Modifier.navigationBarsPadding()) { bar() }
            }
        }
    }

    /* ===== Shared pieces ===== */

    @Composable
    internal fun AppIcon(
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
            modifier = modifier.defaultMinSize(minWidth = 24.dp, minHeight = 24.dp),
            colorFilter = ColorFilter.tint(color)
        )
    }

    internal fun itemDividerIndent(): Dp =
        CouiPageDefaults.rowPadding + CouiPageDefaults.iconSize + CouiPageDefaults.iconSpacing

    @Composable
    internal fun ForwardArrow() {
        // iOS disclosure chevron: small, gray, neat.
        AppIcon(
            Icons.Filled.KeyboardArrowRight, null,
            Modifier.size(18.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
        )
    }

    /**
     * Shared settings row: icon + title + optional summary + trailing content.
     * Rows with a null onClick are read-only assemblies; the trailing control handles interaction.
     */
    @Composable
    internal fun SettingItem(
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
        // iOS Settings row: plain row inside the group container,
        // colored squircle icon, no inner panel.
        Box(modifier = modifier.fillMaxWidth()) {
        Item(
            icon = {
                Box(
                    modifier = Modifier.size(29.dp)
                        .background(
                            if (enabled) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surfaceContainerHighest,
                            RoundedCornerShape(7.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(
                        icon, null, Modifier.size(18.dp),
                        tint = if (enabled) Color.White else colors.disabled
                    )
                }
            },
            summary = if (summary == null) null else {
                {
                    M3Text(
                        text = summary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.summary,
                        textAlign = TextAlign.Start,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            },
            trailing = trailing,
            onClick = onClick,
            enabled = enabled,
            dark = dark
        ) {
            M3Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = if (enabled) colors.title else colors.disabled,
                textAlign = TextAlign.Start,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        }
    }

    @Composable
    internal fun SettingSwitchItem(
        icon: ImageVector,
        title: String,
        checked: Boolean,
        summary: String? = null,
        onCheckedChange: (Boolean) -> Unit
    ) {
        SettingItem(
            icon = icon,
            title = title,
            summary = summary,
            onClick = { onCheckedChange(!checked) },
            trailing = {
M3Switch(checked = checked)
            }
        )
    }

    @Composable
    internal fun CouiProgressBar(progress: Float) {
        LinearProgressIndicator(
            progress = { progress.coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxWidth().height(4.dp),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceContainerHighest
        )
    }

    @Composable
    internal fun DialogBody(
        text: String,
        monospace: Boolean = false,
        maxHeight: Dp = 260.dp
    ) {
        val scheme = CouiTheme.colorScheme
        val style = rememberCouiTextStyle(CouiTextKind.Body).let {
            if (monospace) it.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp) else it
        }
        SelectionContainer {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = maxHeight)
                    .clip(MaterialTheme.shapes.large)
                    .background(scheme.onSurface.copy(alpha = if (CouiTheme.isDark) 0.10f else 0.06f), MaterialTheme.shapes.large)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                BasicText(
                    text = text,
                    style = style.copy(color = scheme.onSurface)
                )
            }
        }
    }

    @Composable
    internal fun DialogLink(text: String, onClick: () -> Unit) {
        Text(
            text = text,
            kind = CouiTextKind.PreferenceTitle,
            color = CouiTheme.colorScheme.accent,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.large)
                .background(CouiTheme.colorScheme.accent.copy(alpha = if (CouiTheme.isDark) 0.18f else 0.12f), MaterialTheme.shapes.large)
                .clickable(onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 13.dp)
        )
    }

    /* ===== Dialogs ===== */

    internal fun installApk(file: File): Boolean {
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

    /**
     * iOS re-tap behavior: tapping the already-selected tab scrolls
     * its list back to the top. The handled tick is remembered per
     * composition so entering a tab never triggers a stale request.
     */
    @Composable
    internal fun ScrollToTopOnReselect(forTab: AppTab, listState: LazyListState) {
        var handledTick by remember { mutableStateOf(tabReselectTick) }
        LaunchedEffect(tabReselectTick) {
            if (tabReselectTick != handledTick) {
                handledTick = tabReselectTick
                if (tabReselectTarget == forTab) {
                    if (uiSettings.reduceAnimation) {
                        listState.scrollToItem(0)
                    } else {
                        listState.animateScrollToItem(0)
                    }
                }
            }
        }
    }

    /** Reports list scroll as iOS large-title collapse fraction. */
    @Composable
    internal fun ReportLargeTitleCollapse(listState: LazyListState) {
        LaunchedEffect(listState) {
            snapshotFlow {
                if (listState.firstVisibleItemIndex > 0) 1f
                else (listState.firstVisibleItemScrollOffset / 120f).coerceIn(0f, 1f)
            }.collect { largeTitleCollapse = it }
        }
    }

    /** Skeleton placeholder while the backend status is being checked. */
    @Composable
    internal fun BackendSkeleton() {
        val scheme = MaterialTheme.colorScheme
        val transition = rememberInfiniteTransition(label = "backendSkeleton")
        val pulse by transition.animateFloat(
            initialValue = 0.45f,
            targetValue = 0.85f,
            animationSpec = infiniteRepeatable(
                animation = tween(700),
                repeatMode = RepeatMode.Reverse
            ),
            label = "backendSkeletonPulse"
        )
        val alpha = if (uiSettings.reduceAnimation) 0.65f else pulse
        // Same geometry as StatusText: 12dp dot + status bar,
        // detail bar inset 20dp (dot + 8dp gap) below.
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = getString(R.string.backend_checking) },
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .clip(CircleShape)
                        .background(
                            scheme.surfaceContainerHigh.copy(alpha = alpha),
                            CircleShape
                        )
                )
                Box(
                    modifier = Modifier
                        .width(180.dp)
                        .height(17.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            scheme.surfaceContainerHigh.copy(alpha = alpha),
                            RoundedCornerShape(6.dp)
                        )
                )
            }
            Box(
                modifier = Modifier
                    .padding(start = 20.dp)
                    .width(140.dp)
                    .height(15.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(
                        scheme.surfaceContainer.copy(alpha = alpha),
                        RoundedCornerShape(6.dp)
                    )
            )
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    internal fun HomeScreen(inner: PaddingValues) {
        LaunchedEffect(Unit) { refreshHistory() }
        val homeListState = rememberLazyListState()
        ReportLargeTitleCollapse(homeListState)
        ScrollToTopOnReselect(AppTab.HOME, homeListState)
        PullToRefreshBox(
            isRefreshing = backendRefreshing,
            onRefresh = { refreshBackendStatus() },
            modifier = Modifier.fillMaxSize()
        ) {
        LazyColumn(
            state = homeListState,
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(
                if (uiSettings.density == FalcateDensity.COMPACT) 12.dp else 16.dp
            ),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + FalcateSpacing.screenTop,
                start = FalcateSpacing.screenInset,
                end = FalcateSpacing.screenInset,
                bottom = inner.calculateBottomPadding() + FalcateSpacing.screenBottomExtra
            )
        ) {
            item {
                if (backendChecking || backendRefreshing) {
                    BackendSkeleton()
                } else {
                    StatusText(granted = binderReady && authorized)
                }
            }
            item {
                HomeListCard()
            }
            item {
                PrimaryActionCard()
            }
            item {
                DeviceOverviewCard()
            }
        }
        }
    }

    /**
     * iOS grouped-list hairline separator: inset from the leading edge
     * (aligned with row text), no border around the group itself.
     */
    @Composable
    internal fun GroupedHairline(startInset: Dp = 72.dp) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = startInset)
                .height(0.5.dp)
                .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
        )
    }

    @Composable
    internal fun DeviceOverviewCard() {
        val colors = CouiPageDefaults.themeColors()
        val wirelessReady = WirelessAdb.connected
        val backendReady = binderReady && authorized
        var expanded by remember { mutableStateOf(false) }
        HomeStackCard(
            cardColor = MaterialTheme.colorScheme.surfaceContainerLow,
            stackColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                M3Text(
                    text = stringResource(R.string.device_system),
                    style = MaterialTheme.typography.bodyLarge,
                    color = colors.title,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                // One-tap copy of the whole device summary.
                IconButton(
                    onClick = {
                        val info = listOf(
                            deviceModel.ifBlank { Build.MANUFACTURER },
                            "Android ${Build.VERSION.RELEASE}",
                            getString(R.string.selinux_label) + " " +
                                selinuxText.ifBlank { getString(R.string.unknown) },
                            exploit.fullLabel,
                            kernelVersion,
                            Build.DEVICE,
                            Build.DISPLAY.ifBlank { Build.ID },
                            Build.FINGERPRINT
                        ).joinToString("\n")
                        val cm = getSystemService(ClipboardManager::class.java)
                        cm?.setPrimaryClip(ClipData.newPlainText("device", info))
                        Toast.makeText(this@MainActivity, R.string.copied, Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier.size(40.dp).clip(FalcateChipShape)
                ) {
                    AppIcon(
                        Icons.Filled.ContentCopy,
                        stringResource(R.string.device_system),
                        Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                AppIcon(
                    Icons.Filled.KeyboardArrowRight,
                    null,
                    Modifier.size(18.dp).graphicsLayer {
                        rotationZ = if (expanded) -90f else 90f
                    },
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
                )
            }
            // Grouped list (Settings iOS): plain rows in one group,
            // hairline separators inset between rows, no outer border.
            // Jenis and kernel stay in the expanded details, no repeats.
            GroupedHairline()
            SettingItem(
                Icons.Filled.Smartphone,
                deviceModel.ifBlank { Build.MANUFACTURER },
                summary = stringResource(R.string.device_model)
            )
            GroupedHairline()
            SettingItem(
                Icons.Filled.Info,
                "Android ${Build.VERSION.RELEASE}",
                summary = stringResource(R.string.selinux_label) + " " +
                    selinuxText.ifBlank { getString(R.string.unknown) }
            )
            GroupedHairline()
            SettingItem(
                Icons.Filled.CheckBox,
                if (exploit == ExploitKind.UNSUPPORTED) {
                    stringResource(R.string.home_unsupported)
                } else {
                    stringResource(R.string.profile_match)
                }
            )
            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    GroupedHairline()
                    SettingItem(
                        Icons.Filled.BugReport,
                        stringResource(R.string.exploit_method),
                        summary = exploit.fullLabel
                    )
                    GroupedHairline()
                    SettingItem(
                        Icons.Filled.DeveloperBoard,
                        stringResource(R.string.kernel_version),
                        summary = kernelVersion,
                        onClick = {
                            val cm = getSystemService(ClipboardManager::class.java)
                            cm?.setPrimaryClip(ClipData.newPlainText("kernel", kernelVersion))
                            Toast.makeText(this@MainActivity, R.string.copied, Toast.LENGTH_SHORT).show()
                        },
                        trailing = {
                            Box(contentAlignment = Alignment.Center) {
                                AppIcon(
                                    Icons.Filled.ContentCopy,
                                    stringResource(R.string.copy_kernel),
                                    Modifier.size(20.dp)
                                )
                            }
                        }
                    )
                    GroupedHairline()
                    SettingItem(
                        Icons.Filled.DeveloperBoard,
                        stringResource(R.string.device_codename),
                        summary = Build.DEVICE.ifBlank { getString(R.string.unknown) }
                    )
                    GroupedHairline()
                    SettingItem(
                        Icons.Filled.DeveloperBoard,
                        stringResource(R.string.build_id),
                        summary = Build.DISPLAY.ifBlank { Build.ID.ifBlank { getString(R.string.unknown) } }
                    )
                    GroupedHairline()
                    SettingItem(
                        Icons.Filled.Fingerprint,
                        stringResource(R.string.system_fingerprint),
                        summary = Build.FINGERPRINT
                    )
                    GroupedHairline()
                    SettingItem(
                        Icons.Filled.CheckBox,
                        stringResource(R.string.system_diagnostics),
                        summary = when {
                            backendReady && wirelessReady -> "Wireless ADB connected • Backend ready"
                            backendReady -> "Backend ready • Wireless ADB disconnected"
                            authorized -> "Shizuku authorized • Backend starting"
                            else -> "Backend not ready • Check Shizuku authorization"
                        }
                    )
                }
            }
        }
        if (exploit == ExploitKind.V2562) {
            HomeStackCard(
                cardColor = MaterialTheme.colorScheme.tertiaryContainer,
                stackColor = MaterialTheme.colorScheme.tertiary
            ) {
                SettingItem(
                    Icons.Filled.Warning,
                    stringResource(R.string.vivo_chain_warning_title),
                    summary = stringResource(R.string.vivo_chain_warning)
                )
            }
        }
        if (exploit == ExploitKind.CVE61258_X300PRO) {
            HomeStackCard(
                cardColor = MaterialTheme.colorScheme.tertiaryContainer,
                stackColor = MaterialTheme.colorScheme.tertiary
            ) {
                SettingItem(
                    Icons.Filled.Warning,
                    stringResource(R.string.v2502_chain_warning_title),
                    summary = stringResource(R.string.v2502_chain_warning)
                )
            }
        }
    }

    @Composable
    internal fun SystemDiagnosticsCard() {
        val colors = CouiPageDefaults.themeColors()
        val wirelessReady = WirelessAdb.connected
        val backendReady = binderReady && authorized
        HomeStackCard(
            cardColor = MaterialTheme.colorScheme.surfaceContainerLow,
            stackColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) {
            SettingItem(
                Icons.Filled.Wifi,
                "Wireless ADB",
                summary = if (wirelessReady) "Connected" else "Not connected"
            )
            SettingItem(
                Icons.Filled.Security,
                "Shizuku Authorization",
                summary = if (authorized) "Authorized" else "Not authorized"
            )
            SettingItem(
                Icons.Filled.CheckBox,
                stringResource(R.string.privileged_backend),
                summary = if (backendReady) "Ready" else "Waiting for connection or authorization"
            )
        }
    }

    /** iOS status badge: circle outline + check. */
    @Composable
    internal fun StatusBadge(tint: Color, modifier: Modifier = Modifier) {
        Canvas(modifier) {
            val stroke = 6.dp.toPx()
            drawCircle(color = tint, style = Stroke(width = stroke))
            val path = Path().apply {
                moveTo(size.width * 0.27f, size.height * 0.52f)
                lineTo(size.width * 0.43f, size.height * 0.68f)
                lineTo(size.width * 0.72f, size.height * 0.35f)
            }
            drawPath(path = path, color = tint, style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
    }

    /** iOS grouped section header: small secondary label, no marker. */
    @Composable
    internal fun PanelTitle(text: String, modifier: Modifier = Modifier) {
        Row(
            modifier = modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            M3Text(
                text = text.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }

    @Composable
    internal fun HomeStackCard(
        cardColor: Color,
        stackColor: Color,
        content: @Composable () -> Unit
    ) {
        // iOS grouped card: large radius, plain surface, no outline.
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = FalcateGroupedShape,
            color = cardColor,
            contentColor = MaterialTheme.colorScheme.onSurface
        ) {
            Column { content() }
        }
    }

    /** States carried by the status mark. */
    internal enum class StatusMarkKind { READY, NEEDS_AUTH, UNSUPPORTED, RUNNING }

    /**
     * iOS status dot: one plain semantic dot, no glyph. Green ready,
     * orange needs authorization, red unsupported; running is an iOS
     * activity spinner. The status text carries the words, the dot only
     * carries the state color, breathing gently unless reduced motion.
     */
    @Composable
    internal fun BreathingDot(
        color: Color,
        kind: StatusMarkKind,
        periodMs: Int,
        reduceMotion: Boolean
    ) {
        val transition = rememberInfiniteTransition(label = "breathingDot")
        val pulse by transition.animateFloat(
            initialValue = 0.82f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(periodMs),
                repeatMode = RepeatMode.Reverse
            ),
            label = "breathingDotPulse"
        )
        val spin by transition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(900, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "statusMarkSpin"
        )
        val scale = if (reduceMotion || kind == StatusMarkKind.RUNNING) 1f else pulse
        Canvas(
            modifier = Modifier
                .size(if (kind == StatusMarkKind.RUNNING) 18.dp else 12.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    if (kind == StatusMarkKind.RUNNING && !reduceMotion) {
                        rotationZ = spin
                    }
                }
        ) {
            val w = size.width
            val h = size.height
            if (kind == StatusMarkKind.RUNNING) {
                // iOS activity indicator: eight spokes, fading tail.
                for (i in 0 until 8) {
                    val angle = Math.toRadians(i * 45.0 - 90.0)
                    val cos = kotlin.math.cos(angle).toFloat()
                    val sin = kotlin.math.sin(angle).toFloat()
                    drawLine(
                        color = color.copy(alpha = 0.25f + 0.75f * i / 7f),
                        start = Offset(w / 2 + cos * w * 0.20f, h / 2 + sin * h * 0.20f),
                        end = Offset(w / 2 + cos * w * 0.42f, h / 2 + sin * h * 0.42f),
                        strokeWidth = w * 0.11f,
                        cap = StrokeCap.Round
                    )
                }
                return@Canvas
            }
            drawCircle(color = color, radius = w / 2f)
        }
    }

    /**
     * Status option 2 (Bias, 2026-12-23): plain text under the
     * title, no pill or card background. Semantic status dot
     * (green ready, orange needs authorization, red unsupported,
     * spinner while running) + Semibold status line, secondary
     * detail line below, aligned with the large-title inset.
     * State logic and copy are exactly as before; screen readers
     * get the full status text.
     */
    @Composable
    internal fun StatusText(granted: Boolean) {
        val scheme = MaterialTheme.colorScheme
        val backendName = PrivService.pick()?.label ?: "Wireless ADB"
        val unsupported = exploit == ExploitKind.UNSUPPORTED
        val statusDescription = when {
            unsupported -> stringResource(R.string.home_unsupported)
            busy -> stringResource(R.string.running)
            granted -> stringResource(R.string.home_ready) + " \u00b7 " +
                stringResource(R.string.backend_connected, backendName) +
                " \u00b7 " + stringResource(R.string.profile_match)
            else -> stringResource(R.string.home_needs_backend) + " \u00b7 " +
                stringResource(R.string.backend_not_connected, backendName)
        }
        // Fixed iOS semantic colors so ready always reads green and
        // unsupported always red, whatever the Monet seed is.
        val darkSurface = scheme.background.luminance() < 0.5f
        val statusColor = when {
            unsupported -> if (darkSurface) Color(0xFFFF453A) else Color(0xFFFF3B30)
            busy -> scheme.primary
            granted -> if (darkSurface) Color(0xFF30D158) else Color(0xFF34C759)
            else -> if (darkSurface) Color(0xFFFF9F0A) else Color(0xFFFF9500)
        }
        val statusLine = when {
            unsupported -> stringResource(R.string.home_unsupported)
            busy -> stringResource(R.string.running)
            granted -> stringResource(R.string.backend_connected, backendName)
            else -> stringResource(R.string.backend_not_connected, backendName)
        }
        val detailLine = when {
            granted && !busy && !unsupported -> stringResource(R.string.profile_match)
            !granted && !busy && !unsupported -> stringResource(R.string.home_needs_backend)
            else -> null
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = statusDescription }
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BreathingDot(
                    color = statusColor,
                    kind = when {
                        unsupported -> StatusMarkKind.UNSUPPORTED
                        busy -> StatusMarkKind.RUNNING
                        granted -> StatusMarkKind.READY
                        else -> StatusMarkKind.NEEDS_AUTH
                    },
                    periodMs = when {
                        unsupported -> 1600
                        busy -> 550
                        granted -> 1400
                        else -> 800
                    },
                    reduceMotion = uiSettings.reduceAnimation
                )
                M3Text(
                    text = statusLine,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = scheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
            }
            if (detailLine != null) {
                M3Text(
                    text = detailLine,
                    style = MaterialTheme.typography.bodyMedium,
                    color = scheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    // Aligned with the status text: dot (12dp) + gap (8dp).
                    modifier = Modifier.padding(start = 20.dp, top = 2.dp)
                )
            }
        }
    }

    /**
     * Option 3 (Bias, 2026-12-23): Verify / Wireless ADB as iOS
     * grouped action rows, Settings style. One grouped card, two
     * centered blue Regular rows, hairline between. Tap actions,
     * enabled and busy states are exactly as before.
     */
    @Composable
    internal fun PrimaryActionCard() {
        val scheme = MaterialTheme.colorScheme
        val ctaHaptics = LocalHapticFeedback.current
        val wirelessReady = WirelessAdb.connected
        val label = when {
            busy -> stringResource(R.string.running)
            !binderReady -> stringResource(R.string.one_click_root)
            !authorized -> stringResource(R.string.grant_shizuku)
            ksuActive -> stringResource(R.string.verify_or_reroot)
            else -> stringResource(R.string.root_with_manager, manager.fullLabel)
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = FalcateGroupedShape,
            color = scheme.surfaceContainerLow,
            contentColor = scheme.onSurface
        ) {
            Column {
                GroupedActionRow(
                    text = label,
                    enabled = !busy,
                    showSpinner = busy,
                    onClick = {
                        if (uiSettings.haptics) {
                            ctaHaptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        }
                        when {
                            !binderReady -> startWirelessAdbPairing()
                            !authorized -> PrivService.request(REQ_SHIZUKU)
                            // Confirmation only: the confirmed action is the exact
                            // same runFlow() as before, with no new validation.
                            else -> showPreflight = true
                        }
                    }
                )
                GroupedHairline(startInset = 0.dp)
                GroupedActionRow(
                    text = if (wirelessReady) {
                        stringResource(R.string.wireless_adb_connected_button)
                    } else {
                        stringResource(R.string.wireless_adb_button)
                    },
                    enabled = !busy,
                    showSpinner = false,
                    onClick = {
                        if (uiSettings.haptics) {
                            ctaHaptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                        startWirelessAdbPairing()
                    }
                )
            }
        }
    }

    @Composable
    internal fun GroupedActionRow(
        text: String,
        enabled: Boolean,
        showSpinner: Boolean,
        onClick: () -> Unit
    ) {
        val scheme = MaterialTheme.colorScheme
        val press = remember { MutableInteractionSource() }
        val pressed by press.collectIsPressedAsState()
        // iOS row press: subtle gray highlight, no ripple, no scale.
        val rowBackground by animateColorAsState(
            targetValue = if (pressed && enabled) {
                scheme.onSurface.copy(alpha = 0.08f)
            } else {
                Color.Transparent
            },
            animationSpec = tween(if (uiSettings.reduceAnimation) 0 else 120),
            label = "groupedActionPress"
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .background(rowBackground)
                .clickable(
                    interactionSource = press,
                    indication = null,
                    enabled = enabled,
                    role = Role.Button
                ) { onClick() }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (showSpinner) {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    color = scheme.primary,
                    strokeWidth = 2.dp
                )
                Spacer(Modifier.width(10.dp))
            }
            M3Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Normal,
                color = scheme.primary.copy(alpha = if (enabled) 1f else 0.35f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }

    /**
     * Option A: iOS grouped list (Settings style) replacing the old
     * two-line segmented panel. One grouped card, three plain rows,
     * no subtitles; the current manager is the gray value on the
     * right of the Root manager row. Tap destinations unchanged:
     * manager sheet, Extras page, Manual page.
     */
    @Composable
    internal fun HomeListCard() {
        val scheme = MaterialTheme.colorScheme
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = FalcateGroupedShape,
            color = scheme.surfaceContainerLow,
            contentColor = scheme.onSurface
        ) {
            Column {
                HomeMenuRow(
                    title = stringResource(R.string.root_manager),
                    value = manager.fullLabel,
                    onClick = { showManagerSheet = true },
                    onLongClick = { showManagerContext = true }
                )
                GroupedHairline(startInset = 16.dp)
                HomeMenuRow(
                    title = stringResource(R.string.extras),
                    value = null,
                    onClick = { showExtras = true }
                )
                GroupedHairline(startInset = 16.dp)
                HomeMenuRow(
                    title = stringResource(R.string.manual),
                    value = null,
                    onClick = { showManual = true }
                )
            }
        }
    }

    @OptIn(ExperimentalFoundationApi::class)
    @Composable
    internal fun HomeMenuRow(
        title: String,
        value: String?,
        onClick: () -> Unit,
        onLongClick: (() -> Unit)? = null
    ) {
        val scheme = MaterialTheme.colorScheme
        val rowHaptics = LocalHapticFeedback.current
        val tap: () -> Unit = {
            if (uiSettings.haptics) {
                rowHaptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            }
            onClick()
        }
        val pressModifier = if (onLongClick != null) {
            Modifier.combinedClickable(
                onClick = tap,
                onLongClick = {
                    if (uiSettings.haptics) {
                        rowHaptics.performHapticFeedback(HapticFeedbackType.LongPress)
                    }
                    onLongClick()
                }
            )
        } else {
            Modifier.clickable { tap() }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .then(pressModifier)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            M3Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            if (value != null) {
                M3Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge,
                    color = scheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            ForwardArrow()
        }
    }

    @Composable
    internal fun HomePanelRow(
        icon: ImageVector,
        title: String,
        summary: String,
        iconContainer: Color? = null,
        iconTint: Color? = null,
        onClick: () -> Unit,
    ) {
        val scheme = MaterialTheme.colorScheme
        ListItem(
            headlineContent = {
                M3Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            supportingContent = {
                M3Text(
                    text = summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = scheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            leadingContent = {
                Box(
                    modifier = Modifier.size(36.dp)
                        .background(iconContainer ?: scheme.primary, RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(icon, null, Modifier.size(20.dp), tint = iconTint ?: Color.White)
                }
            },
            trailingContent = {
                AppIcon(
                    Icons.Filled.KeyboardArrowRight, null,
                    Modifier.size(18.dp),
                    tint = scheme.onSurfaceVariant.copy(alpha = 0.55f)
                )
            },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent),
            modifier = Modifier
                .clip(MaterialTheme.shapes.large)
                .clickable { onClick() }
        )
    }

    internal fun managerVersion(kind: ManagerKind): String? = runCatching {
        packageManager.getPackageInfo(kind.pkg, 0).versionName
    }.getOrNull()?.takeIf { it.isNotBlank() }

    internal fun managerInstalledLabel(kind: ManagerKind): String {
        val version = managerVersion(kind)
        return if (version.isNullOrBlank()) {
            getString(R.string.manager_not_installed)
        } else {
            getString(R.string.manager_installed_version, version)
        }
    }

    /** Dedicated Root manager page; selecting only stores the choice. */
    @Composable
    internal fun ManagerScreen(inner: PaddingValues) {
        val scheme = MaterialTheme.colorScheme
        LazyColumn(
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
                    shape = MaterialTheme.shapes.large,
                    color = scheme.tertiaryContainer,
                    contentColor = scheme.onTertiaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = FalcateSpacing.cardPaddingHorizontal, vertical = FalcateSpacing.cardPaddingVertical),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AppIcon(Icons.Filled.Warning, null, Modifier.size(24.dp))
                        M3Text(
                            text = stringResource(R.string.manager_change_note),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    managerChoices().chunked(2).forEach { rowChoices ->
                        Row(
                            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowChoices.forEach { choice ->
                                val selected = choice == manager
                                Surface(
                                    shape = MaterialTheme.shapes.extraLarge,
                                    color = if (selected) scheme.primary.copy(alpha = 0.12f) else scheme.surface,
                                    contentColor = scheme.onSurface,
                                    modifier = Modifier.weight(1f).fillMaxHeight().m3Tonal()
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .clickable { selectManager(choice) }
                                            .padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Spacer(Modifier.weight(1f))
                                            if (selected) {
                                                AppIcon(Icons.Filled.Check, null, Modifier.size(24.dp), tint = scheme.primary)
                                            }
                                        }
                                        M3Text(
                                            text = choice.fullLabel,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        ManagerInstalledBadge(choice)
                                    }
                                }
                            }
                            if (rowChoices.size == 1) Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }


    /** Neat iOS badge: green tint when installed, gray when not. */
    @Composable
    internal fun ManagerInstalledBadge(kind: ManagerKind) {
        val scheme = MaterialTheme.colorScheme
        val version = managerVersion(kind)
        val installed = version != null
        val darkSurface = scheme.background.luminance() < 0.5f
        Surface(
            shape = FalcatePillShape,
            color = if (installed) {
                if (darkSurface) Color(0xFF30D158).copy(alpha = 0.18f)
                else Color(0xFF34C759).copy(alpha = 0.14f)
            } else {
                scheme.surfaceContainerHigh
            },
            contentColor = if (installed) {
                if (darkSurface) Color(0xFF30D158) else Color(0xFF248A3D)
            } else {
                scheme.onSurfaceVariant
            }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .background(
                            if (installed) {
                                if (darkSurface) Color(0xFF30D158) else Color(0xFF34C759)
                            } else {
                                scheme.onSurfaceVariant.copy(alpha = 0.55f)
                            },
                            FalcatePillShape
                        )
                )
                M3Text(
                    text = managerInstalledLabel(kind),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }

    /**
     * iOS sheet for choosing the root manager: grouped rows with the
     * installed badge and a blue check on the current choice. Selecting
     * only stores the choice (same selectManager path, undo toast kept).
     */
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    internal fun ManagerSheet() {
        if (!showManagerSheet) return
        val scheme = MaterialTheme.colorScheme
        ModalBottomSheet(
            onDismissRequest = { showManagerSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            containerColor = scheme.surface,
            contentColor = scheme.onSurface,
            dragHandle = {
                Box(
                    modifier = Modifier
                        .padding(top = 10.dp, bottom = 4.dp)
                        .size(width = 40.dp, height = 5.dp)
                        .background(
                            scheme.onSurfaceVariant.copy(alpha = 0.35f),
                            FalcatePillShape
                        )
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = FalcateSpacing.screenInset)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                M3Text(
                    text = stringResource(R.string.root_manager),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = FalcateGroupedShape,
                    color = scheme.surfaceContainerLow,
                    contentColor = scheme.onSurface
                ) {
                    Column {
                        managerChoices().forEachIndexed { index, choice ->
                            if (index > 0) GroupedHairline()
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectManager(choice)
                                        showManagerSheet = false
                                    }
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    M3Text(
                                        text = choice.fullLabel,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    ManagerInstalledBadge(choice)
                                }
                                if (choice == manager) {
                                    AppIcon(
                                        Icons.Filled.Check,
                                        null,
                                        Modifier.size(22.dp),
                                        tint = scheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
                M3Text(
                    text = stringResource(R.string.manager_change_note),
                    style = MaterialTheme.typography.bodyMedium,
                    color = scheme.onSurfaceVariant
                )
            }
        }
    }

    /**
     * iOS context sheet from long-pressing the Root manager row:
     * grouped plain rows, same sheet chrome as ManagerSheet.
     * Every action closes the sheet first.
     */
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    internal fun ManagerContextSheet() {
        if (!showManagerContext) return
        val scheme = MaterialTheme.colorScheme
        ModalBottomSheet(
            onDismissRequest = { showManagerContext = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            containerColor = scheme.surface,
            contentColor = scheme.onSurface,
            dragHandle = {
                Box(
                    modifier = Modifier
                        .padding(top = 10.dp, bottom = 4.dp)
                        .size(width = 40.dp, height = 5.dp)
                        .background(
                            scheme.onSurfaceVariant.copy(alpha = 0.35f),
                            FalcatePillShape
                        )
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = FalcateSpacing.screenInset)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                M3Text(
                    text = manager.fullLabel,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = FalcateGroupedShape,
                    color = scheme.surfaceContainerLow,
                    contentColor = scheme.onSurface
                ) {
                    Column {
                        ManagerContextRow(stringResource(R.string.context_open_manager)) {
                            showManagerContext = false
                            launchManager()
                        }
                        GroupedHairline(startInset = 16.dp)
                        ManagerContextRow(stringResource(R.string.context_change_manager)) {
                            showManagerContext = false
                            showManagerSheet = true
                        }
                        GroupedHairline(startInset = 16.dp)
                        ManagerContextRow(stringResource(R.string.context_copy_manager)) {
                            showManagerContext = false
                            val cm = getSystemService(ClipboardManager::class.java)
                            cm?.setPrimaryClip(
                                ClipData.newPlainText(
                                    "manager",
                                    "${manager.fullLabel} (${manager.pkg})"
                                )
                            )
                            Toast.makeText(
                                this@MainActivity, R.string.copied, Toast.LENGTH_SHORT
                            ).show()
                        }
                        GroupedHairline(startInset = 16.dp)
                        ManagerContextRow(stringResource(R.string.context_copy_device)) {
                            showManagerContext = false
                            // Same device summary as the one-tap copy
                            // in DeviceOverviewCard.
                            val info = listOf(
                                deviceModel.ifBlank { Build.MANUFACTURER },
                                "Android ${Build.VERSION.RELEASE}",
                                getString(R.string.selinux_label) + " " +
                                    selinuxText.ifBlank { getString(R.string.unknown) },
                                exploit.fullLabel,
                                kernelVersion,
                                Build.DEVICE,
                                Build.DISPLAY.ifBlank { Build.ID },
                                Build.FINGERPRINT
                            ).joinToString("\n")
                            val cm = getSystemService(ClipboardManager::class.java)
                            cm?.setPrimaryClip(ClipData.newPlainText("device", info))
                            Toast.makeText(
                                this@MainActivity, R.string.copied, Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }
        }
    }

    @Composable
    internal fun ManagerContextRow(title: String, onClick: () -> Unit) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            M3Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
        }
    }

    /**
     * Pairing prompts as iOS alerts (M3Dialog) instead of native
     * AlertDialogs; same titles, messages, intents and skip.
     * startWirelessAdbPairing only sets pairingPrompt.
     */
    @Composable
    internal fun PairingPromptDialog() {
        val scheme = MaterialTheme.colorScheme
        when (pairingPrompt) {
            PairingPrompt.NOTIFICATIONS -> M3Dialog(
                onDismissRequest = { pairingPrompt = null },
                title = stringResource(R.string.pairing_notification_required_title),
                confirmAction = M3DialogAction(
                    text = stringResource(R.string.pairing_notification_settings),
                    primary = true,
                    onClick = {
                        pairingPrompt = null
                        runCatching {
                            startActivity(
                                Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                                    .putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
                            )
                        }
                    }
                ),
                dismissAction = M3DialogAction(
                    text = stringResource(R.string.accessibility_prompt_skip),
                    onClick = { pairingPrompt = null }
                )
            ) {
                M3Text(
                    text = stringResource(R.string.pairing_notification_required_message),
                    style = MaterialTheme.typography.bodyMedium,
                    color = scheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
            PairingPrompt.ACCESSIBILITY -> M3Dialog(
                onDismissRequest = { pairingPrompt = null },
                title = stringResource(R.string.accessibility_prompt_title),
                confirmAction = M3DialogAction(
                    text = stringResource(R.string.accessibility_prompt_open),
                    primary = true,
                    onClick = {
                        pairingPrompt = null
                        runCatching {
                            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                        }
                    }
                ),
                dismissAction = M3DialogAction(
                    text = stringResource(R.string.accessibility_prompt_skip),
                    onClick = { pairingPrompt = null }
                )
            ) {
                M3Text(
                    text = stringResource(R.string.accessibility_prompt_message),
                    style = MaterialTheme.typography.bodyMedium,
                    color = scheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
            null -> Unit
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    internal fun PreflightSheet() {
        if (!showPreflight) return
        val scheme = MaterialTheme.colorScheme
        val preflightHaptics = LocalHapticFeedback.current
        val backendName = PrivService.pick()?.label ?: "Wireless ADB"
        val activeExtras = buildList {
            if (antiRootGuard) add(getString(R.string.after_root_disable_popup))
            if (softRebootAfter) add(getString(R.string.after_root_soft_reboot))
            if (autoRootOnBoot) add(getString(R.string.auto_root_on_boot))
            if (unloadGuard) add(getString(R.string.after_root_unload_guard))
            if (susfsSupport) add(getString(R.string.susfs_support))
            if (vfsSupport) add(getString(R.string.vfs_support))
        }
        // iOS sheet entrance: content rises and fades in with a soft
        // spring after the sheet itself slides up.
        val entrance = remember { Animatable(if (uiSettings.reduceAnimation) 1f else 0f) }
        LaunchedEffect(Unit) {
            if (!uiSettings.reduceAnimation) {
                entrance.animateTo(
                    1f,
                    spring(dampingRatio = 0.82f, stiffness = 260f)
                )
            }
        }
        ModalBottomSheet(
            onDismissRequest = { showPreflight = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            containerColor = scheme.background,
            contentColor = scheme.onSurface,
            dragHandle = {
                Box(
                    modifier = Modifier
                        .padding(top = 10.dp, bottom = 4.dp)
                        .size(width = 40.dp, height = 5.dp)
                        .background(
                            scheme.onSurfaceVariant.copy(alpha = 0.35f),
                            FalcatePillShape
                        )
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer {
                        alpha = entrance.value
                        translationY = (1f - entrance.value) * 36f
                    }
                    .navigationBarsPadding()
                    .padding(horizontal = FalcateSpacing.screenInset)
                    .padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    M3Text(
                        text = stringResource(R.string.preflight_title),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    M3Text(
                        text = deviceModel.ifBlank { Build.MANUFACTURER } +
                            " \u00b7 " + kernelVersion,
                        style = MaterialTheme.typography.bodySmall,
                        color = scheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                // Compact iOS grouped list: one white/dark group, hairline
                // separators inset to the text, no card per row.
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = scheme.surface,
                    contentColor = scheme.onSurface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        PreflightRow(R.string.preflight_manager, manager.fullLabel)
                        PreflightSeparator()
                        PreflightRow(
                            R.string.preflight_backend,
                            if (authorized) {
                                stringResource(R.string.backend_authorized, backendName)
                            } else {
                                stringResource(R.string.backend_not_authorized, backendName)
                            }
                        )
                        PreflightSeparator()
                        PreflightRow(R.string.preflight_profile, exploit.fullLabel)
                        PreflightSeparator()
                        PreflightRow(
                            R.string.preflight_extras,
                            if (activeExtras.isEmpty()) {
                                stringResource(R.string.preflight_none)
                            } else {
                                activeExtras.joinToString(", ")
                            }
                        )
                    }
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 4.dp)
                ) {
                    AppIcon(
                        Icons.Filled.Warning, null, Modifier.size(18.dp),
                        tint = Color(0xFFFF9500)
                    )
                    M3Text(
                        text = stringResource(R.string.preflight_warning),
                        style = MaterialTheme.typography.bodySmall,
                        color = scheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = { showPreflight = false },
                        modifier = Modifier.heightIn(min = 56.dp)
                    ) {
                        M3Text(text = stringResource(R.string.preflight_cancel))
                    }
                    Button(
                        onClick = {
                            if (uiSettings.haptics) {
                                preflightHaptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            }
                            showPreflight = false
                            runFlow()
                        },
                        enabled = !busy,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp),
                        shape = FalcatePillShape
                    ) {
                        M3Text(
                            text = stringResource(R.string.preflight_confirm),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }

    @Composable
    internal fun PreflightSeparator() {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp)
                .height(0.5.dp)
                .background(MaterialTheme.colorScheme.outlineVariant)
        )
    }

    @Composable
    internal fun PreflightRow(labelRes: Int, value: String) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            M3Text(
                text = stringResource(labelRes),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            M3Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.End,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
        }
    }

    /**
     * iOS result sheet after a manual root run: semantic status dot,
     * manager + duration, view-log and close actions. Presentation
     * only; shown from the existing runFlow completion.
     */
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    internal fun RootResultSheet() {
        val result = rootResult ?: return
        val scheme = MaterialTheme.colorScheme
        val dark = CouiTheme.isDark
        val accent = if (result) {
            if (dark) Color(0xFF30D158) else Color(0xFF34C759)
        } else {
            if (dark) Color(0xFFFF453A) else Color(0xFFFF3B30)
        }
        ModalBottomSheet(
            onDismissRequest = { rootResult = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            containerColor = scheme.background,
            contentColor = scheme.onSurface,
            dragHandle = {
                Box(
                    modifier = Modifier
                        .padding(top = 10.dp, bottom = 4.dp)
                        .size(width = 40.dp, height = 5.dp)
                        .background(
                            scheme.onSurfaceVariant.copy(alpha = 0.35f),
                            FalcatePillShape
                        )
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = FalcateSpacing.screenInset)
                    .padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(accent.copy(alpha = 0.14f), FalcatePillShape),
                    contentAlignment = Alignment.Center
                ) {
                    BreathingDot(
                        color = accent,
                        kind = if (result) StatusMarkKind.READY
                        else StatusMarkKind.UNSUPPORTED,
                        periodMs = 1600,
                        reduceMotion = true
                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    M3Text(
                        text = stringResource(
                            if (result) R.string.root_success_title
                            else R.string.root_failed_title
                        ),
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center
                    )
                    M3Text(
                        text = stringResource(
                            if (result) R.string.root_success_summary
                            else R.string.root_failed_summary,
                            manager.fullLabel, rootResultSeconds
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = scheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = {
                            rootResult = null
                            tab = AppTab.LOGS
                        },
                        modifier = Modifier.heightIn(min = 52.dp)
                    ) {
                        M3Text(text = stringResource(R.string.view_log))
                    }
                    Button(
                        onClick = { rootResult = null },
                        modifier = Modifier.weight(1f).heightIn(min = 52.dp),
                        shape = FalcatePillShape
                    ) {
                        M3Text(
                            text = stringResource(R.string.close),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }

    @Composable
    internal fun <T> DropdownItem(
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
                        Box(
                            modifier = Modifier
                                .clip(MaterialTheme.shapes.small)
                                .background(CouiTheme.colorScheme.accent.copy(alpha = if (CouiTheme.isDark) 0.16f else 0.10f), MaterialTheme.shapes.small)
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = label(selected),
                                kind = CouiTextKind.PreferenceValue,
                                color = CouiTheme.colorScheme.accent,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        AppIcon(Icons.Filled.ArrowDropDown, null, Modifier.size(24.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                onClick = { anchor.open { expanded = true } }
            )
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                shape = MaterialTheme.shapes.large,
                containerColor = MaterialTheme.colorScheme.surface,
            ) {
                values.forEach { value ->
                    DropdownMenuItem(
                        text = { M3Text(label(value)) },
                        leadingIcon = if (value == selected) {
                            { AppIcon(Icons.Filled.Check, null, Modifier.size(20.dp)) }
                        } else {
                            null
                        },
                        onClick = {
                            onSelect(value)
                            expanded = false
                        },
                        modifier = Modifier
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                            .clip(MaterialTheme.shapes.medium)
                            .background(
                                if (value == selected) {
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                                } else Color.Transparent,
                                MaterialTheme.shapes.medium
                            )
                    )
                }
            }
        }
    }

    @Composable
    internal fun InfoCard(
        kernelVersion: String,
        exploitLabel: String,
        deviceModel: String,
        fingerprint: String,
        selinux: String
    ) {
        val colors = CouiPageDefaults.themeColors()
        HomeStackCard(
            cardColor = MaterialTheme.colorScheme.surfaceContainerLow,
            stackColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) {
            SettingItem(Icons.Filled.DeveloperBoard, stringResource(R.string.kernel_version), summary = kernelVersion)
            SettingItem(Icons.Filled.BugReport, stringResource(R.string.exploit_method), summary = exploitLabel)
            SettingItem(Icons.Filled.Smartphone, stringResource(R.string.device_model), summary = deviceModel)
            SettingItem(Icons.Filled.Fingerprint, stringResource(R.string.system_fingerprint), summary = fingerprint)
            SettingItem(Icons.Filled.Security, stringResource(R.string.selinux_status), summary = selinux)
        }
        if (exploit == ExploitKind.V2562) {
            HomeStackCard(
                cardColor = MaterialTheme.colorScheme.tertiaryContainer,
                stackColor = MaterialTheme.colorScheme.tertiary
            ) {
                SettingItem(
                    Icons.Filled.Warning,
                    stringResource(R.string.vivo_chain_warning_title),
                    summary = stringResource(R.string.vivo_chain_warning)
                )
            }
        }
        if (exploit == ExploitKind.CVE99491_X300PRO) {
            M3Group {
                SettingItem(
                    Icons.Filled.Warning,
                    stringResource(R.string.v2502w_chain_warning_title),
                    summary = stringResource(R.string.v2502w_chain_warning)
                )
            }
        }
        if (exploit == ExploitKind.CVE61258_X300PRO) {
            HomeStackCard(
                cardColor = MaterialTheme.colorScheme.tertiaryContainer,
                stackColor = MaterialTheme.colorScheme.tertiary
            ) {
                SettingItem(
                    Icons.Filled.Warning,
                    stringResource(R.string.v2502_chain_warning_title),
                    summary = stringResource(R.string.v2502_chain_warning)
                )
            }
        }
    }

    /* ===== Extras ===== */

    internal fun addLog(line: String) {
        Log.i("PYB110", line)
        val stamped = "${timeFmt.format(java.util.Date())}  $line"
        HistoryStore.append(stamped)
        runOnUiThread {
            logs.add(stamped)
            if (tab != AppTab.LOGS &&
                (line.contains("error", true) || line.contains("fail", true))
            ) {
                unseenLogErrors++
            }
            if (logs.size > 4000) logs.removeRange(0, logs.size - 4000)
        }
    }

    internal fun refreshHistory() {
        lifecycleScope.launch(Dispatchers.IO) {
            val entries = HistoryStore.list(applicationContext)
            withContext(Dispatchers.Main) { historyEntries = entries }
        }
    }

    internal fun refreshAuth() {
        authorized = PrivService.granted()
        SelachWidgetState.update(
            this,
            if (binderReady && authorized) "Stellar terhubung" else "Belum terhubung",
            manager.fullLabel
        )
        maybeStartAutoRoot()
    }

    internal fun maybeStartAutoRoot() {
        if (!autoRootRequested) return
        if (busy) return
        if (!binderReady || !authorized) return
        autoRootRequested = false
        addLog("Auto root on boot: running")
        runFlow(showResultSheet = false)
    }

    internal fun refreshKsuAsync(onComplete: () -> Unit = {}) {
        if (PrivService.pick() == null) {
            backendChecking = false
            onComplete()
            return
        }
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val (active, se) = readDeviceState()
                withContext(Dispatchers.Main) {
                    ksuActive = active
                    selinuxText = se
                }
            } catch (t: Throwable) {
                // stay silent while the binder is not ready
            } finally {
                withContext(Dispatchers.Main) {
                    backendChecking = false
                    onComplete()
                }
            }
        }
    }

    /**
     * Pull-to-refresh: re-reads backend binder/auth/device state only.
     * Same reads as binder-received handling; root flow untouched.
     */
    internal fun refreshBackendStatus() {
        if (backendRefreshing) return
        backendRefreshing = true
        binderReady = PrivService.pick() != null
        refreshAuth()
        refreshStaticStateAsync()
        refreshHistory()
        if (binderReady) ShellSupervisorService.start(this)
        refreshKsuAsync { backendRefreshing = false }
        // Safety: never leave the refresh indicator spinning.
        lifecycleScope.launch {
            delay(4_000)
            backendRefreshing = false
        }
    }

    internal fun readDeviceState(): Pair<Boolean, String> {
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

    internal fun updateMonetEnabled(value: Boolean) {
        monetEnabled = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit()
            .putBoolean("falcate_monet_v2", value).apply()
    }

    internal fun updateAntiRootGuard(value: Boolean) {
        antiRootGuard = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("antiroot_guard", value).apply()
        addLog("Anti-root guard: ${if (value) "on (stop riskdetect HAL; restored on reboot)" else "off"}")
    }

    internal fun requestShellBinder() {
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

    internal fun startWirelessAdbPairing() {
        StellarSettings.init(this)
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
            pairingPrompt = PairingPrompt.NOTIFICATIONS
            return
        }
        if (!isPairingAccessibilityEnabled()) {
            addLog("Pairing helper is not enabled")
            pairingPrompt = PairingPrompt.ACCESSIBILITY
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

    internal fun isPairingAccessibilityEnabled(): Boolean {
        val enabled = runCatching {
            Settings.Secure.getString(
                contentResolver,
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            )
        }.getOrNull() ?: return false
        val target = "$packageName/com.selach.kty.PairingAccessibilityService"
        return enabled.split(':').any { it.equals(target, ignoreCase = true) }
    }

    internal fun updateAutoRootOnBoot(value: Boolean) {
        autoRootOnBoot = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit()
            .putBoolean(AutoRootBootReceiver.KEY_ENABLED, value).apply()
        if (!value) {
            getSharedPreferences("pyb110", MODE_PRIVATE).edit()
                .putBoolean(AutoRootBootReceiver.KEY_RUNNING, false).apply()
        }
        addLog("Auto root on boot: ${if (value) "on" else "off"}")
        if (value && !Settings.canDrawOverlays(this)) {
            addLog("Allow \"Display over other apps\" so the root flow can start after boot")
            runCatching {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            }
        }
    }

    internal fun updateSoftRebootAfter(value: Boolean) {
        softRebootAfter = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("soft_reboot_after", value).apply()
        if (!value) {
            softRebootJob?.cancel()
            softRebootJob = null
        }
        addLog("Soft reboot after jailbreak: ${if (value) "on" else "off"}")
    }

    internal fun updateSoftRebootDelay(minutes: Int) {
        softRebootDelayMin = minutes
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putInt("soft_reboot_delay_min", minutes).apply()
        addLog("Soft reboot time: ${softRebootDelayLabel(this, minutes)}")
    }

    internal fun softRebootDelayLabel(ctx: Context, minutes: Int): String = when (minutes) {
        0 -> ctx.getString(R.string.soft_reboot_now)
        else -> ctx.getString(R.string.soft_reboot_in_min, minutes)
    }

    internal fun updateUnloadGuard(value: Boolean) {
        unloadGuard = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("unload_guard", value).apply()
        addLog("Unload kernel security guard after jailbreak: ${if (value) "on" else "off"}")
    }

    internal fun updateSusfsSupport(value: Boolean) {
        susfsSupport = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("susfs_support", value).apply()
        addLog("SUSFS support: ${if (value) "on (load ko after jailbreak)" else "off"}")
    }

    internal fun updateVfsSupport(value: Boolean) {
        vfsSupport = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("vfs_support", value).apply()
        addLog("VFS support: ${if (value) "on (load hybridmount ko after jailbreak)" else "off"}")
    }

    internal fun selectManager(kind: ManagerKind, showToast: Boolean = true) {
        if (kind != manager) {
            previousManager = if (showToast) manager else null
            if (showToast) managerToastEventId++
        }
        manager = kind
        dynamicSwitching = kind == ManagerKind.DYNAMIC
        if (dynamicSwitching) {
            hotManager = ManagerKind.KERNELSU
        }
        getSharedPreferences("pyb110", MODE_PRIVATE).edit()
            .putString("manager", kind.name)
            .putBoolean("dynamic_switching", dynamicSwitching)
            .apply()
        SelachWidgetState.update(
            this,
            if (binderReady && authorized) "Stellar terhubung" else "Belum terhubung",
            kind.fullLabel
        )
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
    internal fun runRootCommand(script: String, timeoutSeconds: Long = 8): Pair<Int, String> {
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

    internal fun switchHotManager(kind: ManagerKind) {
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

    internal fun resolveDeviceName(): String {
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

    internal fun getSystemProperty(key: String): String = try {
        val props = Class.forName("android.os.SystemProperties")
        props.getMethod("get", String::class.java).invoke(null, key) as? String ?: ""
    } catch (t: Throwable) {
        ""
    }

    internal fun refreshStaticStateAsync() {
        lifecycleScope.launch(Dispatchers.IO) {
            val raw = getSELinuxStatusRaw()
            withContext(Dispatchers.Main) { selinuxText = mapSelinux(this@MainActivity, raw) }
        }
    }

    internal fun getSELinuxStatusRaw(): String = try {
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

    internal fun mapSelinux(ctx: Context, raw: String): String = when (raw) {
        "Enforcing" -> ctx.getString(R.string.selinux_enforcing)
        "Permissive" -> ctx.getString(R.string.selinux_permissive)
        "Disabled" -> ctx.getString(R.string.selinux_disabled)
        else -> ctx.getString(R.string.unknown)
    }

    internal fun shizukuEnv(): Array<String> = arrayOf(
        "PATH=/system/bin:/system/xbin:/data/adb/ksu/bin",
        "HOME=/"
    )

    internal fun launchManager() {
        val intent = packageManager.getLaunchIntentForPackage(manager.pkg)
        if (intent == null) {
            addLog("Manager launch entry not found: ${manager.pkg}")
            return
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED)
        runCatching { startActivity(intent) }
            .onFailure { addLog("Failed to open manager: $it") }
    }

    internal fun runFlow(showResultSheet: Boolean = true) {
        busy = true
        rootResult = null
        islandResult = null
        rootStartedAtMs = System.currentTimeMillis()
        RootActivityNotifier.start(this, rootStartedAtMs)
        val softReboot = softRebootAfter
        val startedAt = System.currentTimeMillis()
        HistoryStore.start(applicationContext, manager.fullLabel, exploit.fullLabel, kernelVersion, deviceModel)
        lifecycleScope.launch(Dispatchers.IO) {
            var success = false
            var exit = -1
            try {
                if (exploit == ExploitKind.UNSUPPORTED) {
                    withContext(Dispatchers.Main) {
                        android.widget.Toast.makeText(
                            applicationContext,
                            applicationContext.getString(R.string.unsupported_kernel, kernelVersion),
                            android.widget.Toast.LENGTH_LONG
                        ).show()
                    }
                    return@launch
                }
                if (PrivService.pick() == null) {
                    addLog("No privileged backend (Stellar/Shizuku) running")
                    return@launch
                }
                val (alreadyActive, _) = readDeviceState()
                val ksudPreflight = PrivService.newProcess(
                    arrayOf("sh", "-c",
                        "[ -n \"$(pm path '${manager.pkg}' 2>/dev/null)\" ] || [ -x /data/adb/ksu/bin/ksud ] || [ -x /data/adb/ksud ]"),
                    shizukuEnv(), "/"
                ).waitFor()
                if (ksudPreflight != 0) {
                    addLog("Manager not installed: ${manager.pkg}. Install the manager APK first; ksud is executed from its APK, no bundled copy.")
                    return@launch
                }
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
                    ExploitKind.CPH2841 -> arrayOf("$nativeDir/libcph2841.so", "run")
                    ExploitKind.CVE99491_X300PRO -> arrayOf("$nativeDir/libv2502w.so", "run")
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
                withContext(Dispatchers.Main) {
                    ksuActive = active
                    selinuxText = se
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
                if (rc == 0 && active && !softReboot) {
                    withContext(Dispatchers.Main) { launchManager() }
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
                withContext(Dispatchers.Main) {
                    busy = false
                    islandResult = success
                    RootActivityNotifier.finish(this@MainActivity, success)
                    if (success) successHapticTick++ else failureHapticTick++
                    if (showResultSheet) {
                        rootResultSeconds =
                            ((System.currentTimeMillis() - startedAt) / 1000L).coerceAtLeast(0L)
                        rootResult = success
                    }
                }
            }
        }
    }

    internal fun runStreaming(cmd: Array<String>, dir: String): Int {
        val susfsKo = if (exploit == ExploitKind.CVE61821) {
            "${applicationInfo.nativeLibraryDir}/libsusfs_guard_lkm.so"
        } else {
            "${applicationInfo.nativeLibraryDir}/libsusfs_guard_lkm_612.so"
        }
        val susfsActive = susfsSupport && supportsSusfs()
        val universal = dynamicSwitching && supportsUniversal()
        val initialManager = if (manager == ManagerKind.DYNAMIC) ManagerKind.KERNELSU else manager
        val env = shizukuEnv() + arrayOf(
            "PYB110_DIR=$dir",
            "PYB110_MANAGER=${initialManager.manager}",
            "PYB110_MANAGER_PKG=${initialManager.pkg}",
            "PYB110_LATE_LOAD=1",
            "PYB110_UNLOAD_GUARD=${if (unloadGuard) "1" else "0"}",
            "PYB110_GATE=${if (isGateKernel()) "1" else "0"}",
            "PYB110_SOFT_REBOOT=${if (softRebootAfter) "1" else "0"}",
            "PYB110_DISABLE_ANTIROOT=${if (antiRootGuard) "1" else "0"}",
            "PYB110_SUSFS=${if (susfsActive) "1" else "0"}",
            "PYB110_VFS=${if (vfsSupport) "1" else "0"}",
            "PYB110_UNIVERSAL=${if (universal) "1" else "0"}",
            "PYB110_UNIVERSAL_KSUD=${applicationInfo.nativeLibraryDir}/libksud_universal.so",
            "PYB110_FILES_DIR=${filesDir.absolutePath}",
            "PYB110_SUSFS_KO=$susfsKo",
            "PYB110_VFS_KO=${applicationInfo.nativeLibraryDir}/libhybridmount.so",
        ) + if (exploit == ExploitKind.CVE61157 || exploit == ExploitKind.CVE61157_K80 || exploit == ExploitKind.CVE61157_ACE5 || exploit == ExploitKind.CVE61157_FLOURITE || exploit == ExploitKind.CVE61157_FLOURITE_308 || exploit == ExploitKind.CVE61157_NOTE14PRO || exploit == ExploitKind.CVE61157_LAPIS || exploit == ExploitKind.CVE61157_PADGO2 || exploit == ExploitKind.CVE61157_XIAOMI14TPRO || exploit == ExploitKind.CVE61157_OP12G00D) arrayOf("PAYLOAD_CMD=sh /data/local/tmp/ksu_stage.sh ${initialManager.pkg}") else emptyArray()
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

    internal fun resolveOnePlus13Variant(): ExploitKind {
        val identity = "${Build.MODEL} ${Build.DEVICE} ${Build.PRODUCT}".uppercase()
        return if (identity.contains("X8") || identity.contains("X8PRO")) {
            ExploitKind.CVE66118_X8PROMAX
        } else {
            ExploitKind.CVE66118
        }
    }

    internal fun resolveHyperOs4Variant(): ExploitKind {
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
    internal fun isV2562Device(): Boolean =
        "${Build.MODEL} ${Build.DEVICE} ${Build.PRODUCT}".uppercase().contains("V2562")

    /**
     * Devices explicitly known to be unsafe with every mapped profile.
     * `kunzite` (Redmi Note 15 5G) shares a 6.6.118 release string with the
     * CVE66118 family but is not a supported target; selecting that engine
     * caused lag/reboots in #123.
     */
    internal fun isBlockedDevice(): Boolean =
        "${Build.MODEL} ${Build.DEVICE} ${Build.PRODUCT}".uppercase().contains("KUNZITE")

    /** The CVE61157 native runners currently take a fixed "ksu" argument. */
    internal fun isCve61157Family(): Boolean = exploit.name.startsWith("CVE61157")

    /** The OPPO anti-root actions are meaningless on the Xiaomi-port kernels. */
    internal fun isXiaomiPortKernel(): Boolean =
        kernelVersion == "6.12.69-android16-6-g586bfab1b9c5-abogki536749445-4k" ||
            kernelVersion == "6.18.21-android17-5-g284297031c53-abogki555938958-4k"

    internal fun hidesOplusOnlyOptions(): Boolean =
        isXiaomiPortKernel() || exploit == ExploitKind.V2562 ||
            exploit == ExploitKind.CVE99491_X300PRO ||
            exploit == ExploitKind.CVE61258_X300PRO

    /** No gate kernels remain. */
    internal fun isGateKernel(): Boolean = false

    internal fun supportsUniversal(): Boolean =
        exploit == ExploitKind.CVE61821 ||
            exploit == ExploitKind.CVE61269 ||
            exploit == ExploitKind.CVE61238 ||
            exploit == ExploitKind.CVE61258

    internal fun supportsSusfs(): Boolean =
        !isGateKernel() && exploit != ExploitKind.CVE66118 &&
            exploit != ExploitKind.V2562 &&
            exploit != ExploitKind.CPH2841 &&
            exploit != ExploitKind.CVE99491_X300PRO &&
            exploit != ExploitKind.CVE61258_X300PRO &&
            exploit != ExploitKind.UNSUPPORTED

    internal fun managerChoices(): List<ManagerKind> =
        when {
            // CPH2841 uses the selected manager's own late-load with
            // allow_shell. KernelSU is the default; Next is offered for
            // testing through the same stock late-load path.
            exploit == ExploitKind.CPH2841 ->
                listOf(ManagerKind.KERNELSU, ManagerKind.NEXT)
            // The X300 Ultra chain loads each manager's own LKM, so all of
            // them are offered.  Dynamic switching is the universal-LKM
            // feature and does not apply here.
            exploit == ExploitKind.V2562 || exploit == ExploitKind.CVE99491_X300PRO ->
                ManagerKind.entries.filter { it != ManagerKind.DYNAMIC }
            // The X300 Pro chain still pairs its bundled Next image only.
            exploit == ExploitKind.CVE61258_X300PRO -> listOf(ManagerKind.NEXT)
            // The 6.1.157 runner can stage KernelSU, and the base OP12
            // variant can also stage FinaSU. Other 6.1.157 variants use
            // their own native libraries, which still hardcode KernelSU.
            // BakaSU is exposed on the base OP12 variant to validate the
            // generic ksu_stage.sh package handoff.
            isCve61157Family() ->
                if (exploit == ExploitKind.CVE61157)
                    listOf(ManagerKind.KERNELSU, ManagerKind.FINASU,
                           ManagerKind.BAKASU)
                else listOf(ManagerKind.KERNELSU)
            supportsUniversal() -> ManagerKind.entries
            else -> ManagerKind.entries.filter { it != ManagerKind.DYNAMIC }
        }

    internal fun hotManagerChoices(): List<ManagerKind> =
        if (isCve61157Family())
            if (exploit == ExploitKind.CVE61157)
                listOf(ManagerKind.KERNELSU, ManagerKind.FINASU,
                       ManagerKind.BAKASU)
            else listOf(ManagerKind.KERNELSU)
        else ManagerKind.entries.filter { it != ManagerKind.DYNAMIC }

    companion object {
        internal const val REQ_SHIZUKU = 1001
        internal val PROFILE_BY_RELEASE: Map<String, ExploitKind> = mapOf(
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
            "6.12.69-android16-6-gb1d12d482d76-ab16966461-4k" to ExploitKind.CPH2841,
            "6.12.69-android16-6-g586bfab1b9c5-abogki536749445-4k" to ExploitKind.CVE61269,
            "6.12.69-android16-6-g014ca48a80ee-ab15889839-4k" to ExploitKind.CVE61269_NOTE15,
            "6.12.69-android16-6-g0a1dc0413ec7-ab16271006-4k" to ExploitKind.CVE61269_NOTE15,
            "6.12.30-android16-5-g6e872b4863d6-ab13847919-4k" to ExploitKind.CVE61269,
            "6.12.38-android16-5-g844001fb8721-ab14552068-4k" to ExploitKind.CVE61238,
            "6.12.58-android16-6-g7704a1ae279b-ab15213644-4k" to ExploitKind.CVE61258,
            "6.12.58-android16-6-g09eda8c8505a-ab15950084-4k" to ExploitKind.V2562,
            "6.12.58-android16-6-ga0924fec0959-ab16880834-4k" to ExploitKind.V2562,
            "6.12.58-android16-6-g7dd0640b94c9-abogki583693127-4k" to ExploitKind.CVE61258_X300PRO,
            "6.12.81-android16-6-g653286294e02-abogki584972954-4k" to ExploitKind.CVE99491_X300PRO,
            "6.12.58-android16-6-g925a103d123c-ab15898589-4k" to ExploitKind.CVE61258,
            "6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-gf72a02f47f4b-abogki551678766-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-ge56cf6b09cca-ab15511674-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-g0908354dac1b-ab16143355-4k" to ExploitKind.CVE66118_HYPEROS4,
            "6.6.118-android15-8-gb1422e39c313-abogki552867473-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-ge10635625ae9-abogki577807702-4k" to ExploitKind.CVE66118,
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



