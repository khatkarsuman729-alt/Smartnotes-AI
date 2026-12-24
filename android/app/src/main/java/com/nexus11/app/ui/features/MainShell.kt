package com.nexus11.app.ui.features

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nexus11.app.core.navigation.Routes
import com.nexus11.app.features.dashboard.DashboardScreen
import com.nexus11.app.features.library.LibraryScreen
import com.nexus11.app.features.notes.NotesScreen
import com.nexus11.app.features.profile.ProfileScreen

private data class MainDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
)

@Composable
fun MainShell(previewMode: Boolean, onLogout: () -> Unit) {
    val navController = rememberNavController()
    val destinations = listOf(
        MainDestination(Routes.Dashboard, "Home", Icons.Default.Home),
        MainDestination(Routes.Library, "Library", Icons.Default.MenuBook),
        MainDestination(Routes.Notes, "Notes", Icons.Default.Description),
        MainDestination(Routes.Profile, "Profile", Icons.Default.Person),
    )

    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            NavigationBar {
                destinations.forEach { destination ->
                    val selected = currentDestination?.hierarchy?.any {
                        it.route == destination.route
                    } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(Routes.Dashboard) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = destination.label) },
                        label = { Text(destination.label) },
                    )
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Dashboard,
            modifier = Modifier.padding(padding),
        ) {
            composable(Routes.Dashboard) {
                DashboardScreen(previewMode)
            }
            composable(Routes.Library) {
                LibraryScreen(previewMode)
            }
            composable(Routes.Notes) {
                NotesScreen(previewMode)
            }
            composable(Routes.Profile) {
                ProfileScreen(previewMode, onLogout)
            }
        }
    }
}
