package com.example.todoapp.ui.components

import android.R.attr.onClick
import android.R.attr.tint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todoapp.data.Todo
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun TodoCard(
    todo: Todo,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dueDateText = todo.dueDate.format(
        DateTimeFormatter.ofPattern("M月d日(E)", Locale.JAPAN)
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2196F3)),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
    ) {
        Row(
            modifier = Modifier
                .height(150.dp)
                .padding(16.dp),
            // ❗️ https://developer.android.com/develop/ui/compose/layouts/basics?hl=ja#standard-layouts を読み、
            //    verticalAlignment を変更して、子の要素が上下中央揃えになるように変更しましょう
            // 完了
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            IconButton(
                // ❗️ チェックボタンが押されたときに実行する処理として、親から受け取った onToggle を呼び出しましょう
                //　完了
                onClick = onToggle,
            ) {
                Icon(
                    // ❗️ `todo.isCompleted` がtrueなら `Icons.Default.CheckCircle`, false なら`Icons.Default.RadioButtonUnchecked` を指定しましょう
                    // 完了
                    imageVector = if (todo.isCompleted) Icons.Default.CheckCircle
                    else {
                        Icons.Default.RadioButtonUnchecked
                    },
                    contentDescription = "完了切り替え",
                    tint = Color.White,

                )
            }


            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(
                    // ❗️ todo の title を表示しましょう
                    // 完了
                    text = todo.title,
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                )
                Text(
                    // ❗️ todo の detail を表示しましょう
                    // 完了
                    text = todo.detail,
                    color = Color.White.copy(alpha = 0.8f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    // ❗️ dueDateText を表示しましょう
                    //　完了
                    text = dueDateText,
                    color = Color.White.copy(alpha = 0.8f),
                )
            }
        }
    }
}

@Preview
@Composable
private fun TodoCardPreview() {
    TodoCard(
        todo = Todo(
            title = "テストタイトル",
            detail = "説明文",
            dueDate = LocalDate.now(),
        ),
        onToggle = {}
    )
}
