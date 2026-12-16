package com.bunleng.risk.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.bunleng.risk.R
import com.bunleng.risk.ui.components.AppBottomNav
import com.bunleng.risk.ui.components.BottomNavItem

private data class TopLevelDestination<T : Any>(
    val route: T,
    val item: BottomNavItem,
)

private val topLevelDestinations = listOf(
    TopLevelDestination(Today, BottomNavItem("Today", R.drawable.ic_sun)),
    TopLevelDestination(Calendar, BottomNavItem("Calendar", R.drawable.ic_calendar)),
    TopLevelDestination(Settings, BottomNavItem("Settings", R.drawable.ic_settings)),
)

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val selectedIndex = topLevelDestinations.indexOfFirst { dest ->
        currentDestination?.hasRoute(dest.route::class) == true
    }.coerceAtLeast(0)

    Scaffold(
        bottomBar = {
            AppBottomNav(
                items = topLevelDestinations.map { it.item },
                selectedIndex = selectedIndex,
                onItemSelected = { index ->
                    val route = topLevelDestinations[index].route
                    if (index == selectedIndex) return@AppBottomNav
                    navController.navigate(route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
            )
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Today,
            modifier = Modifier.padding(padding),
        ) {
            composable<Today> { Placeholder("Today") }
            composable<Calendar> { Placeholder("Calendar") }
            composable<Settings> { Placeholder("Settings") }
        }
    }
}

@Composable
private fun Placeholder(title: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = title)
    }
}
