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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.girish.todoapplication.model.Task
import com.girish.todoapplication.viewmodel.TaskViewModel

@Composable
fun TodoScreen(viewModel: TaskViewModel) {
    val taskList by viewModel.taskList.collectAsState(initial = emptyList())
    var textInput by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp).padding(top = 24.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = textInput,
                onValueChange = { textInput = it },
                modifier = Modifier.weight(1f).testTag("task_input"),
                label = { Text("Add Task") }
            )
            Button(
                onClick = {
                    if (textInput.isNotBlank()) {
                        viewModel.saveTask(textInput)
                        textInput = ""
                    }
                },
                modifier = Modifier.testTag("add_button")
            ) {
                Text("Add")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.testTag("task_list")) {
            items(taskList, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onToggle = { viewModel.toggleTaskCompletion(task) },
                    onDelete = { viewModel.deleteTask(task) },
                    onUpdate = { newTitle -> viewModel.updateTaskTitle(task, newTitle) }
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
    onUpdate: (String) -> Unit
) {
    var isEditing by remember { mutableStateOf(false) }
    var editedTitle by remember { mutableStateOf(task.title) }

    Row(
        verticalAlignment = Alignment.CenterVertically, 
        modifier = Modifier.fillMaxWidth().testTag("task_item_${task.title}")
    ) {
        Checkbox(
            checked = task.isCompleted, 
            onCheckedChange = { onToggle() },
            modifier = Modifier.testTag("checkbox_${task.title}")
        )

        if (isEditing) {
            TextField(
                value = editedTitle,
                onValueChange = { editedTitle = it },
                modifier = Modifier.weight(1f).testTag("edit_input_${task.title}"),
                trailingIcon = {
                    IconButton(
                        onClick = {
                            onUpdate(editedTitle)
                            isEditing = false
                        },
                        modifier = Modifier.testTag("save_button_${task.title}")
                    ) {
                        Icon(Icons.Default.Check, contentDescription = "Save")
                    }
                }
            )
        } else {
            Text(
                text = task.title,
                modifier = Modifier.weight(1f),
                style = if (task.isCompleted) TextStyle(textDecoration = TextDecoration.LineThrough) else TextStyle.Default
            )
            if(!task.isCompleted){
                IconButton(
                    onClick = { isEditing = true },
                    modifier = Modifier.testTag("edit_button_${task.title}")
                ) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                }
            }
        }

        IconButton(
            onClick = onDelete,
            modifier = Modifier.testTag("delete_button_${task.title}")
        ) {
            Icon(Icons.Default.Delete, contentDescription = "Delete")
        }
    }
}
