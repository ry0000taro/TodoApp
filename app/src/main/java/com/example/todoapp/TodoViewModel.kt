package com.example.todoapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.Todo
import com.example.todoapp.data.TodoDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodoViewModel(
    private val todoDao: TodoDao,
) : ViewModel() {
    val todos: StateFlow<List<Todo>> = todoDao.observeTodos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    fun addTodo(todo: Todo) {
        viewModelScope.launch {
            // ❗️ todoDao の insert を呼び出してみましょう
            //　完了
            todoDao.insert(todo)
        }
    }

    fun toggle(todo: Todo) {
        viewModelScope.launch {
            // ❗️ copy で isCompleted を反転させ、todoDao の update を呼び出してみましょう
            todoDao.update(todo.copy(isCompleted = !todo.isCompleted))
        }
    }
}

class TodoViewModelFactory(
    private val todoDao: TodoDao,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return TodoViewModel(todoDao) as T
    }
}