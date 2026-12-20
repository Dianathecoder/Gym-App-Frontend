package com.example.gym_app_frontend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.gym_app_frontend.ui.AppNavigation
import com.example.gym_app_frontend.ui.theme.AppgymTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppgymTheme {
                AppNavigation()
            }
        }
    }
}
