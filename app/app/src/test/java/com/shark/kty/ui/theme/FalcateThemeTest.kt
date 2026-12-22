package com.selach.kty.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FalcateThemeTest {

    @Test
    fun monetUsesDynamicColorOnAndroid12AndAbove() {
        assertTrue(falcateUseDynamicColor(monetEnabled = true, sdkInt = 31))
        assertTrue(falcateUseDynamicColor(monetEnabled = true, sdkInt = 33))
        assertTrue(falcateUseDynamicColor(monetEnabled = true, sdkInt = 37))
    }

    @Test
    fun monetFallsBackBelowAndroid12() {
        assertFalse(falcateUseDynamicColor(monetEnabled = true, sdkInt = 30))
        assertFalse(falcateUseDynamicColor(monetEnabled = true, sdkInt = 26))
    }

    @Test
    fun monetOffAlwaysUsesFallback() {
        assertFalse(falcateUseDynamicColor(monetEnabled = false, sdkInt = 37))
        assertFalse(falcateUseDynamicColor(monetEnabled = false, sdkInt = 31))
    }

    @Test
    fun fallbackSchemesKeepSemanticRolesDistinct() {
        for (scheme in listOf(FalcateDarkColorScheme, FalcateLightColorScheme)) {
            // Ready (tertiary) and failure (error) must never collapse into
            // the primary action color, whatever the wallpaper seed is.
            assertNotEquals(scheme.primary, scheme.tertiary)
            assertNotEquals(scheme.primary, scheme.error)
            assertNotEquals(scheme.tertiaryContainer, scheme.errorContainer)
            assertNotEquals(scheme.primaryContainer, scheme.errorContainer)
        }
    }

    @Test
    fun fallbackDarkSchemeMatchesIosTokens() {
        // iOS dark: black grouped background, #1C1C1E cards, #0A84FF accent.
        assertEquals(Color(0xFF0A84FF), FalcateDarkColorScheme.primary)
        assertEquals(Color(0xFF000000), FalcateDarkColorScheme.background)
        assertEquals(Color(0xFF1C1C1E), FalcateDarkColorScheme.surface)
        assertEquals(Color(0xFF30D158), FalcateDarkColorScheme.tertiary)
        assertEquals(Color(0xFFFF453A), FalcateDarkColorScheme.error)
    }

    @Test
    fun fallbackLightSchemeMatchesIosTokens() {
        // iOS light: #F2F2F7 grouped background, white cards, #007AFF accent.
        assertEquals(Color(0xFF007AFF), FalcateLightColorScheme.primary)
        assertEquals(Color(0xFFF2F2F7), FalcateLightColorScheme.background)
        assertEquals(Color(0xFFFFFFFF), FalcateLightColorScheme.surface)
        assertEquals(Color(0xFF34C759), FalcateLightColorScheme.tertiary)
        assertEquals(Color(0xFFFF3B30), FalcateLightColorScheme.error)
    }

    @Test
    fun fallbackSchemeFollowsDarkThemeFlag() {
        assertEquals(FalcateDarkColorScheme, falcateFallbackColorScheme(darkTheme = true))
        assertEquals(FalcateLightColorScheme, falcateFallbackColorScheme(darkTheme = false))
    }

    @Test
    fun highContrastForcesOnColorsOnly() {
        val dark = falcateHighContrast(FalcateDarkColorScheme, darkTheme = true)
        assertEquals(Color.White, dark.onSurface)
        assertEquals(Color.White, dark.onPrimaryContainer)
        // Surfaces and accents stay iOS; only the on-colors change.
        assertEquals(FalcateDarkColorScheme.surface, dark.surface)
        assertEquals(FalcateDarkColorScheme.primary, dark.primary)

        val light = falcateHighContrast(FalcateLightColorScheme, darkTheme = false)
        assertEquals(Color.Black, light.onSurface)
        assertEquals(FalcateLightColorScheme.surface, light.surface)
    }

    @Test
    fun typographyMatchesIosScale() {
        // 34sp large title (Bold at most), 17sp body Regular.
        assertEquals(34.sp, FalcateTypography.headlineLarge.fontSize)
        assertEquals(FontWeight.Bold, FalcateTypography.headlineLarge.fontWeight)
        assertEquals(17.sp, FalcateTypography.bodyLarge.fontSize)
        assertEquals(FontWeight.Normal, FalcateTypography.bodyLarge.fontWeight)
        assertEquals(13.sp, FalcateTypography.labelMedium.fontSize)
    }

    @Test
    fun shapesMatchIosGroupedRadius() {
        assertEquals(androidx.compose.foundation.shape.RoundedCornerShape(12.dp), FalcateShapes.medium)
    }

    @Test
    fun heroColorsUsePlainIosSurfaces() {
        val colors = falcateHeroColors(FalcateLightColorScheme)
        assertEquals(FalcateLightColorScheme.surfaceContainerLow, colors.container)
        assertEquals(FalcateLightColorScheme.onSurface, colors.content)
        assertEquals(FalcateLightColorScheme.primary, colors.key)
    }
}
