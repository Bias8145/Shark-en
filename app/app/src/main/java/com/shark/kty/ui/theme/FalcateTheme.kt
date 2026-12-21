package com.shark.kty.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Falcate theme foundation, following Google's official Material 3 Expressive
 * guidance (m3.material.io + Android Developers):
 *
 * - [MaterialExpressiveTheme] with the expressive motion scheme.
 * - Monet = official dynamic color: on Android 12+ the scheme is derived from
 *   the user's wallpaper; otherwise (or when Monet is off) the Falcate
 *   fallback scheme below is used. Color roles stay identical either way, so
 *   risk (tertiary) and failure (error) keep their meaning.
 * - Hex values live only here (fallback scheme) and in static launcher
 *   assets. Screens must read colors from `MaterialTheme.colorScheme`.
 */

/** Dynamic color (Monet) is available on Android 12 (API 31) and above. */
fun falcateUseDynamicColor(monetEnabled: Boolean, sdkInt: Int): Boolean =
    monetEnabled && sdkInt >= Build.VERSION_CODES.S

/** Fallback dark scheme: the characteristic Material 3 Expressive palette. */
val FalcateDarkColorScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFFD0BCFF),
    onPrimary = Color(0xFF381E72),
    primaryContainer = Color(0xFF4F378B),
    onPrimaryContainer = Color(0xFFEADDFF),
    secondary = Color(0xFFCCC2DC),
    onSecondary = Color(0xFF332D41),
    secondaryContainer = Color(0xFF4A4458),
    onSecondaryContainer = Color(0xFFE8DEF8),
    tertiary = Color(0xFFEFB8C8),
    onTertiary = Color(0xFF633B48),
    tertiaryContainer = Color(0xFF633B48),
    onTertiaryContainer = Color(0xFFFFD8E4),
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC),
    background = Color(0xFF141218),
    onBackground = Color(0xFFE6E0E9),
    surface = Color(0xFF141218),
    onSurface = Color(0xFFE6E0E9),
    surfaceVariant = Color(0xFF49454F),
    onSurfaceVariant = Color(0xFFCAC4D0),
    outline = Color(0xFF938F99),
    outlineVariant = Color(0xFF49454F),
    surfaceContainerLowest = Color(0xFF0F0D13),
    surfaceContainerLow = Color(0xFF1D1B20),
    surfaceContainer = Color(0xFF211F26),
    surfaceContainerHigh = Color(0xFF2B2930),
    surfaceContainerHighest = Color(0xFF36343B),
)

/** Fallback light scheme, same roles as the dark scheme. */
val FalcateLightColorScheme: ColorScheme = lightColorScheme(
    primary = Color(0xFF6750A4),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFEADDFF),
    onPrimaryContainer = Color(0xFF21005D),
    secondary = Color(0xFF625B71),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE8DEF8),
    onSecondaryContainer = Color(0xFF1D192B),
    tertiary = Color(0xFF7D5260),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFD8E4),
    onTertiaryContainer = Color(0xFF31111D),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFFEF7FF),
    onBackground = Color(0xFF1D1B20),
    surface = Color(0xFFFEF7FF),
    onSurface = Color(0xFF1D1B20),
    surfaceVariant = Color(0xFFE7E0EC),
    onSurfaceVariant = Color(0xFF49454F),
    outline = Color(0xFF79747E),
    outlineVariant = Color(0xFFCAC4D0),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF7F2FA),
    surfaceContainer = Color(0xFFF3EDF7),
    surfaceContainerHigh = Color(0xFFECE6F0),
    surfaceContainerHighest = Color(0xFFE6E0E9),
)

fun falcateFallbackColorScheme(darkTheme: Boolean): ColorScheme =
    if (darkTheme) FalcateDarkColorScheme else FalcateLightColorScheme

/** Fixed radius scale from the design principles: 12 / 20 / 28 / full. */
val FalcateShapes = Shapes(
    extraSmall = RoundedCornerShape(12.dp),
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

/**
 * Baseline type scale; emphasized styles are applied at the call site only
 * for status headlines and the primary action, per official guidance.
 */
val FalcateTypography = Typography(
    headlineMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.5).sp,
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
        lineHeight = 28.sp,
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp,
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp,
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.25.sp,
    ),
    labelLarge = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
    ),
)

/** Colors for the in-app shark logo, always derived from theme roles. */
data class FalcateLogoColors(
    val body: Color,
    val belly: Color,
    val gills: Color,
    val eye: Color,
)

/**
 * When [followMonet] is on, the logo follows the active (possibly dynamic)
 * primary/tertiary roles. When off, it uses the Falcate fallback roles so the
 * brand stays stable while the rest of the UI follows the wallpaper.
 */
fun falcateLogoColors(
    scheme: ColorScheme,
    darkTheme: Boolean,
    followMonet: Boolean,
): FalcateLogoColors {
    val source = if (followMonet) scheme else falcateFallbackColorScheme(darkTheme)
    return if (darkTheme) {
        FalcateLogoColors(
            // Deepen the light dark-theme primary toward its container so the
            // body reads as a solid shark against dark surfaces.
            body = lerp(source.primary, source.primaryContainer, 0.45f),
            belly = source.onPrimaryContainer,
            gills = source.tertiary,
            eye = source.onPrimary,
        )
    } else {
        FalcateLogoColors(
            body = source.primary,
            belly = source.primaryContainer,
            gills = source.tertiary,
            eye = source.onSurface,
        )
    }
}

/**
 * Ready-panel colors, derived only from the active scheme roles so the panel
 * follows the selected setting exactly: Monet on = wallpaper dynamic color,
 * Monet off = Falcate fallback, dark/light/system already resolved upstream.
 * Role discipline from one seed: primaryContainer panel, secondaryContainer
 * status pill, tertiary key/accent, fin one tonal step above the panel,
 * manager row a translucent tertiary blend. No fixed brand hue is forced.
 */
data class FalcateHeroColors(
    val container: Color,
    val content: Color,
    val fin: Color,
    val statusContainer: Color,
    val onStatusContainer: Color,
    val key: Color,
    val managerContainer: Color,
)

/**
 * Raise chroma only when a Monet seed is so desaturated the container would
 * read as dull grey. Hue and value stay untouched, so the color still belongs
 * to the wallpaper seed and on-color contrast is preserved.
 */
fun falcateVivid(color: Color, minSaturation: Float): Color {
    val hsv = FloatArray(3)
    android.graphics.Color.colorToHSV(color.toArgb(), hsv)
    if (hsv[1] >= minSaturation) return color
    hsv[1] = minSaturation
    return Color(android.graphics.Color.HSVToColor(hsv))
}

fun falcateHeroColors(scheme: ColorScheme): FalcateHeroColors {
    val container = falcateVivid(scheme.primaryContainer, 0.42f)
    val content = scheme.onPrimaryContainer
    return FalcateHeroColors(
        container = container,
        content = content,
        fin = lerp(container, content, 0.10f),
        statusContainer = falcateVivid(scheme.secondaryContainer, 0.38f),
        onStatusContainer = scheme.onSecondaryContainer,
        key = falcateVivid(scheme.tertiary, 0.45f),
        managerContainer = lerp(
            container,
            falcateVivid(scheme.tertiaryContainer, 0.38f),
            0.45f
        ),
    )
}

/** Push on-colors to pure black/white extremes for the high-contrast setting. */
fun falcateHighContrast(scheme: ColorScheme, darkTheme: Boolean): ColorScheme {
    val on = if (darkTheme) Color.White else Color.Black
    return scheme.copy(
        onPrimary = if (darkTheme) Color.Black else Color.White,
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
    val baseScheme = when {
        falcateUseDynamicColor(monetEnabled, Build.VERSION.SDK_INT) && darkTheme ->
            dynamicDarkColorScheme(context)
        falcateUseDynamicColor(monetEnabled, Build.VERSION.SDK_INT) ->
            dynamicLightColorScheme(context)
        else -> falcateFallbackColorScheme(darkTheme)
    }
    val colorScheme = if (highContrast) falcateHighContrast(baseScheme, darkTheme) else baseScheme
    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        motionScheme = MotionScheme.expressive(),
        shapes = FalcateShapes,
        typography = FalcateTypography,
        content = content,
    )
}
