package com.example.myapplication.data.model

import com.example.myapplication.data.local.TodoJsonDataSource
import com.example.myapplication.domain.model.TodoItem
import com.example.myapplication.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var todos = emptyList<TodoItem>()

    override suspend fun getTodos(): List<TodoItem> {
        if (todos.isEmpty()) {
            todos = dataSource.getTodos().map {
                TodoItem(it.id, it.title, it.description, it.isCompleted)
            }
        }
        return todos
    }

    override suspend fun toggleTodo(id: Int) {
        todos = todos.map {
            if (it.id == id) it.copy(isCompleted = !it.isCompleted)
            else it
        }
    }
}
