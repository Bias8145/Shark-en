package com.shark.kty.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Falcate visual system: full Codédex-style 2-bit pixel game UI.
 *
 * Verified reference (codedex.io): near-black navy background, white text,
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
 */

fun falcateUseDynamicColor(monetEnabled: Boolean, sdkInt: Int): Boolean =
    monetEnabled && sdkInt >= Build.VERSION_CODES.S

/** Codédex dark: navy near-black, gold primary, cyan active, lilac banner. */
val FalcateDarkColorScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFFFFD93D),
    onPrimary = Color(0xFF1A1A2E),
    primaryContainer = Color(0xFF2A1F4D),
    onPrimaryContainer = Color(0xFFF5F7FF),
    secondary = Color(0xFF6EE7FF),
    onSecondary = Color(0xFF06222B),
    secondaryContainer = Color(0xFF0B1026),
    onSecondaryContainer = Color(0xFFD9F6FF),
    tertiary = Color(0xFFB8A9FF),
    onTertiary = Color(0xFF241A4D),
    tertiaryContainer = Color(0xFF2A1F4D),
    onTertiaryContainer = Color(0xFFEDE8FF),
    error = Color(0xFFFF6B6B),
    onError = Color(0xFF2B0A0A),
    errorContainer = Color(0xFF4D1F2A),
    onErrorContainer = Color(0xFFFFE3E3),
    background = Color(0xFF0B1026),
    onBackground = Color(0xFFF5F7FF),
    surface = Color(0xFF0B1026),
    onSurface = Color(0xFFF5F7FF),
    surfaceVariant = Color(0xFF151B3A),
    onSurfaceVariant = Color(0xFFB9C2E8),
    outline = Color(0xFF6EE7FF),
    outlineVariant = Color(0xFF46538A),
    surfaceContainerLowest = Color(0xFF060818),
    surfaceContainerLow = Color(0xFF0B1026),
    surfaceContainer = Color(0xFF151B3A),
    surfaceContainerHigh = Color(0xFF151B3A),
    surfaceContainerHighest = Color(0xFF1E274D),
    inverseSurface = Color(0xFFF5F7FF),
    inverseOnSurface = Color(0xFF0B1026),
    inversePrimary = Color(0xFF8A6D00),
)

/** Codédex light: cream paper, ink borders, same gold/cyan/lilac accents. */
val FalcateLightColorScheme: ColorScheme = lightColorScheme(
    primary = Color(0xFFFFD93D),
    onPrimary = Color(0xFF1A1A2E),
    primaryContainer = Color(0xFFEDE8FF),
    onPrimaryContainer = Color(0xFF241A4D),
    secondary = Color(0xFF0096C7),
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
    background = Color(0xFFFFF8E7),
    onBackground = Color(0xFF1A1A2E),
    surface = Color(0xFFFFF8E7),
    onSurface = Color(0xFF1A1A2E),
    surfaceVariant = Color(0xFFFFF1D6),
    onSurfaceVariant = Color(0xFF4A4A6A),
    outline = Color(0xFF1A1A2E),
    outlineVariant = Color(0xFFC9C2E8),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFFFDF5),
    surfaceContainer = Color(0xFFFFF1D6),
    surfaceContainerHigh = Color(0xFFFFE8B8),
    surfaceContainerHighest = Color(0xFFFFDF9E),
    inverseSurface = Color(0xFF0B1026),
    inverseOnSurface = Color(0xFFF5F7FF),
    inversePrimary = Color(0xFFFFD93D),
)

fun falcateFallbackColorScheme(darkTheme: Boolean): ColorScheme =
    if (darkTheme) FalcateDarkColorScheme else FalcateLightColorScheme

/** Pixel shape scale: rectangular, small radius only — no pills, no blobs. */
val FalcateShapes = Shapes(
    extraSmall = RoundedCornerShape(0.dp),
    small = RoundedCornerShape(0.dp),
    medium = RoundedCornerShape(0.dp),
    large = RoundedCornerShape(0.dp),
    extraLarge = RoundedCornerShape(2.dp),
)

private fun pixelStyle(weight: FontWeight, size: Int, line: Int, spacing: Float = 0f) = TextStyle(
    fontFamily = FontFamily.Monospace,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = line.sp,
    letterSpacing = spacing.sp,
)

/** Pixel type: monospace everywhere, bold headings, wide-tracked labels. */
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
    bodyLarge = pixelStyle(FontWeight.Bold, 15, 22, 0.6f),
    bodyMedium = pixelStyle(FontWeight.Bold, 13, 19, 0.6f),
    bodySmall = pixelStyle(FontWeight.Bold, 12, 17, 0.6f),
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
    val container = scheme.primaryContainer
    val content = scheme.onPrimaryContainer
    return FalcateHeroColors(
        container = container,
        content = content,
        fin = lerp(container, content, 0.10f),
        statusContainer = scheme.secondaryContainer,
        onStatusContainer = scheme.onSecondaryContainer,
        key = scheme.tertiary,
        managerContainer = scheme.surfaceContainer,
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
            primary = falcateVivid(dynamic.primary, 0.55f),
            secondary = falcateVivid(dynamic.secondary, 0.55f),
            tertiary = falcateVivid(dynamic.tertiary, 0.5f),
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
