package com.example.simpletodo.domain.usecase

import com.example.simpletodo.domain.repository.TodoRepository


class ToggleTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}
