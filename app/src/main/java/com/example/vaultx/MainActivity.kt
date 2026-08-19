package com.example.vaultx

import android.os.Bundle
import android.view.Window
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import com.example.vaultx.screens.DashboardScreen
import com.example.vaultx.ui.theme.VaultXTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Status bar ko light aur clearly visible rakhta hai
        WindowCompat.setDecorFitsSystemWindows(window, true)

        window.statusBarColor =
            getColor(com.example.vaultx.R.color.vault_background)

        WindowCompat.getInsetsController(
            window,
            window.decorView
        ).isAppearanceLightStatusBars = true

        setContent {

            VaultXTheme {

                DashboardScreen()
            }
        }
    }
}