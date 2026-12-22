package com.selach.kty.ui.theme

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Falcate visual system: clean iOS style on every screen.
 * Light: system gray grouped background (#F2F2F7), white cards, blue
 * accent (#007AFF). Dark: black background, dark gray cards (#1C1C1E /
 * #2C2C2E), bright blue accent (#0A84FF). Monet is OFF by default
 * (opt-in only); when enabled it only tints the accent and the iOS
 * surfaces stay. Shape: iOS radii 8/10/12/16/20, grouped lists 12.
 * Type: iOS scale (34 large title Bold at most, 17 body Regular,
 * SemiBold only for emphasis), system sans. Separation is the
 * grouped background plus inset hairline separators between grouped
 * rows; no border or edge around any panel.
 */

fun falcateUseDynamicColor(monetEnabled: Boolean, sdkInt: Int): Boolean =
    monetEnabled && sdkInt >= Build.VERSION_CODES.S

val FalcateDarkColorScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFF0A84FF), onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF0A2A4A), onPrimaryContainer = Color(0xFF7AB8FF),
    secondary = Color(0xFF98989F), onSecondary = Color(0xFF000000),
    secondaryContainer = Color(0xFF2C2C2E), onSecondaryContainer = Color(0xFFFFFFFF),
    tertiary = Color(0xFF30D158), onTertiary = Color(0xFF000000),
    tertiaryContainer = Color(0xFF0E2E18), onTertiaryContainer = Color(0xFF7BE495),
    error = Color(0xFFFF453A), onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFF3A1512), onErrorContainer = Color(0xFFFFB3AB),
    background = Color(0xFF000000), onBackground = Color(0xFFFFFFFF),
    surface = Color(0xFF1C1C1E), onSurface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFF2C2C2E), onSurfaceVariant = Color(0xFF98989F),
    outline = Color(0xFF48484A), outlineVariant = Color(0xFF38383A),
    surfaceContainerLowest = Color(0xFF1C1C1E), surfaceContainerLow = Color(0xFF1C1C1E),
    surfaceContainer = Color(0xFF2C2C2E), surfaceContainerHigh = Color(0xFF3A3A3C),
    surfaceContainerHighest = Color(0xFF48484A),
    inverseSurface = Color(0xFFF2F2F7), inverseOnSurface = Color(0xFF000000),
    inversePrimary = Color(0xFF007AFF),
)

val FalcateLightColorScheme: ColorScheme = lightColorScheme(
    primary = Color(0xFF007AFF), onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE8F2FF), onPrimaryContainer = Color(0xFF0040DD),
    secondary = Color(0xFF6E6E73), onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE9E9EB), onSecondaryContainer = Color(0xFF000000),
    tertiary = Color(0xFF34C759), onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE6F7EC), onTertiaryContainer = Color(0xFF14532D),
    error = Color(0xFFFF3B30), onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFE5E3), onErrorContainer = Color(0xFF7A0C07),
    background = Color(0xFFF2F2F7), onBackground = Color(0xFF000000),
    surface = Color(0xFFFFFFFF), onSurface = Color(0xFF000000),
    surfaceVariant = Color(0xFFE9E9EB), onSurfaceVariant = Color(0xFF6E6E73),
    outline = Color(0xFFC6C6C8), outlineVariant = Color(0xFFE5E5EA),
    surfaceContainerLowest = Color(0xFFFFFFFF), surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFF2F2F7), surfaceContainerHigh = Color(0xFFE9E9EB),
    surfaceContainerHighest = Color(0xFFE5E5EA),
    inverseSurface = Color(0xFF1C1C1E), inverseOnSurface = Color(0xFFFFFFFF),
    inversePrimary = Color(0xFF0A84FF),
)

fun falcateFallbackColorScheme(darkTheme: Boolean): ColorScheme =
    if (darkTheme) FalcateDarkColorScheme else FalcateLightColorScheme

val FalcateShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(20.dp),
)

val FalcateTypography = Typography(
    displayLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, fontSize = 34.sp, lineHeight = 41.sp, letterSpacing = (-0.4).sp),
    displayMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 28.sp, lineHeight = 34.sp, letterSpacing = (-0.35).sp),
    displaySmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = (-0.3).sp),
    headlineLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, fontSize = 34.sp, lineHeight = 41.sp, letterSpacing = (-0.4).sp),
    headlineMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 34.sp, letterSpacing = (-0.35).sp),
    headlineSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 22.sp, letterSpacing = (-0.3).sp),
    titleLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 22.sp, letterSpacing = (-0.25).sp),
    titleMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 17.sp, lineHeight = 22.sp, letterSpacing = (-0.25).sp),
    titleSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 15.sp, lineHeight = 20.sp, letterSpacing = (-0.2).sp),
    bodyLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 17.sp, lineHeight = 22.sp, letterSpacing = (-0.25).sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 20.sp, letterSpacing = (-0.2).sp),
    bodySmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 18.sp, letterSpacing = (-0.1).sp),
    labelLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 17.sp, lineHeight = 22.sp, letterSpacing = (-0.2).sp),
    labelMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 18.sp, letterSpacing = (-0.1).sp),
    labelSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp),
)

data class FalcateHeroColors(
    val container: Color, val content: Color, val fin: Color,
    val statusContainer: Color, val onStatusContainer: Color,
    val key: Color, val managerContainer: Color,
)

fun falcateVivid(color: Color, minSaturation: Float): Color {
    val hsv = FloatArray(3)
    android.graphics.Color.colorToHSV(color.toArgb(), hsv)
    if (hsv[1] >= minSaturation) return color
    hsv[1] = minSaturation
    return Color(android.graphics.Color.HSVToColor(hsv))
}

fun falcateHeroColors(scheme: ColorScheme): FalcateHeroColors {
    val container = scheme.surfaceContainerLow
    val content = scheme.onSurface
    return FalcateHeroColors(
        container = container, content = content,
        fin = lerp(container, content, 0.06f),
        statusContainer = scheme.surfaceContainerLow,
        onStatusContainer = scheme.onSurface,
        key = scheme.primary,
        managerContainer = scheme.surfaceContainerLow,
    )
}

fun falcateHighContrast(scheme: ColorScheme, darkTheme: Boolean): ColorScheme {
    val on = if (darkTheme) Color.White else Color.Black
    return scheme.copy(
        onPrimaryContainer = on, onSecondaryContainer = on,
        onTertiaryContainer = on, onErrorContainer = on,
        onSurface = on, onSurfaceVariant = on, onBackground = on,
    )
}

@Composable
fun FalcateTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    monetEnabled: Boolean = false,
    highContrast: Boolean = false,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val iosScheme = falcateFallbackColorScheme(darkTheme)
    val baseScheme = if (falcateUseDynamicColor(monetEnabled, Build.VERSION.SDK_INT)) {
        // iOS surfaces stay; Monet only tints the accent.
        val dynamic = if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        iosScheme.copy(
            primary = dynamic.primary, onPrimary = dynamic.onPrimary,
            primaryContainer = dynamic.primaryContainer,
            onPrimaryContainer = dynamic.onPrimaryContainer,
            inversePrimary = dynamic.inversePrimary,
        )
    } else {
        iosScheme
    }
    val colorScheme = if (highContrast) falcateHighContrast(baseScheme, darkTheme) else baseScheme
    MaterialTheme(
        colorScheme = colorScheme,
        shapes = FalcateShapes,
        typography = FalcateTypography,
        content = content,
    )
}
