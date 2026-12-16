package com.bunleng.risk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bunleng.risk.ui.navigation.AppNavHost
import com.bunleng.risk.ui.theme.RiskTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RiskTheme {
                AppNavHost()
            }
        }
    }
}
