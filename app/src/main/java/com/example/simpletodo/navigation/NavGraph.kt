package com.example.simpletodo.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.simpletodo.presentation.ui.screen.TodoDetailScreen
import com.example.simpletodo.presentation.ui.screen.TodoListScreen
import com.example.simpletodo.presentation.viewmodel.TodoViewModel


@Composable
fun AppNavGraph(viewModel: TodoViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            TodoListScreen(navController = navController, viewModel = viewModel)
        }
        composable(
            route = "detail/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("todoId") ?: 0
            TodoDetailScreen(navController = navController, todoId = id, viewModel = viewModel)
        }
    }
}
