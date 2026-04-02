package com.girish.todoapplication.userinerface

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.girish.todoapplication.model.Task
import com.girish.todoapplication.viewmodel.TaskViewModel

@Composable
fun TodoScreen(viewModel: TaskViewModel) {
    // 1. Observe the StateFlow from Room
    // collectAsStateWithLifecycle() is the best practice for Android
    val taskList by viewModel.taskList.collectAsState(initial = emptyList())

    // This tracks what's currently typed in the top bar
    var textInput by remember { mutableStateOf("") }
    val editingTask = viewModel.editingTask

    // 2. Sync the top bar text whenever the 'editingTask' changes

    Column(modifier = Modifier.padding(16.dp).padding(top = 24.dp)) {
        // TOP INPUT AREA (Handles both Create and Update)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = textInput,
                onValueChange = { textInput = it },
                modifier = Modifier.weight(1f),
                label = { ("Add Task" ) }
            )
            Button(onClick = {
                viewModel.saveTask(textInput)
                textInput = "" // Clear after save
            }) {
                Text("Add")
            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        // LIST AREA
        LazyColumn {
            items(taskList, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onToggle = { viewModel.toggleTaskCompletion(task) },
                    onDelete = { viewModel.deleteTask(task) },
                    onEditClick = { viewModel.setEditMode(task) } // Pass task to top bar
                )
            }
        }
    }
}


@Composable
fun TaskItem(
    task: Task,
    onToggle: () -> Unit,
    onDelete: () -> Unit,
    onEditClick: () -> Unit // New callback for the new title
) {
    var isEditing by remember { mutableStateOf(false) }
    var editedTitle by remember { mutableStateOf(task.title) }

    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Checkbox(checked = task.isCompleted, onCheckedChange = { onToggle() })

        if (isEditing) {
            TextField(
                value = editedTitle,
                onValueChange = { editedTitle = it },
                modifier = Modifier.weight(1f),
                trailingIcon = {
                    IconButton(onClick = {
                        onEditClick()
                        isEditing = false
                    }) {
                        Icon(Icons.Default.Check, contentDescription = "Save")
                    }
                }
            )
        } else {
            // View Mode: Show Text
            Text(
                text = task.title,
                modifier = Modifier.weight(1f),
                style = if (task.isCompleted) TextStyle(textDecoration = TextDecoration.LineThrough) else TextStyle.Default
            )
            if(!task.isCompleted){
                IconButton(onClick = { isEditing = true }) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                }
            }
        }

        IconButton(onClick = onDelete) {
            Icon(Icons.Default.Delete, contentDescription = "Delete")
        }
    }
}