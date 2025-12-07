package com.example.simpletodo


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.simpletodo.data.local.TodoJsonDataSource
import com.example.simpletodo.data.repository.TodoRepositoryImpl
import com.example.simpletodo.domain.usecase.GetTodosUseCase
import com.example.simpletodo.domain.usecase.ToggleTodoUseCase
import com.example.simpletodo.navigation.AppNavGraph
import com.example.simpletodo.presentation.viewmodel.TodoViewModel
import com.example.simpletodo.ui.theme.SimpleTodoTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Dependency creation (simple Creator pattern)
        val dataSource = TodoJsonDataSource(applicationContext)
        val repository = TodoRepositoryImpl(dataSource)
        val getTodos = GetTodosUseCase(repository)
        val toggleTodo = ToggleTodoUseCase(repository)

        setContent {
            SimpleTodoTheme() { // optional theme wrapper or remove
                val vm: TodoViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
                    factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                        @Suppress("UNCHECKED_CAST")
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            return TodoViewModel(getTodos, toggleTodo) as T
                        }
                    }
                )
                AppNavGraph(viewModel = vm)
            }
        }
    }
}
