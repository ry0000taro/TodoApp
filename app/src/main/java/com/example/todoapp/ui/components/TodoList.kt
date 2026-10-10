package com.example.todoapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todoapp.data.Todo
import java.time.LocalDate

@Composable
fun TodoList(
    todos: List<Todo>,
    onToggle: (Todo) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        // ❗️ https://developer.android.com/develop/ui/compose/lists を参考に、コンテンツの上下左右に 8dp の余白(パディング)を追加しましょう
        // 完了
        contentPadding = PaddingValues(8.dp),
        // ❗️ https://developer.android.com/develop/ui/compose/lists を参考に、コンテンツに 8dp の間隔が空くようにしましょう
        // 完了
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(todos, key = { it.id }) { todo ->
            TodoCard(
                // ❗️ todo と onToggle を渡してみましょう
                // 完了
                todo = todo,
                onToggle = { onToggle(todo) }
            )
        }
    }
}

val sampleTodos = listOf(
    Todo(
        title = "大学のレポート",
        detail = "心理学のレポートを2000字で書く",
        dueDate = LocalDate.of(2026, 12, 31),
        isCompleted = false,
    ),
    Todo(
        title = "国語のレポート",
        detail = "国語のレポートを2000字で書く",
        dueDate = LocalDate.of(2026, 11, 30),
        isCompleted = false,
    ),
    Todo(
        title = "社会のレポート",
        detail = "社会のレポートを2000字で書く",
        dueDate = LocalDate.of(2026, 10, 29),
        isCompleted = false,
    ),
    Todo(
        title = "理科のレポート",
        detail = "理科のレポートを2000字で書く",
        dueDate = LocalDate.of(2026, 9, 28),
        isCompleted = false,
    ),
    Todo(
        title = "音楽のレポート",
        detail = "音楽のレポートを2000字で書く",
        dueDate = LocalDate.of(2026, 8, 27),
        isCompleted = true,
    ),

)

@Preview
@Composable
fun PreviewTodoList() {
    TodoList(
        todos = sampleTodos,
        onToggle = {true},
    )
}