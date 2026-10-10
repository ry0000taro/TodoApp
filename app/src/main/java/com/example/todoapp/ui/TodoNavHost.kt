package com.example.todoapp.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todoapp.viewmodel.TodoViewModel

@Composable
fun TodoNavHost(
    viewModel: TodoViewModel,
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            val todos by viewModel.todos.collectAsStateWithLifecycle()
            TodoListScreen(
                // ❗️ todos がリストに反映されるように実装してみましょう
                todos = todos,
                onAddClick = {
                    navController.navigate("add")
                },
                // ❗️ onToggle が呼ばれたときの処理を実装してみましょう
                onToggle = { todo ->
                    // ❗️ 受け取った Todo の完了状態を切り替える処理を実装してみましょう
                    viewModel.toggle(todo)
                },
            )
        }
        composable("add") {
            AddTodoScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSave = { todo ->
                    // ❗️ 作成した Todo を保存する処理を実装してみましょう
                    viewModel.addTodo(todo)
                    navController.popBackStack()
                },
            )
        }
    }
}