package com.screensearch.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.screensearch.app.navigation.AppNavigation
import com.screensearch.app.ui.theme.ScreenSearchTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScreenSearchTheme {
                AppNavigation()
            }
        }
    }
}
