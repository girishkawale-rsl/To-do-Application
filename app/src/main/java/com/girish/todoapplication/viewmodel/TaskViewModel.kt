package com.girish.todoapplication.viewmodel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.girish.todoapplication.data.TaskDao // Ensure this matches your package
import com.girish.todoapplication.model.Task    // Ensure this matches your package
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(private val dao: TaskDao) : ViewModel() {

    // 1. GET ALL TASKS (Automatically updates from Room)
    val taskList: StateFlow<List<Task>> = dao.getAllTasks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // 2. EDIT MODE STATE (null = Adding mode)
    var editingTask by mutableStateOf<Task?>(null)
        private set

    fun setEditMode(task: Task?) {
        editingTask = task
    }

    // 3. CREATE OR UPDATE (Combined Save logic)
    fun saveTask(title: String) {
        if (title.isBlank()) return

        viewModelScope.launch {
                dao.insertTask(Task(title = title))
        }
    }

    // 4. MARK COMPLETED / UNCOMPLETED
    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            dao.updateTask(task.copy(isCompleted = !task.isCompleted))
        }
    }

    // 5. DELETE TASK
    fun deleteTask(task: Task) {
        viewModelScope.launch {
            dao.deleteTask(task)
        }
    }
}


//package com.girish.todoapplication.viewmodel
//
//import androidx.compose.runtime.mutableStateListOf
//import androidx.lifecycle.ViewModel
//import com.girish.todoapplication.model.Task
//
//class TaskViewModel : ViewModel() {
//    // This list is "observable" by Compose
//    val taskList = mutableStateListOf<Task>()
//
//    fun addTask(title: String) {
//        if (title.isBlank()) return
//        val newId = if (taskList.isEmpty()) 1 else taskList.maxOf { it.id } + 1
//        taskList.add(Task(id = newId, title = title))
//    }
//
//    fun toggleTaskCompletion(task: Task) {
//        val index = taskList.indexOf(task)
//        if (index != -1) {
//            taskList[index] = task.copy(isCompleted = !task.isCompleted)
//        }
//    }
//
//    fun deleteTask(task: Task) {
//        taskList.remove(task)
//    }
//    fun updateTaskTitle(task: Task, newTitle: String) {
//        val index = taskList.indexOf(task)
//        if (index != -1 && newTitle.isNotBlank()) {
//            taskList[index] = task.copy(title = newTitle)
//        }
//    }
//
//}