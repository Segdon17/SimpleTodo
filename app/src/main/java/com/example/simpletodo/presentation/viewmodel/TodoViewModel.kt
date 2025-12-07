package com.example.simpletodo.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simpletodo.domain.model.TodoItem
import com.example.simpletodo.domain.usecase.GetTodosUseCase
import com.example.simpletodo.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class TodoScreenState {
    object Loading : TodoScreenState()
    data class Content(val todos: List<TodoItem>) : TodoScreenState()
}

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<TodoScreenState>(TodoScreenState.Loading)
    val state: StateFlow<TodoScreenState> = _state

    init {
        loadTodos()
    }

    fun loadTodos() {
        _state.value = TodoScreenState.Loading
        viewModelScope.launch {
            val todos = getTodosUseCase()
            _state.value = TodoScreenState.Content(todos)
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
            // reload after toggle (simple approach)
            val todos = getTodosUseCase()
            _state.value = TodoScreenState.Content(todos)
        }
    }

    fun findTodoById(id: Int): TodoItem? {
        val current = _state.value
        return if (current is TodoScreenState.Content) {
            current.todos.firstOrNull { it.id == id }
        } else null
    }
}
