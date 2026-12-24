package com.nexus11.app.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.nexus11.app.core.navigation.Routes
import com.nexus11.app.features.auth.LoginScreen
import com.nexus11.app.features.splash.SplashScreen
import com.nexus11.app.ui.features.MainShell

@Composable
fun NexusApp() {
    val navController = rememberNavController()
    var previewMode by rememberSaveable { mutableStateOf(false) }

    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Routes.Login) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.Login) {
            LoginScreen(
                onPreview = {
                    previewMode = true
                    navController.navigate(Routes.Main) {
                        popUpTo(Routes.Login) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.Main) {
            MainShell(
                previewMode = previewMode,
                onLogout = {
                    previewMode = false
                    navController.navigate(Routes.Login) {
                        popUpTo(Routes.Main) { inclusive = true }
                    }
                },
            )
        }
    }
}
