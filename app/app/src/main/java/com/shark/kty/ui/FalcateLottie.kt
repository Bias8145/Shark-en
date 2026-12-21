package com.shark.kty.ui

import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.shark.kty.R

/** Shark animation states; each maps to a real app state, never decoration. */
enum class FalcateAnim { SWIM, WAIT, FAST, SUCCESS, FAIL, IDLE }

private fun rawRes(anim: FalcateAnim): Int = when (anim) {
    FalcateAnim.SWIM -> R.raw.falcate_swim
    FalcateAnim.WAIT -> R.raw.falcate_wait
    FalcateAnim.FAST -> R.raw.falcate_fast
    FalcateAnim.SUCCESS -> R.raw.falcate_success
    FalcateAnim.FAIL -> R.raw.falcate_fail
    FalcateAnim.IDLE -> R.raw.falcate_idle
}

/**
 * Varied Lottie shark per state. Animations are simple original JSON built
 * from the Falcate shark palette (no Premium assets); credit in About.
 * Falls back to the static logo if the composition fails to load, and shows
 * a still frame when the system animator duration scale is off.
 */
@Composable
fun FalcateLottie(
    anim: FalcateAnim,
    modifier: Modifier = Modifier,
    iterations: Int = LottieConstants.IterateForever,
    contentDescription: String? = null,
) {
    val context = LocalContext.current
    val reduceMotion = remember {
        Settings.Global.getFloat(
            context.contentResolver,
            Settings.Global.ANIMATOR_DURATION_SCALE,
            1f,
        ) == 0f
    }
    val result = rememberLottieComposition(LottieCompositionSpec.RawRes(rawRes(anim)))
    val composition = result.value
    if (composition == null) {
        FalcateLogo(modifier = modifier, contentDescription = contentDescription)
        return
    }
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = if (reduceMotion) 1 else iterations,
        isPlaying = !reduceMotion,
    )
    LottieAnimation(
        composition = composition,
        progress = { if (reduceMotion) 0.35f else progress },
        modifier = modifier,
    )
}
