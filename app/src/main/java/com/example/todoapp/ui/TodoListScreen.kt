package com.example.todoapp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.todoapp.data.Todo
import com.example.todoapp.ui.components.TodoList
import com.example.todoapp.ui.components.sampleTodos

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoListScreen(
    todos: List<Todo>,
    onAddClick: () -> Unit,
    onToggle: (Todo) -> Unit,
) {
// ❗️ https://developer.android.com/develop/ui/compose/components/scaffold?hl=ja を参考に、`Scaffold` に `FloatingActionButton` を追加してみましょう
//    FloatingActionButton の onClick は `{ }` のみで問題ないです
    //　完了

    // ❗️ 未完了の Todo だけを抽出した visibleTodos を作ってみましょう
    //完了

    val visibleTodos = todos.filter { !it.isCompleted == true }

    Scaffold(
        topBar = { TopAppBar(title = { Text("TODOリスト") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { innerPadding ->

        TodoList(
            modifier = Modifier.padding(innerPadding),
            todos = visibleTodos,
            onToggle = onToggle,
        )
    }

}
