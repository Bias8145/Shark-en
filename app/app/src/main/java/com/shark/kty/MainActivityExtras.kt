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
import androidx.compose.material.icons.filled.VpnKey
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
import androidx.compose.ui.graphics.Brush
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
import com.shark.kty.ui.FalcateAnim
import com.shark.kty.ui.FalcateLogo
import com.shark.kty.ui.FalcateSpacing
import com.shark.kty.ui.FalcateLottie
import com.shark.kty.ui.theme.FalcateTheme
import com.shark.kty.ui.theme.falcateHeroColors
import com.shark.kty.ui.FalcateBlurStyle
import com.shark.kty.ui.FalcateDensity
import com.shark.kty.ui.FalcateLanguage
import com.shark.kty.ui.FalcateNavStyle
import com.shark.kty.ui.FalcateThemeMode
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.FilterChip

/** Label + wrapping choice chips; text shrinks, chips never overlap. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun <T> SettingsChoiceRow(
    label: String,
    options: List<Pair<T, String>>,
    selected: T,
    onSelect: (T) -> Unit,
) {
    Column(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        M3Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            options.forEach { (value, text) ->
                FilterChip(
                    selected = value == selected,
                    onClick = { onSelect(value) },
                    label = { M3Text(text, maxLines = 1) },
                    shape = RoundedCornerShape(999.dp)
                )
            }
        }
    }
}

@Composable
internal fun SettingsSwitchRow(
    label: String,
    summary: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    ListItem(
        headlineContent = {
            M3Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis)
        },
        supportingContent = {
            M3Text(summary, maxLines = 2, overflow = TextOverflow.Ellipsis)
        },
        trailingContent = { M3Switch(checked = checked, onCheckedChange = onCheckedChange) },
        colors = ListItemDefaults.colors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    )
}

// Split from MainActivity.kt for maintainability; UI only, same behavior.

    @Composable
    internal fun MainActivity.ExtrasScreen(inner: PaddingValues) {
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + FalcateSpacing.screenTop,
                start = FalcateSpacing.screenInset,
                end = FalcateSpacing.screenInset,
                bottom = inner.calculateBottomPadding() + FalcateSpacing.screenBottomExtra
            )
        ) {
            item {
                Group(
                    colors = colors.copy(
                        card = MaterialTheme.colorScheme.surfaceContainer
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = FalcateSpacing.cardPaddingHorizontal, vertical = FalcateSpacing.cardPaddingVertical),
                        verticalArrangement = Arrangement.spacedBy(FalcateSpacing.chipGap)
                    ) {
                        Text(
                            text = stringResource(R.string.extras),
                            kind = CouiTextKind.PageTitle,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Start
                        )
                        Text(
                            text = stringResource(R.string.extras_summary),
                            kind = CouiTextKind.Description,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Start
                        )
                    }
                }
            }
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(32.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ) {
                    Column(modifier = Modifier.padding(vertical = 8.dp)) {
                        M3Text(
                            text = stringResource(R.string.appearance),
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                        )
                        ListItem(
                            headlineContent = { M3Text(stringResource(R.string.monet_theme)) },
                            supportingContent = {
                                M3Text(stringResource(R.string.monet_theme_summary))
                            },
                            leadingContent = {
                                AppIcon(Icons.Filled.Palette, null, Modifier.size(24.dp),
                                    tint = MaterialTheme.colorScheme.primary)
                            },
                            trailingContent = {
                                M3Switch(
                                    checked = monetEnabled,
                                    onCheckedChange = { updateMonetEnabled(it) }
                                )
                            },
                            colors = ListItemDefaults.colors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainer
                            )
                        )
                        Row(
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.spacedBy(FalcateSpacing.rowGap),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            listOf(
                                MaterialTheme.colorScheme.primaryContainer,
                                MaterialTheme.colorScheme.secondaryContainer,
                                MaterialTheme.colorScheme.tertiaryContainer,
                                MaterialTheme.colorScheme.surfaceContainerHigh
                            ).forEach { color ->
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = color,
                                    modifier = Modifier.size(36.dp)
                                ) {}
                            }
                            FalcateLottie(
                                anim = FalcateAnim.PALETTE,
                                modifier = Modifier.size(64.dp),
                                contentDescription = null,
                                reduceMotion = uiSettings.reduceAnimation
                            )
                        }
                        // Live ready-panel preview in the selected theme:
                        // same role colors as Home, updates with Monet and
                        // dark/light/system immediately.
                        run {
                            val hero = falcateHeroColors(MaterialTheme.colorScheme)
                            Surface(
                                shape = RoundedCornerShape(24.dp),
                                color = hero.container,
                                contentColor = hero.content,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(
                                        horizontal = 16.dp, vertical = 14.dp
                                    ),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(999.dp),
                                            color = hero.statusContainer,
                                            contentColor = hero.onStatusContainer
                                        ) {
                                            M3Text(
                                                text = stringResource(R.string.home_ready),
                                                style = MaterialTheme.typography.labelMedium,
                                                modifier = Modifier.padding(
                                                    horizontal = 10.dp, vertical = 4.dp
                                                )
                                            )
                                        }
                                        M3Text(
                                            text = stringResource(R.string.monet_preview),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = hero.content.copy(alpha = 0.85f)
                                        )
                                    }
                                    AppIcon(
                                        Icons.Filled.VpnKey, null,
                                        Modifier.size(34.dp), tint = hero.key
                                    )
                                }
                            }
                        }
                        ListItem(
                            headlineContent = { M3Text(stringResource(R.string.monet_logo)) },
                            supportingContent = {
                                M3Text(stringResource(R.string.monet_logo_summary))
                            },
                            leadingContent = {
                                FalcateLogo(
                                    modifier = Modifier.size(28.dp),
                                    followMonet = logoFollowsMonet,
                                    contentDescription = null
                                )
                            },
                            trailingContent = {
                                M3Switch(
                                    checked = logoFollowsMonet,
                                    onCheckedChange = { updateLogoFollowsMonet(it) }
                                )
                            },
                            colors = ListItemDefaults.colors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainer
                            )
                        )
                        // App icon + Monet: the colored launcher icon is static by
                        // Android design; the themed (monochrome) icon is tinted by
                        // the system from the wallpaper on Android 13+.
                        Column(
                            modifier = Modifier.padding(
                                horizontal = FalcateSpacing.cardPaddingHorizontal,
                                vertical = FalcateSpacing.cellPaddingVertical
                            ),
                            verticalArrangement = Arrangement.spacedBy(FalcateSpacing.chipGap)
                        ) {
                            M3Text(
                                text = stringResource(R.string.app_icon_monet),
                                style = MaterialTheme.typography.titleSmall
                            )
                            M3Text(
                                text = stringResource(R.string.app_icon_monet_summary),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            M3Text(
                                text = stringResource(R.string.app_icon_themed_steps),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(FalcateSpacing.rowGap),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(FalcateSpacing.labelGap)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                        modifier = Modifier.size(56.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            FalcateLogo(
                                                modifier = Modifier.size(36.dp),
                                                followMonet = false,
                                                contentDescription = null
                                            )
                                        }
                                    }
                                    M3Text(
                                        text = stringResource(R.string.app_icon_normal),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(FalcateSpacing.labelGap)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        modifier = Modifier.size(56.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            FalcateLogo(
                                                modifier = Modifier.size(36.dp),
                                                followMonet = true,
                                                contentDescription = null
                                            )
                                        }
                                    }
                                    M3Text(
                                        text = stringResource(R.string.app_icon_themed),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            }
                        }
                    }
                }
            }
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(32.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ) {
                    Column(modifier = Modifier.padding(vertical = 8.dp)) {
                        M3Text(
                            text = stringResource(R.string.nav_blur_settings),
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                        )
                        SettingsChoiceRow(
                            label = stringResource(R.string.theme_mode),
                            options = listOf(
                                FalcateThemeMode.SYSTEM to stringResource(R.string.theme_system),
                                FalcateThemeMode.LIGHT to stringResource(R.string.theme_light),
                                FalcateThemeMode.DARK to stringResource(R.string.theme_dark),
                            ),
                            selected = uiSettings.themeMode,
                            onSelect = { updateUiSettings(uiSettings.copy(themeMode = it)) }
                        )
                        SettingsChoiceRow(
                            label = stringResource(R.string.nav_style),
                            options = listOf(
                                FalcateNavStyle.FLOATING to stringResource(R.string.nav_floating),
                                FalcateNavStyle.FIXED to stringResource(R.string.nav_fixed),
                            ),
                            selected = uiSettings.navStyle,
                            onSelect = { updateUiSettings(uiSettings.copy(navStyle = it)) }
                        )
                        SettingsSwitchRow(
                            label = stringResource(R.string.blur_toggle),
                            summary = stringResource(R.string.blur_toggle_summary),
                            checked = uiSettings.blurEnabled,
                            onCheckedChange = {
                                updateUiSettings(uiSettings.copy(blurEnabled = it))
                            }
                        )
                        if (uiSettings.blurEnabled) {
                            SettingsChoiceRow(
                                label = stringResource(R.string.blur_style),
                                options = listOf(
                                    FalcateBlurStyle.FROST to "Frost",
                                    FalcateBlurStyle.GLASS to "Glass",
                                    FalcateBlurStyle.IPHONE to "iPhone",
                                    FalcateBlurStyle.MORPH to "Morph",
                                ),
                                selected = uiSettings.blurStyle,
                                onSelect = {
                                    updateUiSettings(uiSettings.copy(blurStyle = it))
                                }
                            )
                            // Live preview: mini floating bar over tonal cells.
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 20.dp, vertical = 8.dp)
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(24.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer)
                                    .padding(12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainer.copy(
                                        alpha = if (uiSettings.effectiveBlur()) {
                                            uiSettings.blurTintAlpha()
                                        } else {
                                            1f
                                        }
                                    ),
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                ) {
                                    M3Text(
                                        text = stringResource(R.string.blur_preview),
                                        style = MaterialTheme.typography.labelLarge,
                                        modifier = Modifier.padding(
                                            horizontal = 20.dp, vertical = 10.dp
                                        ),
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                        SettingsSwitchRow(
                            label = stringResource(R.string.high_contrast),
                            summary = stringResource(R.string.high_contrast_summary),
                            checked = uiSettings.highContrast,
                            onCheckedChange = {
                                updateUiSettings(uiSettings.copy(highContrast = it))
                            }
                        )
                        SettingsSwitchRow(
                            label = stringResource(R.string.reduce_animation),
                            summary = stringResource(R.string.reduce_animation_summary),
                            checked = uiSettings.reduceAnimation,
                            onCheckedChange = {
                                updateUiSettings(uiSettings.copy(reduceAnimation = it))
                            }
                        )
                        SettingsSwitchRow(
                            label = stringResource(R.string.haptics),
                            summary = stringResource(R.string.haptics_summary),
                            checked = uiSettings.haptics,
                            onCheckedChange = {
                                updateUiSettings(uiSettings.copy(haptics = it))
                            }
                        )
                        SettingsChoiceRow(
                            label = stringResource(R.string.text_size),
                            options = listOf(
                                0.9f to "90%",
                                1f to "100%",
                                1.15f to "115%",
                                1.3f to "130%",
                            ),
                            selected = uiSettings.textScale,
                            onSelect = { updateUiSettings(uiSettings.copy(textScale = it)) }
                        )
                        SettingsChoiceRow(
                            label = stringResource(R.string.language),
                            options = listOf(
                                FalcateLanguage.SYSTEM to stringResource(R.string.theme_system),
                                FalcateLanguage.INDONESIAN to "Indonesia",
                                FalcateLanguage.ENGLISH to "English",
                            ),
                            selected = uiSettings.language,
                            onSelect = { updateUiSettings(uiSettings.copy(language = it)) }
                        )
                        SettingsChoiceRow(
                            label = stringResource(R.string.density),
                            options = listOf(
                                FalcateDensity.COMFORTABLE to
                                    stringResource(R.string.density_comfortable),
                                FalcateDensity.COMPACT to
                                    stringResource(R.string.density_compact),
                            ),
                            selected = uiSettings.density,
                            onSelect = { updateUiSettings(uiSettings.copy(density = it)) }
                        )
                    }
                }
            }
            item {
                Group(colors = colors.copy(card = MaterialTheme.colorScheme.surfaceContainer)) {
                    if (exploit != ExploitKind.UNSUPPORTED) {
                        if (!hidesOplusOnlyOptions()) {
                            SettingSwitchItem(
                                icon = Icons.Filled.NotificationsOff,
                                title = stringResource(R.string.after_root_disable_popup),
                                summary = stringResource(R.string.extras_risk_antiroot),
                                checked = antiRootGuard,
                                onCheckedChange = { updateAntiRootGuard(it) }
                            )
                        }
                        SettingSwitchItem(
                            icon = Icons.Filled.RestartAlt,
                            title = stringResource(R.string.after_root_soft_reboot),
                            summary = stringResource(R.string.extras_risk_soft_reboot),
                            checked = softRebootAfter,
                            onCheckedChange = { updateSoftRebootAfter(it) }
                        )
                        if (softRebootAfter) {
                            val softRebootCtx = LocalContext.current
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
                            summary = stringResource(R.string.extras_risk_auto_root),
                            checked = autoRootOnBoot,
                            onCheckedChange = { updateAutoRootOnBoot(it) }
                        )
                        SettingItem(
                            icon = Icons.Filled.Wifi,
                            title = stringResource(R.string.wireless_adb_pairing),
                            summary = stringResource(R.string.wireless_adb_pairing_summary),
                            onClick = { startWirelessAdbPairing() }
                        )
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
                        if (!hidesOplusOnlyOptions()) {
                            SettingSwitchItem(
                                icon = Icons.Filled.RemoveModerator,
                                title = stringResource(R.string.after_root_unload_guard),
                                summary = stringResource(R.string.extras_risk_unload_guard),
                                checked = unloadGuard,
                                onCheckedChange = { updateUnloadGuard(it) }
                            )
                        }
                    }
                    if (supportsSusfs()) {
                        SettingSwitchItem(
                            icon = Icons.Filled.Extension,
                            title = stringResource(R.string.susfs_support),
                            summary = stringResource(R.string.extras_risk_susfs),
                            checked = susfsSupport,
                            onCheckedChange = { updateSusfsSupport(it) }
                        )
                    }
                    if (exploit == ExploitKind.CVE61821) {
                        SettingSwitchItem(
                            icon = Icons.Filled.AccountTree,
                            title = stringResource(R.string.vfs_support),
                            summary = stringResource(R.string.extras_risk_vfs),
                            checked = vfsSupport,
                            onCheckedChange = { updateVfsSupport(it) }
                        )
                    }
                    if (supportsUniversal() && universalLoaded) {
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
                        color = MaterialTheme.colorScheme.error,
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

    /* ===== Manual ===== */
