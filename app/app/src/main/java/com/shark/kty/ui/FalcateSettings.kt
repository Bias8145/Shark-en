package com.shark.kty.ui

import android.content.SharedPreferences
import android.os.Build

/** UI-only preferences for the Falcate v2 revision. Root behaviour never reads these. */
enum class FalcateThemeMode { SYSTEM, LIGHT, DARK }
enum class FalcateNavStyle { FLOATING, FIXED }
enum class FalcateBlurStyle { FROST, GLASS, IPHONE, MORPH }
enum class FalcateLanguage { SYSTEM, INDONESIAN, ENGLISH }
enum class FalcateDensity { COMFORTABLE, COMPACT }

data class FalcateUiSettings(
    val themeMode: FalcateThemeMode = FalcateThemeMode.SYSTEM,
    val navStyle: FalcateNavStyle = FalcateNavStyle.FLOATING,
    val blurEnabled: Boolean = true,
    val blurStyle: FalcateBlurStyle = FalcateBlurStyle.FROST,
    val highContrast: Boolean = false,
    val reduceAnimation: Boolean = false,
    val textScale: Float = 1f,
    val haptics: Boolean = true,
    val language: FalcateLanguage = FalcateLanguage.SYSTEM,
    val density: FalcateDensity = FalcateDensity.COMFORTABLE,
) {
    fun darkTheme(systemDark: Boolean): Boolean = when (themeMode) {
        FalcateThemeMode.SYSTEM -> systemDark
        FalcateThemeMode.LIGHT -> false
        FalcateThemeMode.DARK -> true
    }

    /** Backdrop blur needs API 31+; below that (or off / reduce motion) surfaces stay tonal solid. */
    fun effectiveBlur(sdkInt: Int = Build.VERSION.SDK_INT): Boolean =
        blurEnabled && !reduceAnimation && sdkInt >= Build.VERSION_CODES.S

    /** Base blur radius in dp per style; Morph animates between [morphBlurRadius] bounds. */
    fun blurRadiusDp(): Float = when (blurStyle) {
        FalcateBlurStyle.FROST -> 28f
        FalcateBlurStyle.GLASS -> 14f
        FalcateBlurStyle.IPHONE -> 22f
        FalcateBlurStyle.MORPH -> 20f
    }

    /** Tint alpha over the blurred backdrop; high enough to keep text contrast safe. */
    fun blurTintAlpha(): Float = when (blurStyle) {
        FalcateBlurStyle.FROST -> 0.78f
        FalcateBlurStyle.GLASS -> 0.55f
        FalcateBlurStyle.IPHONE -> 0.68f
        FalcateBlurStyle.MORPH -> 0.70f
    }

    fun noiseFactor(): Float = when (blurStyle) {
        FalcateBlurStyle.FROST -> 0.18f
        FalcateBlurStyle.GLASS -> 0.05f
        FalcateBlurStyle.IPHONE -> 0.10f
        FalcateBlurStyle.MORPH -> 0.12f
    }
}

/** Morph blur radius for a 0..1 state progress (scroll / nav expand / sheet / busy). */
fun morphBlurRadiusDp(progress: Float): Float =
    12f + 20f * progress.coerceIn(0f, 1f)

fun falcateTextScale(raw: Float): Float =
    listOf(0.9f, 1f, 1.15f, 1.3f).minByOrNull { kotlin.math.abs(it - raw) } ?: 1f

private inline fun <reified T : Enum<T>> parseEnum(raw: String?, fallback: T): T =
    enumValues<T>().firstOrNull { it.name == raw } ?: fallback

fun loadFalcateUiSettings(prefs: SharedPreferences): FalcateUiSettings = FalcateUiSettings(
    themeMode = parseEnum(prefs.getString(KEY_THEME, null), FalcateThemeMode.SYSTEM),
    navStyle = parseEnum(prefs.getString(KEY_NAV, null), FalcateNavStyle.FLOATING),
    blurEnabled = prefs.getBoolean(KEY_BLUR_ON, true),
    blurStyle = parseEnum(prefs.getString(KEY_BLUR_STYLE, null), FalcateBlurStyle.FROST),
    highContrast = prefs.getBoolean(KEY_CONTRAST, false),
    reduceAnimation = prefs.getBoolean(KEY_REDUCE_ANIM, false),
    textScale = falcateTextScale(prefs.getFloat(KEY_TEXT_SCALE, 1f)),
    haptics = prefs.getBoolean(KEY_HAPTICS, true),
    language = parseEnum(prefs.getString(KEY_LANGUAGE, null), FalcateLanguage.SYSTEM),
    density = parseEnum(prefs.getString(KEY_DENSITY, null), FalcateDensity.COMFORTABLE),
)

fun saveFalcateUiSettings(prefs: SharedPreferences, s: FalcateUiSettings) {
    prefs.edit()
        .putString(KEY_THEME, s.themeMode.name)
        .putString(KEY_NAV, s.navStyle.name)
        .putBoolean(KEY_BLUR_ON, s.blurEnabled)
        .putString(KEY_BLUR_STYLE, s.blurStyle.name)
        .putBoolean(KEY_CONTRAST, s.highContrast)
        .putBoolean(KEY_REDUCE_ANIM, s.reduceAnimation)
        .putFloat(KEY_TEXT_SCALE, s.textScale)
        .putBoolean(KEY_HAPTICS, s.haptics)
        .putString(KEY_LANGUAGE, s.language.name)
        .putString(KEY_DENSITY, s.density.name)
        .apply()
}

const val FALCATE_PREFS = "pyb110"
private const val KEY_THEME = "falcate_theme_mode"
private const val KEY_NAV = "falcate_nav_style"
private const val KEY_BLUR_ON = "falcate_blur_enabled"
private const val KEY_BLUR_STYLE = "falcate_blur_style"
private const val KEY_CONTRAST = "falcate_high_contrast"
private const val KEY_REDUCE_ANIM = "falcate_reduce_animation"
private const val KEY_TEXT_SCALE = "falcate_text_scale"
private const val KEY_HAPTICS = "falcate_haptics"
private const val KEY_LANGUAGE = "falcate_language"
private const val KEY_DENSITY = "falcate_density"
