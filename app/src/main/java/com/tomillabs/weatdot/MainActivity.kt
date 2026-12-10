package com.tomillabs.weatdot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.tomillabs.weatdot.features.mainview.presentation.MainViewScreen
import com.tomillabs.weatdot.features.mainview.presentation.MainViewViewModel
import com.tomillabs.weatdot.features.settings.main_settings.presentation.MainSettingsScreen
import com.tomillabs.weatdot.ui.theme.WeatDotTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()

        splashScreen.setKeepOnScreenCondition {
            viewModel.uiState.value.weatherInfo == null
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            WeatDotTheme {
                MainSettingsScreen()
                MainViewScreen(viewModel = viewModel)
            }
        }
    }
}