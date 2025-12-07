package com.example.simpletodo.domain.usecase

import com.example.simpletodo.domain.model.TodoItem
import com.example.simpletodo.domain.repository.TodoRepository


class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}
