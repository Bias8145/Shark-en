package com.selach.kty

import com.selach.kty.ui.FalcateBlurStyle
import com.selach.kty.ui.FalcateThemeMode
import com.selach.kty.ui.FalcateUiSettings
import com.selach.kty.ui.falcateTextScale
import com.selach.kty.ui.morphBlurRadiusDp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FalcateSettingsTest {
    @Test
    fun themeModeResolves() {
        assertTrue(FalcateUiSettings(themeMode = FalcateThemeMode.SYSTEM).darkTheme(true))
        assertFalse(FalcateUiSettings(themeMode = FalcateThemeMode.SYSTEM).darkTheme(false))
        assertFalse(FalcateUiSettings(themeMode = FalcateThemeMode.LIGHT).darkTheme(true))
        assertTrue(FalcateUiSettings(themeMode = FalcateThemeMode.DARK).darkTheme(false))
    }

    @Test
    fun blurFallbacks() {
        val on = FalcateUiSettings(blurEnabled = true)
        assertTrue(on.effectiveBlur(sdkInt = 31))
        assertFalse(on.effectiveBlur(sdkInt = 30))
        assertFalse(on.copy(blurEnabled = false).effectiveBlur(sdkInt = 35))
        assertFalse(on.copy(reduceAnimation = true).effectiveBlur(sdkInt = 35))
    }

    @Test
    fun blurStylesDistinctAndContrastSafe() {
        val radii = FalcateBlurStyle.entries.map {
            FalcateUiSettings(blurStyle = it).blurRadiusDp()
        }
        assertEquals(radii.size, radii.toSet().size)
        FalcateBlurStyle.entries.forEach {
            val alpha = FalcateUiSettings(blurStyle = it).blurTintAlpha()
            assertTrue(alpha in 0.3f..0.6f)
        }
    }

    @Test
    fun blurDefaultOnAndVisible() {
        val d = FalcateUiSettings()
        assertTrue(d.blurEnabled)
        assertEquals(FalcateBlurStyle.FROST, d.blurStyle)
        assertTrue(d.effectiveBlur(sdkInt = 35))
        assertTrue(d.blurRadiusDp() >= 24f)
        assertTrue(d.blurTintAlpha() <= 0.6f)
    }

    @Test
    fun morphRadiusBounds() {
        assertEquals(12f, morphBlurRadiusDp(0f), 0.01f)
        assertEquals(32f, morphBlurRadiusDp(1f), 0.01f)
        assertEquals(12f, morphBlurRadiusDp(-1f), 0.01f)
        assertEquals(32f, morphBlurRadiusDp(2f), 0.01f)
    }

    @Test
    fun textScaleSnaps() {
        assertEquals(0.9f, falcateTextScale(0.85f), 0.01f)
        assertEquals(1f, falcateTextScale(1.02f), 0.01f)
        assertEquals(1.3f, falcateTextScale(1.6f), 0.01f)
    }
}
