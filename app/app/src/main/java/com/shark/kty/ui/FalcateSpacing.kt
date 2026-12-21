package com.shark.kty.ui

import androidx.compose.ui.unit.dp

/**
 * Falcate spacing tokens — one 4/8dp scale for every screen.
 * Screen inset, panel/card padding, gaps, rows, chips and the CTA pair all
 * read from here so Home, Manager, Logs, History, Extras, Manual and About
 * share the same rhythm. Radius stays on the official M3 shape scale (4/8/12/16/28);
 * full pill for buttons and the nav indicator.
 */
object FalcateSpacing {
    val screenInset = 12.dp
    val screenTop = 8.dp
    val screenBottomExtra = 16.dp
    val sectionGap = 12.dp
    val sectionGapCompact = 8.dp
    val cardPaddingHorizontal = 12.dp
    val cardPaddingVertical = 12.dp
    val cellPaddingHorizontal = 12.dp
    val cellPaddingVertical = 8.dp
    val rowGap = 8.dp
    val chipGap = 6.dp
    val labelGap = 4.dp
    val iconBox = 36.dp
    val iconSize = 22.dp
    val ctaHeight = 52.dp
    val ctaPaddingHorizontal = 16.dp
    val ctaPaddingVertical = 8.dp
}
