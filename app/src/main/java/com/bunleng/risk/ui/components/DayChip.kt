package com.bunleng.risk.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bunleng.risk.ui.theme.RiseTheme
import com.bunleng.risk.ui.theme.RiskTheme

/** The three states of the DayChip component in Figma. */
enum class DayChipState { Work, Off, Holiday }

object DayChipDefaults {
    val Width = 40.dp
    val Height = 48.dp
    val Shape = RoundedCornerShape(12.dp)

    @Composable
    fun containerColor(state: DayChipState): Color = when (state) {
        DayChipState.Work -> MaterialTheme.colorScheme.primary
        DayChipState.Off -> MaterialTheme.colorScheme.surfaceContainer
        DayChipState.Holiday -> RiseTheme.colors.holiday
    }

    @Composable
    fun contentColor(state: DayChipState): Color = when (state) {
        DayChipState.Work -> MaterialTheme.colorScheme.onPrimary
        DayChipState.Off -> MaterialTheme.colorScheme.onSurfaceVariant
        DayChipState.Holiday -> RiseTheme.colors.onHoliday
    }
}

/**
 * One day of the week: "M", "T", "W"...
 *
 * Pass [onClick] to make it tappable (for example, picking work days in Settings).
 * Leave it null for a display-only chip (for example, the week strip on Today).
 */
@Composable
fun DayChip(
    label: String,
    state: DayChipState,
    modifier: Modifier = Modifier,
    fullDayName: String? = null, // read by TalkBack, e.g. "Monday"
    onClick: (() -> Unit)? = null,
) {
    val description = listOfNotNull(
        fullDayName ?: label,
        when (state) {
            DayChipState.Work -> "work day"
            DayChipState.Off -> "day off"
            DayChipState.Holiday -> "holiday"
        },
    ).joinToString(", ")

    val chipModifier = modifier
        .size(width = DayChipDefaults.Width, height = DayChipDefaults.Height)
        .semantics { contentDescription = description }

    val content: @Composable () -> Unit = {
        Box(contentAlignment = Alignment.Center) {
            Text(text = label, style = MaterialTheme.typography.labelLarge)
        }
    }

    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = chipModifier,
            shape = DayChipDefaults.Shape,
            color = DayChipDefaults.containerColor(state),
            contentColor = DayChipDefaults.contentColor(state),
            content = content,
        )
    } else {
        Surface(
            modifier = chipModifier,
            shape = DayChipDefaults.Shape,
            color = DayChipDefaults.containerColor(state),
            contentColor = DayChipDefaults.contentColor(state),
            content = content,
        )
    }
}

/* -------------------------------------------------------------------------- */
/*  Previews                                                                   */
/* -------------------------------------------------------------------------- */

private val DayLetters = listOf("M", "T", "W", "T", "F", "S", "S")
private val DayNames = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")

@Composable
private fun DayChipPreviewContent(darkTheme: Boolean) {
    RiskTheme(darkTheme = darkTheme) {
        Surface(color = MaterialTheme.colorScheme.background) {
            // Mon to Sat are work days by default; Sunday off.
            val workDays = remember { mutableStateListOf(true, true, true, true, true, true, false) }
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                DayLetters.forEachIndexed { i, letter ->
                    DayChip(
                        label = letter,
                        fullDayName = DayNames[i],
                        // Example: Tuesday shown as a holiday
                        state = when {
                            i == 1 -> DayChipState.Holiday
                            workDays[i] -> DayChipState.Work
                            else -> DayChipState.Off
                        },
                        onClick = { workDays[i] = !workDays[i] },
                    )
                }
            }
        }
    }
}

@Preview(name = "Light", widthDp = 380)
@Composable
private fun DayChipPreviewLight() = DayChipPreviewContent(darkTheme = false)

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun DayChipPreviewDark() = DayChipPreviewContent(darkTheme = true)
