package com.screensearch.app.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.screensearch.app.ui.screens.*
import com.screensearch.app.ui.theme.*

sealed class Screen(val route: String) {
    object Discover : Screen("discover")
    object Gallery  : Screen("gallery")
    object Detail   : Screen("detail/{screenshotId}") {
        fun createRoute(id: Int) = "detail/$id"
    }
    object Settings : Screen("settings")
}

data class NavItem(
    val screen: Screen,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector = icon,
)

val navItems = listOf(
    NavItem(Screen.Discover, "Discover", Icons.Default.Explore,    Icons.Filled.Explore),
    NavItem(Screen.Gallery,  "Gallery",  Icons.Default.PhotoLibrary,Icons.Filled.PhotoLibrary),
    NavItem(Screen.Settings, "Settings", Icons.Default.Settings,    Icons.Filled.Settings),
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBar = currentRoute in listOf(
        Screen.Discover.route, Screen.Gallery.route, Screen.Settings.route
    )

    Scaffold(
        containerColor = Void,
        bottomBar = {
            if (showBar) {
                NavigationBar(
                    containerColor = SurfaceDeep,
                    tonalElevation = androidx.compose.ui.unit.Dp.Unspecified,
                ) {
                    navItems.forEach { item ->
                        val selected = currentRoute == item.screen.route
                        NavigationBarItem(
                            selected = selected,
                            onClick  = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState    = true
                                }
                            },
                            icon  = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.icon,
                                    contentDescription = item.label,
                                )
                            },
                            label = { Text(item.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor   = Accent,
                                selectedTextColor   = Accent,
                                unselectedIconColor = OnSurfaceLow,
                                unselectedTextColor = OnSurfaceLow,
                                indicatorColor      = AccentGlow,
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController    = navController,
            startDestination = Screen.Discover.route,
            modifier         = Modifier.padding(innerPadding),
            enterTransition  = { fadeIn(tween(220)) + slideInHorizontally(tween(220)) { it / 6 } },
            exitTransition   = { fadeOut(tween(180)) },
        ) {
            composable(Screen.Discover.route) {
                DiscoverScreen(onScreenshotClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                })
            }
            composable(Screen.Gallery.route) {
                GalleryScreen(onItemClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                })
            }
            composable(
                route     = Screen.Detail.route,
                arguments = listOf(navArgument("screenshotId") { type = NavType.IntType })
            ) { back ->
                val id = back.arguments?.getInt("screenshotId") ?: 1
                DetailScreen(screenshotId = id, onBack = { navController.popBackStack() })
            }
            composable(Screen.Settings.route) { SettingsScreen() }
        }
    }
}
