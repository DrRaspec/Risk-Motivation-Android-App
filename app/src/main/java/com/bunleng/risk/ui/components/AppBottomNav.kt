package com.bunleng.risk.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.bunleng.risk.R

data class BottomNavItem(
    val title: String,
    @param:DrawableRes val icon: Int,
)

@Composable
fun AppBottomNav(
    items: List<BottomNavItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val itemColors = NavigationBarItemDefaults.colors(
        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
        selectedTextColor = MaterialTheme.colorScheme.onSurface,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
    )

    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
    ) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = { onItemSelected(index) },
                icon = {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = null,
                    )
                },
                label = {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.labelSmall,
                    )
                },
                colors = itemColors,
            )
        }
    }
}

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppBottomNavPreviewLight() {
    AppBottomNav(
        items = listOf(
            BottomNavItem("Today", R.drawable.ic_sun),
            BottomNavItem("Calendar", R.drawable.ic_calendar),
            BottomNavItem("Settings", R.drawable.ic_settings),
        ),
        selectedIndex = 0,
        onItemSelected = {},
    )
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppBottomNavPreviewDark() {
    AppBottomNav(
        items = listOf(
            BottomNavItem("Today", R.drawable.ic_sun),
            BottomNavItem("Calendar", R.drawable.ic_calendar),
            BottomNavItem("Settings", R.drawable.ic_settings),
        ),
        selectedIndex = 0,
        onItemSelected = {},
    )
}