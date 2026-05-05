package com.example.fase3app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fase3app.navigation.AppNavigation
import com.example.fase3app.ui.theme.Fase3AppTheme
import com.example.fase3app.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Fase3AppTheme {
                AppRoot()
            }
        }
    }
}

@Composable
fun AppRoot(appViewModel: AppViewModel = viewModel()) {
    AppNavigation(appViewModel = appViewModel)
}