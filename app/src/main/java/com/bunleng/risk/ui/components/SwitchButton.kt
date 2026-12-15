package com.bunleng.risk.ui.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bunleng.risk.ui.theme.RiseTheme
import com.bunleng.risk.ui.theme.Spacing

@Composable
fun SwitchButton(
    modifier: Modifier,
    checked: Boolean = false,
    onCheckedChange: (Boolean) -> Unit
) {
    val height = 32.dp
    val width = 52.dp

    Switch(
        modifier = modifier
            .height(height)
            .width(width)
            .padding(horizontal = Spacing.xxs),
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = SwitchDefaults.colors(
            checkedThumbColor = RiseTheme.colors.thumbOn,
            uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
            checkedTrackColor = RiseTheme.colors.trackOn,
            uncheckedTrackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        )
    )
}