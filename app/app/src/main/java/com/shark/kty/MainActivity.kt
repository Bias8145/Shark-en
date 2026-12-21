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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.defaultMinSize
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
import androidx.compose.material.icons.filled.CheckBox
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
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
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
import androidx.compose.material3.AlertDialog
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
import androidx.compose.material3.Switch as M3Switch
import androidx.compose.material3.Text as M3Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar as M3TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import com.shark.kty.ui.FalcateSpacing
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Help
import androidx.compose.material3.RadioButton
import android.content.ClipData
import android.content.ClipboardManager
import com.shark.kty.ui.theme.falcateHeroColors
import com.shark.kty.ui.theme.falcateVivid
import com.shark.kty.ui.theme.FalcateTheme
import com.shark.kty.ui.theme.PixelSteppedShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.LayoutDirection
import com.shark.kty.ui.FALCATE_PREFS
import com.shark.kty.ui.FalcateBlurStyle
import com.shark.kty.ui.FalcateDensity
import com.shark.kty.ui.FalcateLanguage
import com.shark.kty.ui.FalcateNavStyle
import com.shark.kty.ui.FalcateUiSettings
import com.shark.kty.ui.loadFalcateUiSettings
import com.shark.kty.ui.morphBlurRadiusDp
import com.shark.kty.ui.saveFalcateUiSettings
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.Density
import androidx.compose.foundation.layout.navigationBarsPadding
import android.content.res.Configuration
import java.util.Locale

internal const val PROJECT_URL = "https://github.com/kpgc10kai/Shark-en"

/**
 * Pixel frame tokens (Codédex 2-bit): rectangular small radius, hard
 * 2-3dp borders, hard offset bottom-edge shadow. No pills except the
 * Codédex-style filter chips, which keep a pill outline.
 */
/** Discrete 4-step easing: motion jumps like a 2-bit sprite, never glides. */
internal val PixelSteps = androidx.compose.animation.core.Easing { fraction -> (fraction * 4f).toInt() / 4f }

internal val FalcatePillShape = PixelSteppedShape(6.dp)
internal val FalcateChipShape = PixelSteppedShape(5.dp)
internal val FalcatePillShadow = 0.dp
internal val FalcatePillTonalElevation = 0.dp

/**
 * Codédex card frame: thin grey-blue border on a stepped-corner card,
 * with a second offset edge below it (the double bottom border of the
 * signup card / Google-GitHub buttons), not a soft shadow.
 */
internal fun Modifier.pixelFrame(border: Color, shadow: Color, shape: Shape = FalcatePillShape): Modifier =
    this
        .drawBehind {
            // 3D card, 2-bit pixel: every card/panel on every screen gets
            // the same extruded depth — hard sprite shadow furthest out,
            // solid side + bottom faces offset from the face, all joined
            // by solid connectors so border, steps and depth form one
            // continuous connected outline with no gap at any corner.
            // Small elements (chips, cells, switch) get shallower depth.
            val outline = shape.createOutline(size, LayoutDirection.Ltr, this)
            val small = minOf(size.width, size.height) < 56.dp.toPx()
            val drop = (if (small) 4.dp else 7.dp).toPx()
            val side = (if (small) 3.dp else 5.dp).toPx()
            val sprite = (if (small) 3.dp else 5.dp).toPx()
            if (outline is androidx.compose.ui.graphics.Outline.Generic) {
                // Hard sprite shadow: stepped silhouette, no blur.
                translate(left = side + sprite, top = drop + sprite) {
                    drawPath(path = outline.path, color = Color.Black.copy(alpha = 0.35f))
                }
                // Extruded side + bottom faces with solid connectors.
                val cut = minOf(size.width, size.height) * 0.18f
                drawRect(
                    color = shadow,
                    topLeft = Offset(0f, cut),
                    size = androidx.compose.ui.geometry.Size(size.width + side, size.height - cut + drop)
                )
                translate(left = side, top = drop) {
                    drawPath(path = outline.path, color = shadow)
                }
                // Darker bottom face line: the underside of the card.
                drawRect(
                    color = Color.Black.copy(alpha = 0.22f),
                    topLeft = Offset(side, size.height + drop - 2.dp.toPx()),
                    size = androidx.compose.ui.geometry.Size(size.width - side, 2.dp.toPx())
                )
            } else {
                drawRect(color = Color.Black.copy(alpha = 0.35f), topLeft = Offset(side + sprite, drop + sprite), size = size)
                drawRect(color = shadow, topLeft = Offset(side, drop), size = size)
            }
        }
        .drawWithContent {
            drawContent()
            val outline = shape.createOutline(size, LayoutDirection.Ltr, this)
            if (outline is androidx.compose.ui.graphics.Outline.Generic) {
                // Top + left highlight and bottom + right inner shade,
                // clipped to the stepped face: light from upper-left,
                // the classic 2-bit sprite bevel. Hard bands, no gradient.
                clipPath(outline.path) {
                    drawRect(color = Color.White.copy(alpha = 0.55f), size = androidx.compose.ui.geometry.Size(size.width, 3.dp.toPx()))
                    drawRect(color = Color.White.copy(alpha = 0.28f), size = androidx.compose.ui.geometry.Size(3.dp.toPx(), size.height))
                    drawRect(
                        color = Color.Black.copy(alpha = 0.16f),
                        topLeft = Offset(0f, size.height - 4.dp.toPx()),
                        size = androidx.compose.ui.geometry.Size(size.width, 4.dp.toPx())
                    )
                    drawRect(
                        color = Color.Black.copy(alpha = 0.10f),
                        topLeft = Offset(size.width - 4.dp.toPx(), 0f),
                        size = androidx.compose.ui.geometry.Size(4.dp.toPx(), size.height)
                    )
                }
                // Continuous stepped border stroke over the whole outline,
                // joining face, highlight and extruded depth in one line.
                drawPath(
                    path = outline.path,
                    color = border,
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx())
                )
                // Fantasy-HUD double frame: a fine inset line inside the
                // border plus square corner rivets, on panels only —
                // small chips/cells keep a single clean frame.
                if (size.width > 96.dp.toPx() && size.height > 56.dp.toPx()) {
                    val inset = 5.dp.toPx()
                    drawRect(
                        color = border.copy(alpha = 0.30f),
                        topLeft = Offset(inset, inset),
                        size = androidx.compose.ui.geometry.Size(
                            size.width - inset * 2, size.height - inset * 2
                        ),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5.dp.toPx())
                    )
                    val rivet = 4.dp.toPx()
                    val ro = 8.dp.toPx()
                    listOf(
                        Offset(ro, ro),
                        Offset(size.width - ro - rivet, ro),
                        Offset(ro, size.height - ro - rivet),
                        Offset(size.width - ro - rivet, size.height - ro - rivet),
                    ).forEach { pos ->
                        drawRect(color = border.copy(alpha = 0.55f), topLeft = pos,
                            size = androidx.compose.ui.geometry.Size(rivet, rivet))
                    }
                }
            }
        }
        .border(2.dp, border, shape)

@Composable
internal fun Modifier.pixelFrame(): Modifier {
    val scheme = MaterialTheme.colorScheme
    return pixelFrame(scheme.outlineVariant, scheme.surfaceContainerLowest)
}

/**
 * Outer pixel panel replacing COUI Group: same blunt stepped corners as
 * the base panel, proportional extraLarge radius, hard offset edge.
 * Inner rows carry their own stepped inner panel (see SettingItem).
 */
@Composable
internal fun PixelGroup(content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().pixelFrame(),
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.surfaceContainer,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Column(modifier = Modifier.padding(vertical = 8.dp)) { content() }
    }
}

internal data class PixelDialogAction(
    val text: String,
    val onClick: () -> Unit,
    val enabled: Boolean = true,
    val primary: Boolean = false,
)

/** Dialog panel with the same rounded blunt stepped corners as every panel. */
@Composable
internal fun PixelDialog(
    onDismissRequest: () -> Unit,
    title: String,
    confirmAction: PixelDialogAction,
    dismissAction: PixelDialogAction? = null,
    visible: Boolean = true,
    content: @Composable () -> Unit,
) {
    if (!visible) return
    val scheme = MaterialTheme.colorScheme
    AlertDialog(
        onDismissRequest = onDismissRequest,
        shape = MaterialTheme.shapes.extraLarge,
        containerColor = scheme.surfaceContainer,
        titleContentColor = scheme.onSurface,
        textContentColor = scheme.onSurface,
        title = { M3Text("■ " + title.uppercase(), style = MaterialTheme.typography.titleLarge, color = scheme.secondary) },
        text = { content() },
        confirmButton = {
            Button(
                onClick = confirmAction.onClick,
                enabled = confirmAction.enabled,
                shape = FalcateChipShape,
                border = BorderStroke(2.dp, scheme.outline),
                elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp, 0.dp, 0.dp, 0.dp)
            ) { M3Text(confirmAction.text) }
        },
        dismissButton = dismissAction?.let { action ->
            {
                TextButton(
                    onClick = action.onClick,
                    enabled = action.enabled,
                    shape = FalcateChipShape,
                    border = BorderStroke(2.dp, scheme.outlineVariant)
                ) { M3Text(action.text) }
            }
        }
    )
}

/** Navy backdrop: small pixel stars only. */
@Composable
internal fun PixelStarfield(reduceMotion: Boolean = false, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val transition = rememberInfiniteTransition(label = "pixelStars")
    val phase by transition.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = PixelSteps),
            repeatMode = RepeatMode.Reverse
        ), label = "pixelStarsPhase"
    )
    val step = if (reduceMotion) 2 else (phase * 4f).toInt().coerceIn(0, 3)
    Canvas(modifier = modifier.fillMaxSize()) {
        val stars = listOf(
            0.08f to 0.06f, 0.22f to 0.14f, 0.86f to 0.09f, 0.94f to 0.22f,
            0.14f to 0.34f, 0.90f to 0.42f, 0.06f to 0.58f, 0.96f to 0.66f,
            0.18f to 0.82f, 0.82f to 0.88f, 0.55f to 0.05f, 0.40f to 0.95f,
            0.34f to 0.24f, 0.68f to 0.30f, 0.28f to 0.52f, 0.74f to 0.58f,
            0.48f to 0.72f, 0.12f to 0.94f, 0.62f to 0.92f, 0.98f to 0.36f,
        )
        stars.forEachIndexed { i, (x, y) ->
            val px = if (i % 3 == 0) 5.dp.toPx() else 3.dp.toPx()
            val base = if (i % 3 == 0) scheme.secondary else scheme.tertiary
            // Discrete twinkle: alpha jumps in 4 hard steps, offset per star.
            val alpha = 0.35f + ((i + step) % 4) * 0.18f
            drawRect(
                color = base.copy(alpha = alpha),
                topLeft = Offset(size.width * x, size.height * y),
                size = androidx.compose.ui.geometry.Size(px, px),
            )
        }
    }
}

/** Small relevant pixel illustration (kernel chip / log / history), not a brand logo. */
internal enum class PixelArtKind { CHIP, LOG, HISTORY }

@Composable
internal fun PixelIllustration(kind: PixelArtKind, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val rows = when (kind) {
        PixelArtKind.CHIP -> listOf(
            "..a....a..",
            "..a....a..",
            ".bbbbbbbb.",
            "abccbbccba",
            "abccccccba",
            "abccddccba",
            "abccccccba",
            ".bbbbbbbb.",
            "..a....a..",
            "..a....a..",
        )
        PixelArtKind.LOG -> listOf(
            ".bbbbbb...",
            ".bcccccbb.",
            ".bcddcccb.",
            ".bcccccbc.",
            ".bcddcccb.",
            ".bcccccbc.",
            ".bbbbbbcc.",
            "......cccc",
            ".......cc.",
            "..........",
        )
        PixelArtKind.HISTORY -> listOf(
            "...bbbb...",
            ".bbccccbb.",
            ".bccddccb.",
            "bccdddcccb",
            "bccddccccb",
            "bccddccccb",
            "bccccccccc",
            ".bccddccb.",
            ".bbccccbb.",
            "...bbbb...",
        )
    }
    Canvas(modifier = modifier) {
        val cols = rows.maxOf { it.length }
        val cell = minOf(size.width / cols, size.height / rows.size)
        val ox = (size.width - cell * cols) / 2f
        val oy = (size.height - cell * rows.size) / 2f
        rows.forEachIndexed { r, row ->
            row.forEachIndexed { c, ch ->
                val color = when (ch) {
                    'a' -> scheme.secondary
                    'b' -> scheme.outline
                    'c' -> scheme.primary
                    'd' -> scheme.tertiary
                    else -> null
                }
                if (color != null) {
                    drawRect(
                        color = color,
                        topLeft = Offset(ox + c * cell, oy + r * cell),
                        size = androidx.compose.ui.geometry.Size(cell, cell),
                    )
                }
            }
        }
    }
}

/** True pixel glyphs for common icons, drawn on an 8x8 grid. */
internal fun pixelGlyphRows(name: String): List<String>? = when {
    name.contains("Home", true) -> listOf("...aa...","..aaaa..",".aaaaaa.","aaaaaaaa","aa.aa.aa","aa.aa.aa","aa....aa","aa....aa")
    name.contains("History", true) || name.contains("Schedule", true) -> listOf("..aaaa..",".aa..aa.","aa.a..aa","aa.aa.aa","aa..a.aa","aa....aa",".aa..aa.","..aaaa..")
    name.contains("Search", true) -> listOf(".aaaa...","aa..aa..","aa..aa..",".aaaa...","...aa...","....aa..",".....aa.","......aa")
    name.contains("Close", true) -> listOf("aa....aa",".aa..aa.","..aaaa..","...aa...","...aa...","..aaaa..",".aa..aa.","aa....aa")
    name.contains("Check", true) -> listOf(".......a","......aa",".....aa.","a...aa..","aa.aa...",".aaa....","..a.....","........")
    name.contains("Wifi", true) -> listOf(".aaaaaa.","aa....aa","..aaaa..",".aa..aa.","...aa...","...aa...","........","...aa...")
    name.contains("Tune", true) || name.contains("Extension", true) -> listOf("aa..aa..","aa..aa..","aaaaaaaa","aa..aa..","..aa..aa","..aa..aa","aaaaaaaa","..aa..aa")
    name.contains("MenuBook", true) || name.contains("Notes", true) -> listOf(".aaaaaa.","aa....aa","aa.aa.aa","aa....aa","aa.aa.aa","aa....aa","aa....aa",".aaaaaa.")
    name.contains("Smartphone", true) -> listOf("..aaaa..","..a..a..","..a..a..","..a..a..","..a..a..","..a..a..","..aaaa..","...aa...")
    name.contains("Security", true) || name.contains("Shield", true) -> listOf(".aaaaaa.","aa....aa","aa.aa.aa","aa.aa.aa",".aa..aa.",".aa..aa.","..aaaa..","...aa...")
    name.contains("Share", true) -> listOf(".....aa.","....aaaa","...aa...","aaaaaaaa","aaaaaaaa","...aa...","....aaaa",".....aa.")
    name.contains("ArrowBack", true) -> listOf("...aa...","..aa....",".aa.....","aaaaaaaa","aaaaaaaa",".aa.....","..aa....","...aa...")
    name.contains("KeyboardArrowRight", true) -> listOf("...aa...","....aa..",".....aa.","aaaaaaaa","aaaaaaaa",".....aa.","....aa..","...aa...")
    name.contains("Warning", true) || name.contains("Help", true) -> listOf("...aa...","..aaaa..","..a..a..",".aa..aa.",".aaaaaa.","aaaaaaaa","...aa...","........")
    name.contains("Refresh", true) || name.contains("Restart", true) -> listOf("..aaaaa.",".aa...aa","aa....a.","......aa","..aa....",".aa.....","aa...aa.",".aaaaa..")
    name.contains("Info", true) -> listOf("..aaaa..",".aa..aa.","aa.aa.aa","aa....aa","aa.aa.aa","aa.aa.aa",".aa..aa.","..aaaa..")
    name.contains("ContentCopy", true) || name.contains("Copy", true) -> listOf("..aaaaaa","..a....a","..a.aaaa","..a.a..a","aaaaa..a","a...a..a","a...aaaa","aaaaa...")
    name.contains("Download", true) -> listOf("...aa...","...aa...","...aa...",".aaaaaa.","..aaaa..","...aa...","aaaaaaaa","aaaaaaaa")
    else -> null
}

/** 3D press: face drops in hard steps while pressed, depth collapses. */
@Composable
internal fun Modifier.pixelPress(source: MutableInteractionSource): Modifier {
    val pressed by source.collectIsPressedAsState()
    val drop by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = tween(120, easing = PixelSteps),
        label = "pixelPress"
    )
    return this.offset(y = (drop * 5).dp)
}

/** Pixel wipe: navy blocks sweep across in discrete columns on tab change. */
@Composable
internal fun PixelWipeOverlay(tab: AppTab, reduceMotion: Boolean) {
    if (reduceMotion) return
    val scheme = MaterialTheme.colorScheme
    var first by remember { mutableStateOf(true) }
    val progress = remember { Animatable(1f) }
    LaunchedEffect(tab) {
        if (first) { first = false; return@LaunchedEffect }
        progress.snapTo(0f)
        progress.animateTo(1f, tween(280, easing = PixelSteps))
    }
    if (progress.value >= 1f) return
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cols = 8
        val colW = size.width / cols
        for (i in 0 until cols) {
            val local = ((progress.value * (cols + 2)) - i).coerceIn(0f, 1f)
            val h = size.height * (1f - local)
            if (h > 0f) {
                drawRect(
                    color = scheme.background,
                    topLeft = Offset(i * colW, 0f),
                    size = androidx.compose.ui.geometry.Size(colW, h),
                )
                drawRect(
                    color = scheme.secondary,
                    topLeft = Offset(i * colW, h - 6.dp.toPx()),
                    size = androidx.compose.ui.geometry.Size(colW, 6.dp.toPx()),
                )
            }
        }
    }
}

/** Codédex filter chip colors: pill outline, cyan when active. */
@Composable
internal fun falcatePillChipColors(): SelectableChipColors {
    val scheme = MaterialTheme.colorScheme
    return FilterChipDefaults.filterChipColors(
        containerColor = scheme.surfaceContainer,
        labelColor = scheme.onSurfaceVariant,
        iconColor = scheme.onSurfaceVariant,
        selectedContainerColor = scheme.secondary,
        selectedLabelColor = scheme.onSecondary,
        selectedLeadingIconColor = scheme.onSecondary,
        selectedTrailingIconColor = scheme.onSecondary
    )
}

@Composable
internal fun falcatePillChipElevation(): SelectableChipElevation =
    FilterChipDefaults.filterChipElevation(
        elevation = 0.dp,
        pressedElevation = 0.dp,
        disabledElevation = 0.dp
    )

/** Square pixel switch: bordered track, block thumb, gold when on. */
@Composable
internal fun PixelSwitch(checked: Boolean, onCheckedChange: ((Boolean) -> Unit)? = null) {
    val scheme = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .size(width = 56.dp, height = 32.dp)
            .background(if (checked) scheme.secondary else scheme.surfaceContainerHigh, PixelSteppedShape(4.dp))
            .pixelFrame(scheme.outline, scheme.surfaceContainerLowest, PixelSteppedShape(4.dp))
            .then(
                if (onCheckedChange != null) {
                    Modifier.clickable { onCheckedChange(!checked) }
                } else {
                    Modifier
                }
            )
            .padding(3.dp),
        contentAlignment = if (checked) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .background(if (checked) scheme.onSecondary else scheme.onSurfaceVariant, PixelSteppedShape(4.dp))
        )
    }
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
    internal var showManual by mutableStateOf(false)
    internal var showExtras by mutableStateOf(false)
    internal var showManager by mutableStateOf(false)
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
    internal var monetEnabled by mutableStateOf(true)
    internal var showPreflight by mutableStateOf(false)
    internal var uiSettings by mutableStateOf(FalcateUiSettings())
    internal val hazeState = HazeState()
    internal var previousManager by mutableStateOf<ManagerKind?>(null)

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
        monetEnabled = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("falcate_monet", true)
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
                fontScale = baseDensity.fontScale * uiSettings.textScale,
            )
            CompositionLocalProvider(LocalDensity provides density) {
            FalcateTheme(
                darkTheme = dark,
                monetEnabled = monetEnabled,
                highContrast = uiSettings.highContrast,
            ) {
                // COUI screens read the pixel palette, so the Codédex
                // colors apply app-wide.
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
        var navHeightPx by remember { mutableStateOf(0) }
        val inner = PaddingValues(
            top = with(density) { headerHeightPx.toDp() },
            bottom = with(density) { navHeightPx.toDp() }
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            PixelStarfield(reduceMotion = uiSettings.reduceAnimation)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .hazeSource(state = hazeState)
            ) {
                AnimatedContent(
                    targetState = tab,
                    transitionSpec = {
                        val dir = if (targetState.ordinal >= initialState.ordinal) 1 else -1
                        (slideInHorizontally(tween(160, easing = PixelSteps)) { it / 4 * dir } + fadeIn(tween(160, easing = PixelSteps))) togetherWith
                            (slideOutHorizontally(tween(160, easing = PixelSteps)) { -it / 4 * dir } + fadeOut(tween(160, easing = PixelSteps)))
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
                PixelWipeOverlay(tab, uiSettings.reduceAnimation)
                AnimatedVisibility(
                    visible = showManual,
                    enter = slideInHorizontally(tween(160, easing = PixelSteps)) { it } + fadeIn(tween(160, easing = PixelSteps)),
                    exit = slideOutHorizontally(tween(160, easing = PixelSteps)) { it } + fadeOut(tween(160, easing = PixelSteps))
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
                    enter = slideInHorizontally(tween(160, easing = PixelSteps)) { it } + fadeIn(tween(160, easing = PixelSteps)),
                    exit = slideOutHorizontally(tween(160, easing = PixelSteps)) { it } + fadeOut(tween(160, easing = PixelSteps))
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
                    enter = slideInHorizontally(tween(160, easing = PixelSteps)) { it } + fadeIn(tween(160, easing = PixelSteps)),
                    exit = slideOutHorizontally(tween(160, easing = PixelSteps)) { it } + fadeOut(tween(160, easing = PixelSteps))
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
                        large = tab == AppTab.HOME,
                        actions = if (tab == AppTab.LOGS) {
                            {
                                val label = stringResource(R.string.export_log)
                                IconButton(onClick = { shareCurrentLog() }, modifier = Modifier.clip(FalcateChipShape)) {
                                    AppIcon(Icons.Filled.Share, label, Modifier.size(28.dp))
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
                    AppBottomBar(selected = tab, onSelect = { tab = it })
                }
            }
            // Snackbar undo for manager choice (pixel pattern): inverse surface, square
            // container with hard offset shadow, short duration. The raw
            // Snackbar composable has no built-in timeout, so dismiss it
            // explicitly: after 4s, on any navigation, or when a new
            // selection replaces it (effect key changes).
            LaunchedEffect(previousManager, manager) {
                if (previousManager != null) {
                    delay(4_000)
                    previousManager = null
                }
            }
            LaunchedEffect(tab, showManager, showExtras, showManual) {
                previousManager = null
            }
            previousManager?.let { prev ->
                Snackbar(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .pixelFrame()
                        .padding(
                            start = FalcateSpacing.screenInset, end = FalcateSpacing.screenInset,
                            bottom = with(density) { navHeightPx.toDp() } + 12.dp
                        ),
                    shape = MaterialTheme.shapes.medium,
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
                            selectManager(restore)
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
        PreflightSheet()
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
        // Pixel chrome: solid navy block, hard border, no blur/glass.
        val scheme = MaterialTheme.colorScheme
        return this
            .background(scheme.background, shape)
            .border(2.dp, scheme.outlineVariant.copy(alpha = 0.45f), shape)
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    internal fun AppTopBar(
        title: String,
        onBack: (() -> Unit)? = null,
        large: Boolean = false,
        actions: (@Composable androidx.compose.foundation.layout.RowScope.() -> Unit)? = null,
    ) {
        if (large) {
            // Home header: wordmark only — no brand logo inside the app;
            // gradient or shadow — tonal surface separation only.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .blurSurface(PixelSteppedShape(4.dp))
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(horizontal = FalcateSpacing.screenInset, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    M3Text(
                        text = title.uppercase(),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // HUD resource pips beside the descriptor.
                        listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.secondary,
                            MaterialTheme.colorScheme.tertiary
                        ).forEach { pip ->
                            Box(modifier = Modifier.size(8.dp).background(pip))
                        }
                        M3Text(
                            text = stringResource(R.string.app_descriptor),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                PixelIllustration(PixelArtKind.CHIP, Modifier.size(44.dp))
                actions?.invoke(this)
            }
        } else {
            M3TopAppBar(
                modifier = Modifier.blurSurface(
                    PixelSteppedShape(4.dp)
                ),
                title = {
                    M3Text(
                        text = title.uppercase(),
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack, modifier = Modifier.clip(FalcateChipShape)) {
                            AppIcon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                stringResource(R.string.back),
                                Modifier.size(28.dp)
                            )
                        }
                    }
                },
                actions = actions ?: {},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = scheme.background,
                    scrolledContainerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                    actionIconContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    }

    @Composable
    internal fun AppBottomBar(selected: AppTab, onSelect: (AppTab) -> Unit) {
        val haptics = LocalHapticFeedback.current
        val floating = uiSettings.navStyle == FalcateNavStyle.FLOATING
        val morphRadius = 0.dp
        val scheme = MaterialTheme.colorScheme
        // Large selection pill: the active tab is one big tonal-stack
        // pill in the exact same style as the manager pill and panel
        // titles — same Monet manager container, FalcatePillShape
        // (999dp) and FalcatePillShadow — holding the bold bulky icon
        // and label as one unit. Inactive tabs stay plain on the bar.
        val pillContainer = scheme.secondaryContainer
        val bar: @Composable () -> Unit = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(88.dp)
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppTab.entries.forEach { entry ->
                    val isSelected = entry == selected
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    ) {
                        if (isSelected) {
                            // Pixel selection block: cyan border on
                            // secondary container, square radius.
                            Surface(
                                modifier = Modifier.matchParentSize()
                                    .pixelFrame(scheme.outline, Color(0xFFB97E00), FalcatePillShape),
                                shape = FalcatePillShape,
                                color = scheme.primary,
                                contentColor = scheme.onPrimary
                            ) {}
                        }
                        Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(FalcatePillShape)
                            .clickable(role = Role.Tab) {
                                if (uiSettings.haptics) {
                                    haptics.performHapticFeedback(
                                        HapticFeedbackType.TextHandleMove
                                    )
                                }
                                onSelect(entry)
                            }
                            .semantics {
                                contentDescription = entry.name
                            }
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp, Alignment.CenterVertically)
                    ) {
                        Box(
                            modifier = Modifier.size(36.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            AppIcon(
                                entry.icon, null, Modifier.size(28.dp),
                                tint = if (isSelected) {
                                    scheme.onPrimary
                                } else {
                                    scheme.onBackground.copy(alpha = 0.72f)
                                }
                            )
                        }
                        M3Text(
                            text = stringResource(entry.labelRes).uppercase(),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = if (isSelected) {
                                FontWeight.Bold
                            } else {
                                FontWeight.Medium
                            },
                            color = if (isSelected) {
                                scheme.onPrimary
                            } else {
                                scheme.onBackground.copy(alpha = 0.72f)
                            },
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
                    .padding(horizontal = FalcateSpacing.screenInset, vertical = 8.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(modifier = Modifier.pixelFrame().blurSurface(PixelSteppedShape(7.dp))) {
                    bar()
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .blurSurface(PixelSteppedShape(7.dp))
            ) {
                bar()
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
        val rows = pixelGlyphRows(icon.name)
        if (rows != null) {
            // True pixel icon: glyph drawn cell by cell on an 8x8 grid,
            // hard offset ink copy behind it like a 2-bit sprite.
            Canvas(
                modifier = modifier
                    .defaultMinSize(minWidth = 24.dp, minHeight = 24.dp)
                    .then(
                        if (contentDescription != null) {
                            Modifier.semantics { this.contentDescription = contentDescription }
                        } else {
                            Modifier
                        }
                    )
            ) {
                val cell = minOf(size.width, size.height) / 8f
                val ox = (size.width - cell * 8) / 2f
                val oy = (size.height - cell * 8) / 2f
                val shadow = 2.dp.toPx()
                rows.forEachIndexed { r, row ->
                    row.forEachIndexed { c, ch ->
                        if (ch == 'a') {
                            drawRect(
                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                topLeft = Offset(ox + c * cell + shadow, oy + r * cell + shadow),
                                size = androidx.compose.ui.geometry.Size(cell, cell),
                            )
                            drawRect(
                                color = color,
                                topLeft = Offset(ox + c * cell, oy + r * cell),
                                size = androidx.compose.ui.geometry.Size(cell, cell),
                            )
                        }
                    }
                }
            }
            return
        }
        Box(modifier = modifier.defaultMinSize(minWidth = 24.dp, minHeight = 24.dp)) {
            Image(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.matchParentSize().offset(x = 3.dp, y = 3.dp),
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.surfaceContainerLowest)
            )
            Image(
                imageVector = icon,
                contentDescription = contentDescription,
                modifier = Modifier.matchParentSize(),
                colorFilter = ColorFilter.tint(color)
            )
        }
    }

    internal fun itemDividerIndent(): Dp =
        CouiPageDefaults.rowPadding + CouiPageDefaults.iconSize + CouiPageDefaults.iconSpacing

    @Composable
    internal fun Chevron() {
        val colors = CouiPageDefaults.themeColors()
        AppIcon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, Modifier.padding(start = 4.dp).size(24.dp), tint = colors.summary)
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
        // Panel-in-panel: every menu/detail row is its own inner panel
        // with the same rounded blunt stepped corners as the base panel,
        // large radius proportional to the row height.
        Box(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 3.dp)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.shapes.large)
                .pixelFrame(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.large)
        ) {
        Item(
            icon = {
                // HUD icon slot: inset plate behind the glyph.
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.shapes.medium)
                        .pixelFrame(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.medium),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(
                        icon,
                        null,
                        Modifier.size(28.dp),
                        tint = if (enabled) MaterialTheme.colorScheme.onSecondaryContainer else colors.disabled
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
                style = MaterialTheme.typography.titleMedium,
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
PixelSwitch(checked = checked)
            }
        )
    }

    @Composable
    internal fun CouiProgressBar(progress: Float) {
        // Retro segmented meter: hard cells fill one by one, no smooth bar.
        val cells = 16
        val filled = (progress.coerceIn(0f, 1f) * cells).toInt()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(14.dp)
                .border(2.dp, MaterialTheme.colorScheme.outline, PixelSteppedShape(3.dp))
                .background(MaterialTheme.colorScheme.surfaceContainerHigh, PixelSteppedShape(3.dp))
                .padding(2.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            repeat(cells) { i ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(
                            if (i < filled) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                )
            }
        }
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

    @Composable
    internal fun HomeScreen(inner: PaddingValues) {
        LaunchedEffect(Unit) { refreshHistory() }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(
                if (uiSettings.density == FalcateDensity.COMPACT) 10.dp else 16.dp
            ),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + FalcateSpacing.screenTop,
                start = FalcateSpacing.screenInset,
                end = FalcateSpacing.screenInset,
                bottom = inner.calculateBottomPadding() + FalcateSpacing.screenBottomExtra
            )
        ) {
            item {
                StatusCard(granted = binderReady && authorized)
            }
            item {
                PrimaryActionCard()
            }
            item {
                HomePanelCard()
            }
            item {
                DeviceOverviewCard()
            }
        }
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
                    .padding(horizontal = 8.dp, vertical = 8.dp)
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.shapes.large)
                    .pixelFrame(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.large)
                    .clickable { expanded = !expanded }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.device_system),
                    kind = CouiTextKind.PreferenceTitle,
                    color = colors.title,
                    modifier = Modifier.weight(1f)
                )
                AppIcon(
                    Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    null,
                    Modifier.size(26.dp).graphicsLayer {
                        rotationZ = if (expanded) -90f else 90f
                    },
                    tint = colors.summary
                )
            }
            Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Max)
                        .padding(start = 8.dp, end = 8.dp, bottom = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.shapes.large)
                            .pixelFrame(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.large)
                            .padding(horizontal = FalcateSpacing.labelGap, vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(Modifier.size(44.dp), contentAlignment = Alignment.Center) { AppIcon(Icons.Filled.Smartphone, null, Modifier.size(28.dp), tint = MaterialTheme.colorScheme.secondary) }
                        Text(text = stringResource(R.string.device_label).uppercase(), kind = CouiTextKind.GroupTitle, color = colors.summary, maxLines = 1, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
                        Text(
                            text = deviceModel.ifBlank { Build.MANUFACTURER },
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.title,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.shapes.large)
                            .pixelFrame(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.large)
                            .padding(horizontal = FalcateSpacing.labelGap, vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(Modifier.size(44.dp), contentAlignment = Alignment.Center) { AppIcon(Icons.Filled.Info, null, Modifier.size(28.dp), tint = MaterialTheme.colorScheme.secondary) }
                        Text(text = stringResource(R.string.android_label).uppercase(), kind = CouiTextKind.GroupTitle, color = colors.summary, maxLines = 1, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
                        Text(
                            text = "Android ${Build.VERSION.RELEASE}",
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.title,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.shapes.large)
                            .pixelFrame(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.large)
                            .padding(horizontal = FalcateSpacing.labelGap, vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(Modifier.size(44.dp), contentAlignment = Alignment.Center) { AppIcon(Icons.Filled.Security, null, Modifier.size(28.dp), tint = MaterialTheme.colorScheme.tertiary) }
                        Text(text = stringResource(R.string.selinux_label).uppercase(), kind = CouiTextKind.GroupTitle, color = colors.summary, maxLines = 1, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
                        Text(
                            text = selinuxText.ifBlank { getString(R.string.unknown) },
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.title,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
            }
            // Collapse: below the horizontal device/Android/SELinux cells,
            // a vertical list of exactly three infos — jenis, kernel,
            // profil. Expand adds the remaining details below, no repeats.
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                SettingItem(
                    Icons.Filled.BugReport,
                    stringResource(R.string.exploit_method),
                    summary = exploit.fullLabel
                )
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
                SettingItem(
                    Icons.Filled.CheckBox,
                    stringResource(R.string.preflight_profile),
                    summary = if (exploit == ExploitKind.UNSUPPORTED) {
                        stringResource(R.string.home_unsupported)
                    } else {
                        stringResource(R.string.profile_match)
                    }
                )
            }
            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    SettingItem(
                        Icons.Filled.DeveloperBoard,
                        stringResource(R.string.device_codename),
                        summary = Build.DEVICE.ifBlank { getString(R.string.unknown) }
                    )
                    SettingItem(
                        Icons.Filled.DeveloperBoard,
                        stringResource(R.string.build_id),
                        summary = Build.DISPLAY.ifBlank { Build.ID.ifBlank { getString(R.string.unknown) } }
                    )
                    SettingItem(
                        Icons.Filled.Fingerprint,
                        stringResource(R.string.system_fingerprint),
                        summary = Build.FINGERPRINT
                    )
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

    /** Bold circle + check, so the badge reads like the KernelSU one. */
    @Composable
    internal fun StatusBadge(tint: Color, modifier: Modifier = Modifier) {
        Canvas(modifier) {
            val stroke = 12.dp.toPx()
            // Stepped square badge outline, same blunt pixel corners.
            val inset = stroke / 2f
            val cut = size.minDimension * 0.18f
            val badge = Path().apply {
                moveTo(inset + cut, inset)
                lineTo(size.width - inset - cut, inset)
                lineTo(size.width - inset - cut, inset + cut / 2f)
                lineTo(size.width - inset, inset + cut)
                lineTo(size.width - inset, size.height - inset - cut)
                lineTo(size.width - inset - cut, size.height - inset - cut / 2f)
                lineTo(size.width - inset - cut, size.height - inset)
                lineTo(inset + cut, size.height - inset)
                lineTo(inset + cut, size.height - inset - cut / 2f)
                lineTo(inset, size.height - inset - cut)
                lineTo(inset, inset + cut)
                lineTo(inset + cut, inset + cut / 2f)
                close()
            }
            drawPath(path = badge, color = tint, style = Stroke(width = stroke))
            val path = Path().apply {
                moveTo(size.width * 0.27f, size.height * 0.52f)
                lineTo(size.width * 0.43f, size.height * 0.68f)
                lineTo(size.width * 0.72f, size.height * 0.35f)
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = stroke, cap = StrokeCap.Square, join = StrokeJoin.Miter)
            )
        }
    }

    /**
     * Pixel section header: wide-tracked uppercase subheader
     * (titleSmall, onSurfaceVariant), not another pill panel nested in
     * the card. Hierarchy comes from type, not stacked containers.
     */
    @Composable
    internal fun PanelTitle(text: String, modifier: Modifier = Modifier) {
        // Fantasy-HUD title plate: navy plate, gold tracked label,
        // trailing pixel rule of hard dashes to the card edge.
        val scheme = MaterialTheme.colorScheme
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(start = 4.dp, end = 4.dp, top = 8.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                modifier = Modifier.pixelFrame(scheme.outline, scheme.surfaceContainerLowest, MaterialTheme.shapes.small),
                shape = MaterialTheme.shapes.small,
                color = scheme.background,
                contentColor = scheme.primary
            ) {
                M3Text(
                    text = "■ " + text.uppercase(),
                    style = MaterialTheme.typography.titleSmall,
                    color = scheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                repeat(6) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(scheme.outlineVariant.copy(alpha = 0.7f))
                    )
                }
            }
        }
    }

    @Composable
    internal fun HomeStackCard(
        cardColor: Color,
        stackColor: Color,
        content: @Composable () -> Unit
    ) {
        // Pixel card: small radius, hard border, offset shadow.
        // stackColor kept for call-site compatibility.
        Surface(
            modifier = Modifier.fillMaxWidth().pixelFrame(),
            shape = MaterialTheme.shapes.extraLarge,
            color = cardColor,
            contentColor = MaterialTheme.colorScheme.onSurface
        ) {
            Column { content() }
        }
    }

    /**
     * Breathing status mark: a filled circle carrying the state symbol
     * (check ready, question needs authorization, cross unsupported,
     * refresh while running). Color and tempo follow the real app state.
     */
    @Composable
    internal fun BreathingDot(
        color: Color,
        symbol: androidx.compose.ui.graphics.vector.ImageVector,
        symbolColor: Color,
        periodMs: Int,
        reduceMotion: Boolean
    ) {
        val transition = rememberInfiniteTransition(label = "breathingDot")
        val pulse by transition.animateFloat(
            initialValue = 0.72f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(periodMs),
                repeatMode = RepeatMode.Reverse
            ),
            label = "breathingDotPulse"
        )
        val scale = if (reduceMotion) 0.9f else 0.72f + ((pulse - 0.72f) * 4f).toInt() / 4f * 0.28f
        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(26.dp)) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .graphicsLayer { scaleX = scale; scaleY = scale }
                    .clip(FalcatePillShape)
                    .border(2.dp, color, PixelSteppedShape(4.dp))
            )
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(20.dp)
                    .clip(FalcatePillShape)
                    .background(color, FalcatePillShape)
            ) {
                AppIcon(symbol, null, Modifier.size(12.dp), tint = symbolColor)
            }
        }
    }

    @Composable
    internal fun StatusCard(granted: Boolean) {
        val scheme = MaterialTheme.colorScheme
        val backendName = PrivService.pick()?.label ?: "Wireless ADB"
        val unsupported = exploit == ExploitKind.UNSUPPORTED
        // Ready panel follows the selected theme exactly (Monet dynamic
        // color when on, Falcate fallback when off); role colors come from
        // the active scheme only, chroma lifted just enough to avoid dull
        // grey on desaturated seeds. No fixed brand hue is forced.
        val hero = falcateHeroColors(scheme)
        val container = if (unsupported) {
            falcateVivid(scheme.errorContainer, 0.42f)
        } else {
            hero.container
        }
        val content = if (unsupported) scheme.onErrorContainer else hero.content
        val keyTint = if (unsupported) scheme.error else hero.key
        // No status headline: color + tempo of the breathing dot is the
        // signal. Screen readers still get the full status text.
        val statusDescription = when {
            unsupported -> stringResource(R.string.home_unsupported)
            busy -> stringResource(R.string.running)
            granted -> stringResource(R.string.home_ready) + " \u00b7 " +
                stringResource(R.string.backend_connected, backendName) +
                " \u00b7 " + stringResource(R.string.profile_match)
            else -> stringResource(R.string.home_needs_backend) + " \u00b7 " +
                stringResource(R.string.backend_not_connected, backendName)
        }
        val statusColor = when {
            unsupported -> scheme.error
            busy -> scheme.primary
            granted -> Color(0xFF7BD88F)
            else -> Color(0xFFFFD93D)
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .pixelFrame()
                .semantics { contentDescription = statusDescription },
            shape = MaterialTheme.shapes.extraLarge,
            color = container,
            contentColor = content
        ) {
            Box {
                // Plain Monet container, no circuit or decorative background.
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Top row: status pill with symbol mark, one line.
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Status reads as plain text on the container:
                        // breathing symbol + label, no pill chrome.
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .background(hero.statusContainer, MaterialTheme.shapes.medium)
                                .pixelFrame(scheme.outlineVariant, scheme.surfaceContainerLowest, MaterialTheme.shapes.medium)
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            BreathingDot(
                                color = statusColor,
                                symbol = when {
                                    unsupported -> Icons.Filled.Close
                                    busy -> Icons.Filled.Refresh
                                    granted -> Icons.Filled.Check
                                    else -> Icons.Filled.Help
                                },
                                symbolColor = when {
                                    unsupported -> scheme.onError
                                    busy -> scheme.onPrimary
                                    granted -> Color.White
                                    else -> Color(0xFF3E2723)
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
                                text = when {
                                    unsupported -> stringResource(R.string.home_unsupported)
                                    busy -> stringResource(R.string.running)
                                    granted -> stringResource(
                                        R.string.backend_connected, backendName
                                    ) + " \u00b7 " + stringResource(R.string.profile_match)
                                    else -> stringResource(
                                        R.string.backend_not_connected, backendName
                                    )
                                },
                                style = MaterialTheme.typography.labelLarge,
                                color = hero.onStatusContainer,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(Modifier.weight(1f))
                        PixelIllustration(PixelArtKind.CHIP, Modifier.size(40.dp))
                    }
                    // Manager panel: large boxy pixel block, big clear
                    // text, chevron only (no manager icon).
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 68.dp)
                    ) {
                        Surface(
                            modifier = Modifier.matchParentSize()
                                .pixelFrame(scheme.outlineVariant, scheme.surfaceContainerLowest, MaterialTheme.shapes.large),
                            shape = MaterialTheme.shapes.large,
                            color = hero.managerContainer,
                            contentColor = content
                        ) {}
                        Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 68.dp)
                            .clip(MaterialTheme.shapes.large)
                            .clickable { showManager = true }
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            M3Text(
                                text = manager.fullLabel,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            // Meta each in its own small tonal-stack
                            // panel: installed state and attempt count.
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                listOf(
                                    managerInstalledLabel(manager),
                                    stringResource(
                                        R.string.history_attempts, historyEntries.size
                                    )
                                ).forEach { meta ->
                                    Surface(
                                        modifier = Modifier.pixelFrame(scheme.outlineVariant, scheme.surfaceContainerLowest, MaterialTheme.shapes.small),
                                        shape = MaterialTheme.shapes.small,
                                        color = scheme.surfaceContainerHigh,
                                        contentColor = content
                                    ) {
                                        M3Text(
                                            text = meta,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = content.copy(alpha = 0.9f),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.padding(
                                                horizontal = 8.dp, vertical = 4.dp
                                            )
                                        )
                                    }
                                }
                            }
                        }
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(scheme.surfaceContainerHigh, MaterialTheme.shapes.medium)
                                .pixelFrame(scheme.outlineVariant, scheme.surfaceContainerLowest, MaterialTheme.shapes.medium),
                            contentAlignment = Alignment.Center
                        ) {
                            AppIcon(
                                Icons.AutoMirrored.Filled.KeyboardArrowRight, null,
                                Modifier.size(26.dp), tint = content
                            )
                        }
                        }
                    }
                }
            }
        }
    }

    /** One tonal compartment per label/value pair in the ready panel. */
    @Composable
    internal fun HeroCell(
        label: String,
        value: String,
        cellColor: Color,
        modifier: Modifier = Modifier,
        trailing: (@Composable () -> Unit)? = null,
    ) {
        Surface(modifier = modifier.pixelFrame(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.large), shape = MaterialTheme.shapes.large, color = cellColor) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    M3Text(
                        text = label.uppercase(),
                        style = MaterialTheme.typography.labelMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    M3Text(
                        text = value,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                trailing?.invoke()
            }
        }
    }

    @Composable
    internal fun PrimaryActionCard() {
        val ctaHaptics = LocalHapticFeedback.current
        val wirelessReady = WirelessAdb.connected
        val label = when {
            busy -> stringResource(R.string.running)
            !binderReady -> stringResource(R.string.one_click_root)
            !authorized -> stringResource(R.string.grant_shizuku)
            ksuActive -> stringResource(R.string.verify_or_reroot)
            else -> stringResource(R.string.root_with_manager, manager.fullLabel)
        }
        val primaryPress = remember { MutableInteractionSource() }
        val wirelessPress = remember { MutableInteractionSource() }
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Side by side: primary action wider, Wireless ADB tonal beside
            // it, same height, so the pair takes one row of space.
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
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
                    },
                    enabled = !busy,
                    interactionSource = primaryPress,
                    modifier = Modifier
                        .weight(1.4f)
                        .pixelPress(primaryPress)
                        .pixelFrame(MaterialTheme.colorScheme.outlineVariant, Color(0xFFB97E00), PixelSteppedShape(6.dp))
                        .heightIn(min = FalcateSpacing.ctaHeight),
                    shape = PixelSteppedShape(6.dp),
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp, 0.dp, 0.dp, 0.dp),
                    contentPadding = PaddingValues(horizontal = FalcateSpacing.ctaPaddingHorizontal, vertical = FalcateSpacing.ctaPaddingVertical)
                ) {
                    if (busy) {
                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .background(MaterialTheme.colorScheme.onPrimary, PixelSteppedShape(4.dp))
                                .border(2.dp, MaterialTheme.colorScheme.outline, PixelSteppedShape(4.dp))
                        )
                        Spacer(Modifier.width(10.dp))
                    }
                    M3Text(
                        text = label,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center
                    )
                }
                FilledTonalButton(
                    onClick = { startWirelessAdbPairing() },
                    enabled = !busy,
                    interactionSource = wirelessPress,
                    modifier = Modifier
                        .weight(1f)
                        .pixelPress(wirelessPress)
                        .pixelFrame(MaterialTheme.colorScheme.outlineVariant, Color(0xFF0B6FA8), PixelSteppedShape(6.dp))
                        .heightIn(min = FalcateSpacing.ctaHeight),
                    shape = PixelSteppedShape(6.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    ),
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp, 0.dp, 0.dp, 0.dp),
                    contentPadding = PaddingValues(horizontal = FalcateSpacing.ctaPaddingHorizontal, vertical = FalcateSpacing.ctaPaddingVertical)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(Icons.Filled.Wifi, null, Modifier.size(26.dp))
                    }
                    Spacer(Modifier.width(8.dp))
                    M3Text(
                        text = if (wirelessReady) {
                            stringResource(R.string.wireless_adb_connected_button)
                        } else {
                            stringResource(R.string.wireless_adb_button)
                        },
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }

    /** One Home panel: Root manager + Extras + Manual navigation rows. */
    @Composable
    internal fun HomePanelCard() {
        val scheme = MaterialTheme.colorScheme
        val installed = remember(manager) { managerInstalledLabel(manager) }
        Surface(
            modifier = Modifier.fillMaxWidth().pixelFrame(),
            shape = MaterialTheme.shapes.extraLarge,
            color = scheme.surfaceContainerLow,
            contentColor = scheme.onSurface
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                PanelTitle(text = stringResource(R.string.home_menu))
                HomePanelRow(
                    icon = Icons.Filled.Tune,
                    title = stringResource(R.string.extras),
                    summary = stringResource(R.string.extras_summary),
                    iconTint = scheme.secondary,
                    onClick = { showExtras = true }
                )
                HomePanelRow(
                    icon = Icons.Filled.MenuBook,
                    title = stringResource(R.string.manual),
                    summary = stringResource(R.string.manual_summary),
                    iconTint = scheme.tertiary,
                    onClick = { showManual = true }
                )
            }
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
                    modifier = Modifier
                        .size(44.dp)
                        .background(scheme.secondaryContainer, MaterialTheme.shapes.medium)
                        .pixelFrame(scheme.outlineVariant, scheme.surfaceContainerLowest, MaterialTheme.shapes.medium),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(
                        icon, null, Modifier.size(28.dp),
                        tint = iconTint ?: scheme.secondary
                    )
                }
            },
            trailingContent = {
                AppIcon(
                    Icons.AutoMirrored.Filled.KeyboardArrowRight, null,
                    Modifier.size(24.dp), tint = scheme.onSurfaceVariant
                )
            },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent),
            modifier = Modifier
                .padding(horizontal = 4.dp, vertical = 3.dp)
                .background(scheme.surfaceContainerHigh, MaterialTheme.shapes.large)
                .pixelFrame(scheme.outlineVariant, scheme.surfaceContainerLowest, MaterialTheme.shapes.large)
                .clickable { onClick() }
        )
    }

    internal fun managerInstalledLabel(kind: ManagerKind): String {
        val version = runCatching {
            packageManager.getPackageInfo(kind.pkg, 0).versionName
        }.getOrNull()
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
                    modifier = Modifier.fillMaxWidth().pixelFrame(),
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
              Surface(
                shape = MaterialTheme.shapes.extraLarge,
                color = scheme.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth().pixelFrame()
              ) {
                Column(
                    modifier = Modifier.padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                  managerChoices().forEach { choice ->
                val selected = choice == manager
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = if (selected) scheme.secondaryContainer else scheme.surfaceContainerHigh,
                    contentColor = if (selected) scheme.secondary else scheme.onSurface,
                    modifier = Modifier.fillMaxWidth().pixelFrame(
                        if (selected) scheme.secondary else scheme.outlineVariant,
                        scheme.surfaceContainerLowest,
                        MaterialTheme.shapes.large
                    )
                ) {
                    ListItem(
                        headlineContent = {
                            M3Text(
                                text = choice.fullLabel,
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        supportingContent = {
                            M3Text(
                                text = managerInstalledLabel(choice),
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        leadingContent = {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .background(
                                            if (selected) scheme.secondary else Color.Transparent,
                                            PixelSteppedShape(4.dp)
                                        )
                                        .border(2.dp, if (selected) scheme.secondary else scheme.outline, PixelSteppedShape(4.dp))
                                        .clickable { selectManager(choice) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (selected) {
                                        AppIcon(Icons.Filled.Check, null, Modifier.size(16.dp), tint = scheme.onSecondary)
                                    }
                                }
                            }
                        },
                        colors = ListItemDefaults.colors(
                            containerColor = Color.Transparent
                        ),
                        modifier = Modifier.clip(MaterialTheme.shapes.large).clickable { selectManager(choice) }
                    )
                }
                  }
                }
              }
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    internal fun PreflightSheet() {
        if (!showPreflight) return
        val scheme = MaterialTheme.colorScheme
        val backendName = PrivService.pick()?.label ?: "Wireless ADB"
        val activeExtras = buildList {
            if (antiRootGuard) add(getString(R.string.after_root_disable_popup))
            if (softRebootAfter) add(getString(R.string.after_root_soft_reboot))
            if (autoRootOnBoot) add(getString(R.string.auto_root_on_boot))
            if (unloadGuard) add(getString(R.string.after_root_unload_guard))
            if (susfsSupport) add(getString(R.string.susfs_support))
            if (vfsSupport) add(getString(R.string.vfs_support))
        }
        ModalBottomSheet(
            onDismissRequest = { showPreflight = false },
            sheetState = rememberModalBottomSheetState(),
            shape = PixelSteppedShape(7.dp),
            containerColor = scheme.surfaceContainer,
            contentColor = scheme.onSurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                M3Text(
                    text = stringResource(R.string.preflight_title),
                    style = MaterialTheme.typography.headlineMedium
                )
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    PreflightRow(R.string.preflight_device, deviceModel.ifBlank { Build.MANUFACTURER })
                    PreflightRow(R.string.preflight_kernel, kernelVersion)
                    PreflightRow(R.string.preflight_profile, exploit.fullLabel)
                    PreflightRow(R.string.preflight_manager, manager.fullLabel)
                    PreflightRow(
                        R.string.preflight_backend,
                        if (authorized) {
                            stringResource(R.string.backend_authorized, backendName)
                        } else {
                            stringResource(R.string.backend_not_authorized, backendName)
                        }
                    )
                    PreflightRow(
                        R.string.preflight_extras,
                        if (activeExtras.isEmpty()) {
                            stringResource(R.string.preflight_none)
                        } else {
                            activeExtras.joinToString(", ")
                        }
                    )
                }
                Surface(
                    modifier = Modifier.fillMaxWidth().pixelFrame(),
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
                            text = stringResource(R.string.preflight_warning),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )
                    }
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
                            showPreflight = false
                            runFlow()
                        },
                        enabled = !busy,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp),
                        shape = FalcatePillShape,
                        border = BorderStroke(2.dp, scheme.outline),
                        elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp, 0.dp, 0.dp, 0.dp)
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
    internal fun PreflightRow(labelRes: Int, value: String) {
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceContainer,
            contentColor = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.fillMaxWidth().pixelFrame(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.shapes.large)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                M3Text(
                    text = stringResource(labelRes).uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                M3Text(
                    text = value,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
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
                        Chevron()
                    }
                },
                onClick = { anchor.open { expanded = true } }
            )
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                shape = MaterialTheme.shapes.large,
                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.outlineVariant)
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
                                if (value == selected) MaterialTheme.colorScheme.secondaryContainer
                                else MaterialTheme.colorScheme.surfaceContainerHigh,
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
            PixelGroup {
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
        maybeStartAutoRoot()
    }

    internal fun maybeStartAutoRoot() {
        if (!autoRootRequested) return
        if (busy) return
        if (!binderReady || !authorized) return
        autoRootRequested = false
        addLog("Auto root on boot: running")
        runFlow()
    }

    internal fun refreshKsuAsync() {
        if (PrivService.pick() == null) return
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val (active, se) = readDeviceState()
                withContext(Dispatchers.Main) {
                    ksuActive = active
                    selinuxText = se
                }
            } catch (t: Throwable) {
                // stay silent while the binder is not ready
            }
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
            .putBoolean("falcate_monet", value).apply()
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
        if (!isPairingAccessibilityEnabled()) {
            addLog("Pairing helper is not enabled")
            android.app.AlertDialog.Builder(this)
                .setTitle(R.string.accessibility_prompt_title)
                .setMessage(R.string.accessibility_prompt_message)
                .setPositiveButton(R.string.accessibility_prompt_open) { _, _ ->
                    runCatching {
                        startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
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

    internal fun isPairingAccessibilityEnabled(): Boolean {
        val enabled = runCatching {
            Settings.Secure.getString(
                contentResolver,
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            )
        }.getOrNull() ?: return false
        val target = "$packageName/com.shark.kty.PairingAccessibilityService"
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

    internal fun selectManager(kind: ManagerKind) {
        if (kind != manager) previousManager = manager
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

    internal fun runFlow() {
        busy = true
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
                withContext(Dispatchers.Main) { busy = false }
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



