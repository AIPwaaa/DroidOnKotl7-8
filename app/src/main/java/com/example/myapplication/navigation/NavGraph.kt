package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.presentation.ui.screen.TodoDetailScreen
import com.example.myapplication.presentation.ui.screen.TodoListScreen
import com.example.myapplication.presentation.viewmodel.TodoViewModel

@Composable
fun NavGraph(viewModel: TodoViewModel) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "list") {

        composable("list") {
            TodoListScreen(
                viewModel = viewModel,
                onItemClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }

        composable("detail/{id}") { backStack ->
            val id = backStack.arguments?.getString("id")!!.toInt()
            val item = viewModel.todos.first { it.id == id }

            TodoDetailScreen(
                item = item,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
