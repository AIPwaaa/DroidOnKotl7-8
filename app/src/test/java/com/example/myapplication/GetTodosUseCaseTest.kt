package com.example.myapplication

import com.example.myapplication.domain.model.TodoItem
import com.example.myapplication.domain.repository.TodoRepository
import com.example.myapplication.domain.usecase.GetTodosUseCase
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class FakeTodoRepository : TodoRepository {
    private var todos = listOf(
        TodoItem(1, "A", "A", false),
        TodoItem(2, "B", "B", true),
        TodoItem(3, "C", "C", false)
    )

    override suspend fun getTodos() = todos
    override suspend fun toggleTodo(id: Int) {}

    @Test
    fun getTodos_returnsThreeItems() = runTest {
        val useCase = GetTodosUseCase(FakeTodoRepository())

        val result = useCase()

        assertEquals(3, result.size)
    }
}
