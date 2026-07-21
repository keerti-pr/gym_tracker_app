package com.gymtracker.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.gymtracker.app.ui.screens.ActiveWorkoutScreen
import com.gymtracker.app.ui.screens.AnalyticsScreen
import com.gymtracker.app.ui.screens.CalendarScreen
import com.gymtracker.app.ui.screens.SplitRecommendationScreen
import com.gymtracker.app.ui.theme.PrimaryNeonOrange
import com.gymtracker.app.ui.theme.SurfaceDark
import com.gymtracker.app.ui.theme.TextSecondary
import com.gymtracker.app.viewmodel.GymViewModel

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Split : Screen("split", "Split", Icons.Default.FitnessCenter)
    object ActiveWorkout : Screen("workout", "Workout", Icons.Default.PlayCircle)
    object Calendar : Screen("calendar", "Calendar", Icons.Default.CalendarMonth)
    object Analytics : Screen("analytics", "Progress", Icons.Default.TrendingUp)
}

@Composable
fun MainNavGraph(viewModel: GymViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val screens = listOf(Screen.Split, Screen.ActiveWorkout, Screen.Calendar, Screen.Analytics)

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = SurfaceDark) {
                screens.forEach { screen ->
                    val isSelected = currentRoute == screen.route
                    NavigationBarItem(
                        icon = { Icon(imageVector = screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = isSelected,
                        onClick = {
                            if (currentRoute != screen.route) {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryNeonOrange,
                            selectedTextColor = PrimaryNeonOrange,
                            indicatorColor = PrimaryNeonOrange.copy(alpha = 0.15f),
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Split.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Split.route) {
                SplitRecommendationScreen(
                    viewModel = viewModel,
                    onStartWorkout = { dayName ->
                        viewModel.startWorkoutSession(dayName)
                        navController.navigate(Screen.ActiveWorkout.route)
                    }
                )
            }
            composable(Screen.ActiveWorkout.route) {
                ActiveWorkoutScreen(
                    viewModel = viewModel,
                    onFinishWorkout = {
                        navController.navigate(Screen.Calendar.route)
                    }
                )
            }
            composable(Screen.Calendar.route) {
                CalendarScreen(viewModel = viewModel)
            }
            composable(Screen.Analytics.route) {
                AnalyticsScreen(viewModel = viewModel)
            }
        }
    }
}
