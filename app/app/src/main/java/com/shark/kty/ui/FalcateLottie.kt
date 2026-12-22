package com.shark.kty.ui

import android.provider.Settings as AndroidSettings
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import com.airbnb.lottie.LottieProperty
import com.airbnb.lottie.model.KeyPath
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieDynamicProperty
import com.airbnb.lottie.compose.rememberLottieDynamicProperties
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.shark.kty.R

/**
 * Functional animation states, relevant to each feature. The shark stays the
 * logo only (splash/launcher/header/About) so it is never redundant here.
 * Candidates from the audit are Lottie Simple License designs (root key,
 * connection pulse, gear, checkmark, circle error, search, history, palette);
 * the shipped JSON is original simple artwork in that functional language
 * because the licensed files could not be downloaded from the build sandbox.
 * Credit and sources are listed in About.
 */
enum class FalcateAnim { KEY, PULSE, GEAR, SUCCESS, FAIL, SEARCH, HISTORY, PALETTE }

private fun rawRes(anim: FalcateAnim): Int = when (anim) {
    FalcateAnim.KEY -> R.raw.falcate_key
    FalcateAnim.PULSE -> R.raw.falcate_pulse
    FalcateAnim.GEAR -> R.raw.falcate_gear
    FalcateAnim.SUCCESS -> R.raw.falcate_success
    FalcateAnim.FAIL -> R.raw.falcate_fail
    FalcateAnim.SEARCH -> R.raw.falcate_search
    FalcateAnim.HISTORY -> R.raw.falcate_history
    FalcateAnim.PALETTE -> R.raw.falcate_palette
}

private fun fallbackIcon(anim: FalcateAnim): ImageVector = when (anim) {
    FalcateAnim.KEY -> Icons.Filled.VpnKey
    FalcateAnim.PULSE -> Icons.Filled.Wifi
    FalcateAnim.GEAR -> Icons.Filled.Settings
    FalcateAnim.SUCCESS -> Icons.Filled.CheckBox
    FalcateAnim.FAIL -> Icons.Filled.Error
    FalcateAnim.SEARCH -> Icons.Filled.Search
    FalcateAnim.HISTORY -> Icons.Filled.History
    FalcateAnim.PALETTE -> Icons.Filled.Palette
}

/**
 * Lottie in a fixed slot, always centered in its shape. Falls back to the
 * matching Material Symbols icon (never the logo) if composition fails, and
 * shows a still frame when reduce motion is on in Settings or system-wide.
 */
@Composable
fun FalcateLottie(
    anim: FalcateAnim,
    modifier: Modifier = Modifier,
    iterations: Int = LottieConstants.IterateForever,
    contentDescription: String? = null,
    reduceMotion: Boolean = false,
    // Theme-token tints for the key layers (body/check/ring vs inner),
    // so it stays high-contrast on any container, Monet included.
    bodyTint: Color? = null,
    innerTint: Color? = null,
    accentTint: Color? = null,
) {
    val context = LocalContext.current
    val systemReduceMotion = remember {
        AndroidSettings.Global.getFloat(
            context.contentResolver,
            AndroidSettings.Global.ANIMATOR_DURATION_SCALE,
            1f,
        ) == 0f
    }
    val still = reduceMotion || systemReduceMotion
    val result = rememberLottieComposition(LottieCompositionSpec.RawRes(rawRes(anim)))
    val composition = result.value
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        if (composition == null) {
            Icon(
                imageVector = fallbackIcon(anim),
                contentDescription = contentDescription,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.matchParentSize(),
            )
        } else {
            val progress by animateLottieCompositionAsState(
                composition = composition,
                iterations = if (still) 1 else iterations,
                isPlaying = !still,
            )
            val dynamicProperties = if (bodyTint != null && innerTint != null) {
                rememberLottieDynamicProperties(
                    LottieDynamicProperty(LottieProperty.COLOR, KeyPath("body", "**")) {
                        bodyTint.toArgb()
                    },
                    LottieDynamicProperty(LottieProperty.COLOR, KeyPath("check", "**")) {
                        bodyTint.toArgb()
                    },
                    LottieDynamicProperty(LottieProperty.COLOR, KeyPath("ring", "**")) {
                        bodyTint.toArgb()
                    },
                    LottieDynamicProperty(LottieProperty.COLOR, KeyPath("inner", "**")) {
                        innerTint.toArgb()
                    },
                    LottieDynamicProperty(LottieProperty.COLOR, KeyPath("accent", "**")) {
                        (accentTint ?: bodyTint).toArgb()
                    },
                )
            } else {
                null
            }
            LottieAnimation(
                composition = composition,
                progress = { if (still) 0.375f else (progress * 8f).toInt() / 8f },
                modifier = Modifier.matchParentSize(),
                dynamicProperties = dynamicProperties,
            )
        }
    }
}
