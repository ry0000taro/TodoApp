package com.example.todoapp.ui

import android.R.attr.enabled
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.todoapp.data.Todo
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.todoapp.ui.components.DatePickerFieldToModal
import com.example.todoapp.ui.components.convertMillisToLocalDate


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTodoScreen(
    onBack: () -> Unit,
    onSave: (Todo) -> Unit,
) {
    Scaffold(
        topBar = {
            // ❗️ 「新しいタスクを追加」というテキストをタイトルバーに表示するために、TopAppBar を使用してみましょう
            //　完了
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.primary,
                    ),
                    title = {
                        Text("新しいタスクを追加")
                    },
                    navigationIcon = {
                        IconButton(onClick = { /* do something */ }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Localized description"
                            )
                        }
                    },
                )

            // ❗️ https://developer.android.com/develop/ui/compose/components/app-bars を参考に、 `navigationIcon` を利用して、前の画面に戻る矢印ボタンを作成してみましょう
            // 　完了
        }
    ) { innerPadding ->
        AddTodoScreenContent(
            onSave = onSave,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
        )
    }
}

@Composable
fun AddTodoScreenContent(
    onSave: (Todo) -> Unit,
    modifier: Modifier = Modifier,
) {
    // 入力された値を保持する State
    var title by rememberSaveable { mutableStateOf("") }
    var detail by rememberSaveable { mutableStateOf("") }
    var dueDateMillis by rememberSaveable { mutableStateOf<Long?>(null) }

    // 全ての項目が入力されたことを表す Boolean
    val isValid = title.isNotBlank() && detail.isNotBlank() && dueDateMillis != null

    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // タスクのタイトル入力
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("タスクのタイトル") },
            // ❗️ placeholder で「20文字以内で入力してください」と表示しましょう
            //　完了
            placeholder = { Text("20文字以内で入力してください") },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(16.dp))

        // タスクの詳細入力
        // ❗️ タイトルの `OutlinedTextField` と同じように、詳細入力フィールドを実装してみましょう(ただ、以下のコメントの部分で仕様が異なります)
        // 完了
        /**
         *  1. ラベルとヒントテキストの文言
         *      - タイトル: "タスクの詳細"
         *      - placeholder: "入力してください"
         *  2. 最小3行・最大3行表示にすることで、TextFieldの高さを固定する
         */

        OutlinedTextField(
            value = detail,
            onValueChange = { detail = it },
            label = { Text("タスクの詳細") },
            placeholder = { Text("入力してください") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            maxLines = 3
        )
        Spacer(modifier = Modifier.height(16.dp))

        // 期日選択
        DatePickerFieldToModal(
            selectedDate = dueDateMillis,
            onDateSelected = { dueDateMillis = it },
        )
        Spacer(modifier = Modifier.height(24.dp))
        // 追加ボタン
        Button(
            onClick = {
                val selectedDueDateMillis = dueDateMillis ?: return@Button
                val newTodo = Todo(
                    title = title,
                    detail = detail,
                    dueDate = convertMillisToLocalDate(selectedDueDateMillis),
                )
                // ❗️ 作成した Todo データを `onSave` で呼び出し元へ渡しましょう
                //完了
                onSave(newTodo)
            },
            // ❗️ 入力が揃ったときだけ押せるようにしましょう
            //　完了

            enabled = isValid

        ) {
            Text("タスクを追加")
        }
    }

}

@Preview
@Composable
fun PreviewAddTodoScreen() {
    AddTodoScreen(
        onBack = {},
        onSave = {},
    )
}


