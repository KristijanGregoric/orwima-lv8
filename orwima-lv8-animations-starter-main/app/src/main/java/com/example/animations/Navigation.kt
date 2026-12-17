package com.example.animations

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private const val NAV_ANIM_DURATION = 350

@Composable
fun AppNavigation(
    darkTheme: Boolean = false,
    onToggleTheme: () -> Unit = {}
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list",
        enterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(NAV_ANIM_DURATION)
            )
        },
        exitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(NAV_ANIM_DURATION)
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(NAV_ANIM_DURATION)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(NAV_ANIM_DURATION)
            )
        }
    ) {
        composable("list") {
            TaskListScreen(
                onTaskClick = { task -> navController.navigate("details/${task.id}") },
                darkTheme = darkTheme,
                onToggleTheme = onToggleTheme
            )
        }
        composable("details/{taskId}") { entry ->
            val id = entry.arguments?.getString("taskId")?.toIntOrNull()
            val task = allTasks.firstOrNull { it.id == id }

            if (task != null) {
                TaskDetailsScreen(task = task, onBack = { navController.popBackStack() })
            }
        }
    }
}