package com.bunleng.risk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.bunleng.risk.ui.components.AppBottomNav
import com.bunleng.risk.ui.components.BottomNavItem
import com.bunleng.risk.ui.theme.RiskTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RiskTheme {
                val items = listOf(
                    BottomNavItem(title = "Today", icon = R.drawable.ic_sun),
                    BottomNavItem(title = "Calendar", icon = R.drawable.ic_calendar),
                    BottomNavItem(title = "Settings", icon = R.drawable.ic_settings),
                )

                var selected by rememberSaveable { mutableIntStateOf(0) }

                Scaffold(
                    bottomBar = { AppBottomNav(items, selected, onItemSelected = { selected = it }) }
                ) { padding ->
//                    when (selected) {
//                        0 -> HomeScreen(Modifier.padding(padding))
//                        1 -> SettingsScreen(Modifier.padding(padding))
//                    }
                    Box(modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "Selected: ${items[selected].title}")
                    }
                }
            }
        }
    }
}