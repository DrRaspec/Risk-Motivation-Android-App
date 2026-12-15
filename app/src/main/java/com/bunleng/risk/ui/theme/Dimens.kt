package com.bunleng.risk.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

/**
 * Global sizes for Rise, taken from the number variables and screens in the Rise Figma file.
 * Use these instead of typing dp values in screens, so spacing stays consistent.
 */

/** Spacing for padding, margins and gaps. Figma: space/4 ... space/48. */
object Spacing {
    val xxs = 4.dp   // space/4: icon to label, tight gaps
    val xs = 8.dp    // space/8: chips in a row, small gaps
    val sm = 12.dp   // space/12: inside cards, list rows
    val md = 16.dp   // space/16: screen edge padding, card padding
    val lg = 24.dp   // space/24: gap between sections on a screen
    val xl = 32.dp   // space/32: big section breaks
    val xxl = 48.dp  // space/48: top of welcome / hero areas

    // Screen layout, from the "content" frame on every screen
    val screenHorizontal = md   // 16
    val screenVertical = md     // 16
    val sectionGap = lg         // 24
}

/** Corner radius. Figma: radius/sm, radius/lg, radius/full. */
object Radius {
    val xs = 4.dp    // small tags, progress bars
    val sm = 12.dp   // radius/sm: day chips, small cards, inputs
    val md = 24.dp   // medium cards
    val lg = 28.dp   // radius/lg: big cards (quote card, today card), sheets
}

/** Ready-made shapes for Modifier.clip() and Surface(shape = ...). */
object RiseShapes {
    val xs = RoundedCornerShape(Radius.xs)
    val sm = RoundedCornerShape(Radius.sm)
    val md = RoundedCornerShape(Radius.md)
    val lg = RoundedCornerShape(Radius.lg)
    val full = CircleShape   // radius/full: buttons, pills, avatars
}

/** Fixed sizes for components. */
object Sizes {
    // Icons
    val iconSm = 18.dp
    val iconMd = 20.dp
    val iconLg = 24.dp

    // Buttons (match AppButtonSize)
    val buttonSm = 40.dp
    val buttonMd = 48.dp
    val buttonLg = 56.dp

    // Day chip
    val dayChipWidth = 40.dp
    val dayChipHeight = 48.dp

    // Bottom navigation bar
    val navBarHeight = 80.dp

    // Borders
    val border = 1.dp
    val borderThick = 2.dp   // outlined buttons
}
