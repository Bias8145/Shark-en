package com.shark.kty.ui

import androidx.compose.ui.unit.dp

/**
 * Falcate spacing tokens — one 4/8dp scale for every screen.
 * Screen inset, panel/card padding, gaps, rows, chips and the CTA pair all
 * read from here so Home, Manager, Logs, History, Extras, Manual and About
 * share the same rhythm. Radius stays on the Material 3 shape scale
 * (12/16/20/28/32/full); buttons and chips are full pills.
 */
object FalcateSpacing {
    val screenInset = 20.dp
    val screenTop = 16.dp
    val screenBottomExtra = 40.dp
    val sectionGap = 16.dp
    val sectionGapCompact = 12.dp
    val cardPaddingHorizontal = 20.dp
    val cardPaddingVertical = 16.dp
    val cellPaddingHorizontal = 16.dp
    val cellPaddingVertical = 12.dp
    val rowGap = 12.dp
    val chipGap = 8.dp
    val labelGap = 4.dp
    val iconBox = 44.dp
    val iconSize = 22.dp
    val ctaHeight = 64.dp
    val ctaPaddingHorizontal = 16.dp
    val ctaPaddingVertical = 12.dp
}
