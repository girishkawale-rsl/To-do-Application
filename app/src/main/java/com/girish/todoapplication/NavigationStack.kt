package com.girish.todoapplication

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.girish.todoapplication.userinerface.AddTaskScreen
import com.girish.todoapplication.userinerface.AllTaskScreen
import com.girish.todoapplication.viewmodel.TaskViewModel

@Composable
fun NavigationStack() {
    val navController = rememberNavController()
    val sharedViewModel: TaskViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = Screen.AllTaskScreen.route) {
        composable(route = Screen.AllTaskScreen.route) {
            AllTaskScreen(
                viewModel = sharedViewModel,
                onAddTaskClick = {
                    sharedViewModel.setEditMode(null)
                    navController.navigate(Screen.AddTaskScreen.route)
                },
                onEditTaskClick = { task ->
                    sharedViewModel.setEditMode(task)
                    navController.navigate(Screen.AddTaskScreen.route)
                }
            )
        }
        composable(route = Screen.AddTaskScreen.route) {
            AddTaskScreen(
                viewModel = sharedViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
