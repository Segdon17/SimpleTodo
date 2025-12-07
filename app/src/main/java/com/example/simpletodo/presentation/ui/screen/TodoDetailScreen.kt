package com.example.simpletodo.presentation.ui.screen


import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.simpletodo.presentation.viewmodel.TodoViewModel

@Composable
fun TodoDetailScreen(
    navController: NavController,
    todoId: Int,
    viewModel: TodoViewModel
) {
    val todo = viewModel.findTodoById(todoId)
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        if (todo == null) {
            Text("Todo not found")
        } else {
            Text(text = todo.title, style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = todo.description, style = androidx.compose.material3.MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Completed: ${todo.isCompleted}")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.popBackStack() }) {
                Text("Back")
            }
        }
    }
}
