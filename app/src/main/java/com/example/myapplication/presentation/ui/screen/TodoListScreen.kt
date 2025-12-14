package com.example.myapplication.presentation.ui.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import com.example.myapplication.presentation.ui.component.TodoItemRow
import com.example.myapplication.presentation.viewmodel.TodoViewModel
import androidx.compose.foundation.lazy.items

@Composable
fun TodoListScreen(
    viewModel: TodoViewModel,
    onItemClick: (Int) -> Unit
) {
    LazyColumn {
        items(viewModel.todos) { item ->
            TodoItemRow(
                item = item,
                onClick = { onItemClick(item.id) },
                onToggle = { viewModel.onToggle(item.id) }
            )
        }
    }
}
