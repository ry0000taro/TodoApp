package com.example.todoapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.util.UUID

@Entity
data class Todo(
    // ❗️ 文字列 id をパラメータに追加し、UUIDライブラリを使って自動生成した値をデフォルト引数として設定してみましょう。
    //　完了？？？
    val title: String,        // タスクのタイトル（例：「レポートを書く」）
    val detail: String,       // タスクの詳細（例：「心理学のレポート、2000字」）
    val dueDate: LocalDate,   // 期日（例：LocalDate.of(2025, 12, 30)）
    val isCompleted: Boolean = false, // チェック済みかどうか（true: 完了, false: 未完了）
    @PrimaryKey val id: String = UUID.randomUUID().toString()
)

val task = Todo(
    title = "レポートを書く",
    detail = "心理学のレポートを2000字で書く",
    dueDate = LocalDate.of(2026, 12, 31),
)
// 例：タスクを完了に変更（元のtaskは変更せず、完了状態だけを更新した新しいインスタンスを作成）
val completedTask = task.copy(
    // ❗️ 完了状態だけを true にしてみましょう
    // 完了
    isCompleted = true
)