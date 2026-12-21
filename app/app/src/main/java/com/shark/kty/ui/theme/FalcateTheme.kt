package com.shark.kty.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.googlefonts.Font as GoogleFontFile
import androidx.compose.ui.text.googlefonts.GoogleFont
import com.shark.kty.R
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Falcate visual system: full Codédex-style 2-bit pixel game UI.
 *
 * Verified reference (codedex.io): deep navy background with pixel stars, white stepped-corner cards,
 * golden-yellow primary action, cyan active status, lilac/purple banner,
 * pixel/8-bit headings with clean body text, wide-tracked uppercase labels,
 * rectangular cards with small corner radius and thin blue-grey borders,
 * hard offset bottom-edge shadows like physical game buttons.
 *
 * No Material visual language: Compose components are only the plumbing;
 * every token below is pixel — square-ish shapes, hard borders, offset
 * shadows (applied via pixelFrame), monospace pixel-style type.
 * Monet keeps only the accent roles (gold/cyan/lilac follow the wallpaper
 * seed when enabled); the navy/cream pixel base never changes.
 *
 * Codédex design system (Jackie Liu) as restraint reference: pixel
 * display type for headings/labels, clean sans body text, semantic
 * light/dark palette, one reusable pixel border for cards, modals and
 * containers — pixel accents used sparingly, never on every glyph.
 * Style references only (no assets copied): Figma PixelPop UI Kit
 * (pixel windows/buttons/cards), Fantasy Game UI & HUD Kit by Enkaria
 * (CC BY 4.0; double-framed HUD panels, title plates, corner rivets,
 * resource badges), Retro UI Kit by Enkaria (CC BY 4.0; segmented
 * meters, plate headers), 2D Game UI Kit (CC BY 4.0).
 *
 * 3D card palette on every panel: navy background, white card face,
 * golden-yellow primary, blue secondary action, cyan active/status,
 * lilac banner/container, grey-blue edge (outlineVariant border +
 * surfaceContainerLowest extruded depth face).
 */

fun falcateUseDynamicColor(monetEnabled: Boolean, sdkInt: Int): Boolean =
    monetEnabled && sdkInt >= Build.VERSION_CODES.S

/** Codédex dark: navy near-black, gold primary, cyan active, lilac banner. */
val FalcateDarkColorScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFFFFC400),
    onPrimary = Color(0xFF1A1A2E),
    primaryContainer = Color(0xFFC4B5FD),
    onPrimaryContainer = Color(0xFF241A4D),
    secondary = Color(0xFF0F9BE8),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFCFF6FF),
    onSecondaryContainer = Color(0xFF063A4D),
    tertiary = Color(0xFF8B7CF6),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE6DEFF),
    onTertiaryContainer = Color(0xFF2A1F5C),
    error = Color(0xFFD64545),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFE3E3),
    onErrorContainer = Color(0xFF6B1414),
    background = Color(0xFF050A24),
    onBackground = Color(0xFFF5F7FF),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF141A2E),
    surfaceVariant = Color(0xFFF4F6FB),
    onSurfaceVariant = Color(0xFF5B6B82),
    outline = Color(0xFF54677F),
    outlineVariant = Color(0xFF93A7BF),
    surfaceContainerLowest = Color(0xFF8FA3BC),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFF4F6FB),
    surfaceContainerHighest = Color(0xFFE8EEF7),
    inverseSurface = Color(0xFFFFFFFF),
    inverseOnSurface = Color(0xFF141A2E),
    inversePrimary = Color(0xFF0F7FC4),
)

/** Codédex light: cream paper, ink borders, same gold/cyan/lilac accents. */
val FalcateLightColorScheme: ColorScheme = lightColorScheme(
    primary = Color(0xFFFFC400),
    onPrimary = Color(0xFF1A1A2E),
    primaryContainer = Color(0xFFEDE8FF),
    onPrimaryContainer = Color(0xFF241A4D),
    secondary = Color(0xFF0F9BE8),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD9F6FF),
    onSecondaryContainer = Color(0xFF06222B),
    tertiary = Color(0xFF7B61C9),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFEDE8FF),
    onTertiaryContainer = Color(0xFF241A4D),
    error = Color(0xFFD64545),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFE3E3),
    onErrorContainer = Color(0xFF4D1F2A),
    background = Color(0xFF0A1440),
    onBackground = Color(0xFFF5F7FF),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF141A2E),
    surfaceVariant = Color(0xFFF4F6FB),
    onSurfaceVariant = Color(0xFF5B6B82),
    outline = Color(0xFF54677F),
    outlineVariant = Color(0xFF93A7BF),
    surfaceContainerLowest = Color(0xFF8FA3BC),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFF4F6FB),
    surfaceContainerHighest = Color(0xFFE8EEF7),
    inverseSurface = Color(0xFFFFFFFF),
    inverseOnSurface = Color(0xFF141A2E),
    inversePrimary = Color(0xFF0F7FC4),
)

fun falcateFallbackColorScheme(darkTheme: Boolean): ColorScheme =
    if (darkTheme) FalcateDarkColorScheme else FalcateLightColorScheme

/**
 * Rounded 2-bit pixel corners, like the Codédex signup card/buttons:
 * each corner rounds off in four small blunt square steps (a fine pixel
 * staircase approximating a modest radius) — subtle and proportional,
 * never exaggerated, never a sharp box or a pointed tip. [step] is the
 * total corner cut itself, so cards round only slightly more than chips.
 */
class PixelSteppedShape(private val step: Dp) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val cut = with(density) { step.toPx() }
            .coerceAtMost(minOf(size.width, size.height) / 2f)
            .coerceAtLeast(0f)
        val u = cut / 4f
        val w = size.width
        val h = size.height
        val path = Path().apply {
            // Top edge, then each corner as a 4-step blunt staircase.
            moveTo(cut, 0f)
            lineTo(w - cut, 0f)
            lineTo(w - cut, u); lineTo(w - 3 * u, u); lineTo(w - 3 * u, 2 * u)
            lineTo(w - 2 * u, 2 * u); lineTo(w - 2 * u, 3 * u); lineTo(w - u, 3 * u)
            lineTo(w - u, cut); lineTo(w, cut)
            lineTo(w, h - cut)
            lineTo(w - u, h - cut); lineTo(w - u, h - 3 * u); lineTo(w - 2 * u, h - 3 * u)
            lineTo(w - 2 * u, h - 2 * u); lineTo(w - 3 * u, h - 2 * u); lineTo(w - 3 * u, h - u)
            lineTo(w - cut, h - u); lineTo(w - cut, h)
            lineTo(cut, h)
            lineTo(cut, h - u); lineTo(3 * u, h - u); lineTo(3 * u, h - 2 * u)
            lineTo(2 * u, h - 2 * u); lineTo(2 * u, h - 3 * u); lineTo(u, h - 3 * u)
            lineTo(u, h - cut); lineTo(0f, h - cut)
            lineTo(0f, cut)
            lineTo(u, cut); lineTo(u, 3 * u); lineTo(2 * u, 3 * u)
            lineTo(2 * u, 2 * u); lineTo(3 * u, 2 * u); lineTo(3 * u, u)
            lineTo(cut, u)
            close()
        }
        return Outline.Generic(path)
    }
    override fun equals(other: Any?): Boolean = other is PixelSteppedShape && other.step == step
    override fun hashCode(): Int = step.hashCode()
}

/** Pixel shape scale: stepped corners everywhere, bigger step on cards. */
val FalcateShapes = Shapes(
    extraSmall = PixelSteppedShape(3.dp),
    small = PixelSteppedShape(4.dp),
    medium = PixelSteppedShape(5.dp),
    large = PixelSteppedShape(6.dp),
    extraLarge = PixelSteppedShape(7.dp),
)

/**
 * Codédex pairing: Pixel Grid headings/labels + Mulish body.
 * Pixel Grid (Caron Twice) is a paid MyFonts family (app licence), so
 * the free closest match is bundled instead: Pixelify Sans (SIL OFL
 * 1.1, Google Fonts). Mulish itself is OFL 1.1 and used as-is.
 * Both load via downloadable Google Fonts; system font is the
 * fallback until the download lands or without Play services.
 */
@OptIn(ExperimentalTextApi::class)
private val falcateFontProvider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs,
)

@OptIn(ExperimentalTextApi::class)
val FalcatePixelFontFamily = FontFamily(
    GoogleFontFile(GoogleFont("Pixelify Sans"), falcateFontProvider, FontWeight.Normal),
    GoogleFontFile(GoogleFont("Pixelify Sans"), falcateFontProvider, FontWeight.SemiBold),
    GoogleFontFile(GoogleFont("Pixelify Sans"), falcateFontProvider, FontWeight.Bold),
)

@OptIn(ExperimentalTextApi::class)
val FalcateBodyFontFamily = FontFamily(
    GoogleFontFile(GoogleFont("Mulish"), falcateFontProvider, FontWeight.Normal),
    GoogleFontFile(GoogleFont("Mulish"), falcateFontProvider, FontWeight.Medium),
    GoogleFontFile(GoogleFont("Mulish"), falcateFontProvider, FontWeight.SemiBold),
    GoogleFontFile(GoogleFont("Mulish"), falcateFontProvider, FontWeight.Bold),
)

private fun pixelStyle(
    weight: FontWeight, size: Int, line: Int, spacing: Float = 0f,
    pixel: Boolean = true,
) = TextStyle(
    // Pixel display face for headings/labels; Mulish for body copy,
    // per the Codédex design system.
    fontFamily = if (pixel) FalcatePixelFontFamily else FalcateBodyFontFamily,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = line.sp,
    letterSpacing = spacing.sp,
    // Hard stepped 3D pixel shadow, no blur: glyphs read as sprites.
    // Sprite shadow only on pixel display type; body stays clean.
    shadow = if (pixel) Shadow(
        color = Color(0xFF8FA3BC),
        offset = Offset(2f, 2f),
        blurRadius = 0f,
    ) else null,
)

/** Pixel display headings + wide-tracked labels, clean sans body. */
val FalcateTypography = Typography(
    displayLarge = pixelStyle(FontWeight.Black, 40, 48, 0.6f),
    displayMedium = pixelStyle(FontWeight.Black, 34, 42, 0.6f),
    displaySmall = pixelStyle(FontWeight.Black, 28, 36, 0.6f),
    headlineLarge = pixelStyle(FontWeight.Black, 26, 34, 0.6f),
    headlineMedium = pixelStyle(FontWeight.Black, 22, 30, 0.6f),
    headlineSmall = pixelStyle(FontWeight.Black, 20, 28, 0.6f),
    titleLarge = pixelStyle(FontWeight.Bold, 18, 24, 0.6f),
    titleMedium = pixelStyle(FontWeight.Bold, 15, 21, 0.6f),
    titleSmall = pixelStyle(FontWeight.Bold, 13, 18, 0.8f),
    bodyLarge = pixelStyle(FontWeight.SemiBold, 15, 22, 0f, pixel = false),
    bodyMedium = pixelStyle(FontWeight.Normal, 13, 19, 0f, pixel = false),
    bodySmall = pixelStyle(FontWeight.Normal, 12, 17, 0f, pixel = false),
    labelLarge = pixelStyle(FontWeight.Bold, 13, 18, 0.8f),
    labelMedium = pixelStyle(FontWeight.Bold, 11, 15, 1.2f),
    labelSmall = pixelStyle(FontWeight.Bold, 10, 14, 1.4f),
)

data class FalcateHeroColors(
    val container: Color,
    val content: Color,
    val fin: Color,
    val statusContainer: Color,
    val onStatusContainer: Color,
    val key: Color,
    val managerContainer: Color,
)

fun falcateVivid(color: Color, minSaturation: Float): Color {
    val hsv = FloatArray(3)
    android.graphics.Color.colorToHSV(color.toArgb(), hsv)
    if (hsv[1] >= minSaturation) return color
    hsv[1] = minSaturation
    return Color(android.graphics.Color.HSVToColor(hsv))
}

/** Ready panel: lilac banner container, cyan status, navy manager block. */
fun falcateHeroColors(scheme: ColorScheme): FalcateHeroColors {
    val container = scheme.surfaceContainer
    val content = scheme.onSurface
    return FalcateHeroColors(
        container = container,
        content = content,
        fin = lerp(container, content, 0.10f),
        statusContainer = scheme.secondaryContainer,
        onStatusContainer = scheme.onSecondaryContainer,
        key = scheme.tertiary,
        managerContainer = scheme.surfaceContainerHigh,
    )
}

fun falcateHighContrast(scheme: ColorScheme, darkTheme: Boolean): ColorScheme {
    val on = if (darkTheme) Color.White else Color.Black
    return scheme.copy(
        onPrimaryContainer = on,
        onSecondaryContainer = on,
        onTertiaryContainer = on,
        onErrorContainer = on,
        onSurface = on,
        onSurfaceVariant = on,
        onBackground = on,
    )
}

@Composable
fun FalcateTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    monetEnabled: Boolean = true,
    highContrast: Boolean = false,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val pixelBase = falcateFallbackColorScheme(darkTheme)
    // Monet tints only the accent roles from the wallpaper seed; the
    // Codédex navy/cream pixel base, borders and shapes stay fixed.
    val baseScheme = if (falcateUseDynamicColor(monetEnabled, Build.VERSION.SDK_INT)) {
        val dynamic = if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        pixelBase.copy(
            tertiary = falcateVivid(dynamic.tertiary, 0.5f),
            tertiaryContainer = falcateVivid(dynamic.tertiaryContainer, 0.35f),
        )
    } else {
        pixelBase
    }
    val colorScheme = if (highContrast) falcateHighContrast(baseScheme, darkTheme) else baseScheme
    MaterialTheme(
        colorScheme = colorScheme,
        shapes = FalcateShapes,
        typography = FalcateTypography,
        content = content,
    )
}
