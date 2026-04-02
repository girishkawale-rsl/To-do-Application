package com.girish.todoapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.girish.todoapplication.data.AppDatabase
import com.girish.todoapplication.ui.theme.ToDoApplicationTheme
import com.girish.todoapplication.userinerface.TodoScreen
import com.girish.todoapplication.viewmodel.TaskViewModel
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        val viewModel = TaskViewModel() // In a real app, use 'viewModels()' delegate
//        setContent {
//            TodoScreen(viewModel = viewModel)
//        }
//    }
//}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Get the DAO instance
        val db = AppDatabase.getDatabase(applicationContext)
        val dao = db.taskDao()

        // 2. Pass the DAO to the ViewModel
        val viewModel = TaskViewModel(dao)

        setContent {
            TodoScreen(viewModel = viewModel)
        }
    }
}

