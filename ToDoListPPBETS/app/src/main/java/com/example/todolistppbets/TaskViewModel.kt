package com.example.todolistppbets

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel : ViewModel() {

    private val _currentSortType = MutableStateFlow(SortType.DEADLINE)
    val currentSortType: StateFlow<SortType> = _currentSortType.asStateFlow()

    // In-memory task list — does NOT persist when the app is closed
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    fun addTask(title: String, description: String, deadline: Long) {
        val newTask = Task(title = title, description = description, deadline = deadline)
        _tasks.value = sortList(_tasks.value + newTask, _currentSortType.value)
    }

    fun updateTask(id: String, title: String, description: String, deadline: Long) {
        _tasks.value = sortList(
            _tasks.value.map { task ->
                if (task.id == id) task.copy(title = title, description = description, deadline = deadline)
                else task
            },
            _currentSortType.value
        )
    }

    fun toggleTaskStatus(taskId: String) {
        _tasks.value = sortList(
            _tasks.value.map { task ->
                if (task.id == taskId) task.copy(isCompleted = !task.isCompleted)
                else task
            },
            _currentSortType.value
        )
    }

    fun deleteTask(taskId: String) {
        _tasks.value = _tasks.value.filter { it.id != taskId }
    }

    fun setSortType(sortType: SortType) {
        _currentSortType.value = sortType
        _tasks.value = sortList(_tasks.value, sortType)
    }

    private fun sortList(list: List<Task>, sortType: SortType): List<Task> {
        return when (sortType) {
            SortType.DEADLINE -> list.sortedWith(compareBy({ it.isCompleted }, { it.deadline }))
            SortType.STATUS -> list.sortedWith(compareBy({ it.isCompleted }, { it.title }))
        }
    }
}