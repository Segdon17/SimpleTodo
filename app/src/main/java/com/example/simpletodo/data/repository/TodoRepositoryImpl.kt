package com.example.simpletodo.data.repository


import com.example.simpletodo.data.local.TodoJsonDataSource
import com.example.simpletodo.domain.model.TodoItem
import com.example.simpletodo.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    // Keep an in-memory mutable list for local toggling (stubbed persistence)
    private var cachedTodos: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = withContext(Dispatchers.IO) {
        if (cachedTodos == null) {
            val dtos = dataSource.getTodos()
            cachedTodos = dtos.map { dto ->
                TodoItem(dto.id, dto.title, dto.description, dto.isCompleted)
            }.toMutableList()
        }
        // Return a copy to avoid external mutation
        cachedTodos!!.map { it.copy() }
    }

    override suspend fun toggleTodo(id: Int) = withContext(Dispatchers.IO) {
        val list = cachedTodos ?: getTodos().toMutableList().also { cachedTodos = it }
        val index = list.indexOfFirst { it.id == id }
        if (index >= 0) {
            val item = list[index]
            list[index] = item.copy(isCompleted = !item.isCompleted)
            // cachedTodos updated already by reference
        }
    }
}
