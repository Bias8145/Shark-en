package com.shark.kty.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.shark.kty.ui.theme.falcateLogoColors

/**
 * Falcate mark: mdi:chip from Material Design Icons (Pictogrammers,
 * Apache 2.0), modified with a cracked split — break kernel. Colored
 * with the Material 3 primary role: dynamic Monet primary when the
 * follow-Monet toggle is on, Falcate fallback otherwise. The launcher
 * themed icon is the monochrome version tinted by the system
 * (Android 13+). No container shape or tile. 24x24 grid.
 */
private const val FALCATE_CHIP =
    "M6 4h12v1h3v2h-3v2h3v2h-3v2h3v2h-3v2h3v2h-3v1H6v-1H3v-2h3v-2H3v-2h3v-2H3V9h3V7H3V5h3zm5 11v3h1v-3zm2 0v3h1v-3zm2 0v3h1v-3zM13.5 3L11.8 7l1.4 3-2 3.5 1.4 3.5L11 21H9.4l1.6-4-1.4-3.5 2-3.5L10.2 7l1.7-4z"

private fun parsePath(data: String): Path =
    PathParser().parsePathString(data).toPath()

@Composable
fun FalcateLogo(
    modifier: Modifier = Modifier,
    followMonet: Boolean = true,
    contentDescription: String? = "Falcate",
) {
    val scheme = MaterialTheme.colorScheme
    val darkTheme = isSystemInDarkTheme()
    val colors = remember(scheme, darkTheme, followMonet) {
        falcateLogoColors(scheme, darkTheme, followMonet)
    }
    val chip = remember { parsePath(FALCATE_CHIP).apply { fillType = androidx.compose.ui.graphics.PathFillType.EvenOdd } }
    Canvas(
        modifier = if (contentDescription == null) {
            modifier
        } else {
            modifier.semantics { this.contentDescription = contentDescription }
        }
    ) {
        val scaleFactor = size.minDimension / 24f
        scale(scaleFactor, scaleFactor, pivot = androidx.compose.ui.geometry.Offset.Zero) {
            drawPath(chip, colors.body)
        }
    }
}
