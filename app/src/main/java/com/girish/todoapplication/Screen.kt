package com.girish.todoapplication

sealed class Screen(val route: String) {
    object AllTaskScreen : Screen("all_tasks")
    object AddTaskScreen : Screen("add_task?taskId={taskId}") {
        fun passTaskId(taskId: Int? = null): String {
            return "add_task?taskId=$taskId"
        }
    }
}