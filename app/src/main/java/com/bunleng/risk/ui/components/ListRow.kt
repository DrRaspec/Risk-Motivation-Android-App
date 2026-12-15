package com.bunleng.risk.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bunleng.risk.R
import com.bunleng.risk.ui.theme.RiseShapes
import com.bunleng.risk.ui.theme.RiseTheme
import com.bunleng.risk.ui.theme.RiskTheme
import com.bunleng.risk.ui.theme.Sizes
import com.bunleng.risk.ui.theme.Spacing

/** What sits on the right of the row. Matches the ListRow variants in Figma. */
sealed interface ListRowTrailing {
    data object None : ListRowTrailing
    data object Chevron : ListRowTrailing
    data class Value(val text: String) : ListRowTrailing
    data class Toggle(val checked: Boolean, val onCheckedChange: (Boolean) -> Unit) : ListRowTrailing
}

/**
 * Settings-style row: round icon on the left, headline and supporting text, and a trailing item.
 * Figma: ListRow, 72dp tall, padding 16/12, gap 16, radius 12, surface/container.
 *
 * With [ListRowTrailing.Toggle], tapping anywhere on the row flips the switch.
 */
@Composable
fun ListRow(
    headline: String,
    modifier: Modifier = Modifier,
    supporting: String? = null,
    icon: Painter? = null,
    trailing: ListRowTrailing = ListRowTrailing.None,
    onClick: (() -> Unit)? = null,
) {
    val rowClick: (() -> Unit)? = when (trailing) {
        is ListRowTrailing.Toggle -> { { trailing.onCheckedChange(!trailing.checked) } }
        else -> onClick
    }

    val content: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 72.dp)
                .padding(horizontal = Spacing.md, vertical = Spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
        ) {
            if (icon != null) {
                Surface(
                    shape = RiseShapes.full,
                    color = MaterialTheme.colorScheme.background,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(40.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(painter = icon, contentDescription = null, modifier = Modifier.size(Sizes.iconLg))
                    }
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = headline,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (supporting != null) {
                    Text(
                        text = supporting,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            when (trailing) {
                ListRowTrailing.None -> Unit
                ListRowTrailing.Chevron -> Icon(
                    painter = painterResource(R.drawable.ic_chevron_right),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(Sizes.iconLg),
                )
                is ListRowTrailing.Value -> Text(
                    text = trailing.text,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                is ListRowTrailing.Toggle -> Switch(
                    checked = trailing.checked,
                    onCheckedChange = null, // the whole row handles the tap
                    colors = SwitchDefaults.colors(
                        checkedTrackColor = RiseTheme.colors.trackOn,
                        checkedThumbColor = RiseTheme.colors.thumbOn,
                        checkedBorderColor = RiseTheme.colors.trackOn,
                    ),
                )
            }
        }
    }

    if (rowClick != null) {
        Surface(
            onClick = rowClick,
            modifier = modifier.fillMaxWidth(),
            shape = RiseShapes.sm,
            color = MaterialTheme.colorScheme.surfaceContainer,
            content = content,
        )
    } else {
        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = RiseShapes.sm,
            color = MaterialTheme.colorScheme.surfaceContainer,
            content = content,
        )
    }
}

/* -------------------------------------------------------------------------- */
/*  Previews                                                                   */
/* -------------------------------------------------------------------------- */

@Composable
private fun ListRowPreviewContent(darkTheme: Boolean) {
    RiskTheme(darkTheme = darkTheme) {
        Surface(color = MaterialTheme.colorScheme.background) {
            var alarmOn by remember { mutableStateOf(true) }
            Column(
                modifier = Modifier.padding(Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.md),
            ) {
                ListRow(
                    headline = "Wake-up alarm",
                    supporting = "Mon to Sat",
                    icon = painterResource(R.drawable.ic_alarm),
                    trailing = ListRowTrailing.Value("6:30 AM"),
                    onClick = {},
                )
                ListRow(
                    headline = "Wake-up alarm",
                    supporting = "Mon to Sat",
                    icon = painterResource(R.drawable.ic_alarm),
                    trailing = ListRowTrailing.Toggle(alarmOn) { alarmOn = it },
                )
                ListRow(
                    headline = "Work days",
                    supporting = "Mon to Sat, skips holidays",
                    icon = painterResource(R.drawable.ic_calendar),
                    trailing = ListRowTrailing.Chevron,
                    onClick = {},
                )
            }
        }
    }
}

@Preview(name = "Light", widthDp = 360)
@Composable
private fun ListRowPreviewLight() = ListRowPreviewContent(darkTheme = false)

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun ListRowPreviewDark() = ListRowPreviewContent(darkTheme = true)
