package com.example.todolistppbets

import java.util.UUID

data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String = "",
    val deadline: Long,
    val isCompleted: Boolean = false
)

enum class SortType {
    DEADLINE, STATUS
}