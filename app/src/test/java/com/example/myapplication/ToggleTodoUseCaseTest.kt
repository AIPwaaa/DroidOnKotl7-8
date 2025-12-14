package com.example.myapplication

import com.example.myapplication.domain.model.TodoItem
import com.example.myapplication.domain.repository.TodoRepository
import com.example.myapplication.domain.usecase.ToggleTodoUseCase
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class ToggleTodoUseCaseTest {
    @Test
    fun toggleTodo_changesIsCompleted() = runTest {
        val repo = object : TodoRepository {
            private var todos = listOf(
                TodoItem(1, "A", "A", false)
            )

            override suspend fun getTodos() = todos

            override suspend fun toggleTodo(id: Int) {
                todos = todos.map {
                    if (it.id == id) it.copy(isCompleted = !it.isCompleted)
                    else it
                }
            }
        }

        val toggleUseCase = ToggleTodoUseCase(repo)

        toggleUseCase(2)
        val updated = repo.getTodos().first()

        assertTrue(updated.isCompleted)
    }
}