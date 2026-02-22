package com.mirea.servicesabc.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mirea.servicesabc.MainScreen
import com.mirea.servicesabc.task5.TimerScreen
import com.mirea.servicesabc.task6.OneTimeTimerScreen
import com.mirea.servicesabc.task7.RandomNumberScreen

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object Timer : Screen("timer")
    object OneTimeTimer : Screen("one_time_timer")
    object RandomNumber : Screen("random_number")
}

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {
            MainScreen(
                onTimerClick = {
                    navController.navigate(Screen.Timer.route)
                },
                onOneTimeTimerClick = {
                    navController.navigate(Screen.OneTimeTimer.route)
                },
                onRandomNumberClick = {
                    navController.navigate(Screen.RandomNumber.route)
                }
            )
        }

        composable(Screen.Timer.route) {
            TimerScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.OneTimeTimer.route) {
            OneTimeTimerScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.RandomNumber.route) {
            RandomNumberScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}