package com.girish.todoapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.girish.todoapplication.data.TaskDao
import com.girish.todoapplication.model.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(private val dao: TaskDao) : ViewModel() {

    val taskList: StateFlow<List<Task>> = dao.getAllTasks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    var editingTask by mutableStateOf<Task?>(null)
        private set

    fun setEditMode(task: Task?) {
        editingTask = task
    }

    fun saveTask(title: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            dao.insertTask(Task(title = title))
        }
    }

    fun updateTaskTitle(task: Task, newTitle: String) {
        if (newTitle.isBlank()) return
        viewModelScope.launch {
            dao.updateTask(task.copy(title = newTitle))
        }
    }

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            dao.updateTask(task.copy(isCompleted = !task.isCompleted))
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            dao.deleteTask(task)
        }
    }
}
