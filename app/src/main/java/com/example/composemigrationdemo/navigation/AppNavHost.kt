package com.example.composemigrationdemo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.composemigrationdemo.ui.screens.DashboardScreen
import com.example.composemigrationdemo.ui.screens.LessonDetailScreen
import com.example.composemigrationdemo.ui.screens.SignupScreen

private object Routes {
    const val Signup = "signup"
    const val Dashboard = "dashboard"
    const val Lesson = "lesson/{lessonId}"

    fun lesson(lessonId: Int) = "lesson/$lessonId"
}

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Signup,
        modifier = modifier,
    ) {
        composable(Routes.Signup) {
            SignupScreen(
                onSignupComplete = {
                    navController.navigate(Routes.Dashboard) {
                        popUpTo(Routes.Signup) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.Dashboard) {
            DashboardScreen(
                onLessonClick = { lesson ->
                    navController.navigate(Routes.lesson(lesson.id))
                },
            )
        }

        composable(
            route = Routes.Lesson,
            arguments = listOf(navArgument("lessonId") { type = NavType.IntType }),
        ) { backStackEntry ->
            LessonDetailScreen(
                lessonId = backStackEntry.arguments?.getInt("lessonId") ?: 0,
                onBack = navController::popBackStack,
            )
        }
    }
}

