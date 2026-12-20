package com.shark.kty.ui.theme

import androidx.compose.ui.graphics.Color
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
            // Risk (tertiary) and failure (error) must never collapse into the
            // primary action color, whatever the wallpaper seed is.
            assertNotEquals(scheme.primary, scheme.tertiary)
            assertNotEquals(scheme.primary, scheme.error)
            assertNotEquals(scheme.tertiaryContainer, scheme.errorContainer)
            assertNotEquals(scheme.primaryContainer, scheme.errorContainer)
        }
    }

    @Test
    fun fallbackDarkSchemeMatchesDesignTokens() {
        assertEquals(Color(0xFFD0BCFF), FalcateDarkColorScheme.primary)
        assertEquals(Color(0xFF4F378B), FalcateDarkColorScheme.primaryContainer)
        assertEquals(Color(0xFF633B48), FalcateDarkColorScheme.tertiaryContainer)
        assertEquals(Color(0xFF141218), FalcateDarkColorScheme.surface)
    }

    @Test
    fun logoFollowsMonetRolesWhenEnabled() {
        val dynamicLike = FalcateDarkColorScheme.copy(
            primary = Color(0xFFA9C6FF),
            tertiary = Color(0xFF8FD0C5),
        )
        val colors = falcateLogoColors(dynamicLike, darkTheme = true, followMonet = true)
        assertEquals(Color(0xFF8FD0C5), colors.gills)
        assertNotEquals(
            falcateLogoColors(dynamicLike, darkTheme = true, followMonet = false).body,
            colors.body,
        )
    }

    @Test
    fun logoKeepsBrandRolesWhenMonetFollowingIsOff() {
        val dynamicLike = FalcateLightColorScheme.copy(
            primary = Color(0xFF2E6B4F),
            tertiary = Color(0xFFB26A00),
        )
        val colors = falcateLogoColors(dynamicLike, darkTheme = false, followMonet = false)
        assertEquals(FalcateLightColorScheme.primary, colors.body)
        assertEquals(FalcateLightColorScheme.tertiary, colors.gills)
    }
}
