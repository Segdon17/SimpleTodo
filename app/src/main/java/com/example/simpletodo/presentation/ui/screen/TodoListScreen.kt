package com.example.simpletodo.presentation.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.simpletodo.presentation.viewmodel.TodoScreenState
import com.example.simpletodo.presentation.viewmodel.TodoViewModel


@Composable
fun TodoListScreen(
    navController: NavController,
    viewModel: TodoViewModel
) {
    val state by viewModel.state.collectAsState()

    when (state) {
        is TodoScreenState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                androidx.compose.material3.CircularProgressIndicator()
            }
        }
        is TodoScreenState.Content -> {
            val todos = (state as TodoScreenState.Content).todos
            LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                items(todos) { todo ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { navController.navigate("detail/${todo.id}") }
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = todo.title, style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = todo.description, style = MaterialTheme.typography.bodyMedium)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Checkbox(
                            checked = todo.isCompleted,
                            onCheckedChange = { viewModel.toggleTodo(todo.id) }
                        )
                    }
                }
            }
        }
    }
}
