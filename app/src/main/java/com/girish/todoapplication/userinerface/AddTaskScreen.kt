package com.girish.todoapplication.userinerface

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.girish.todoapplication.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(
    viewModel: TaskViewModel,
    onBack: () -> Unit
) {
    var textInput by remember { mutableStateOf("") }
    val editingTask = viewModel.editingTask

    LaunchedEffect(editingTask) {
        textInput = editingTask?.title ?: ""
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (editingTask != null) "Edit Task" else "Add Task") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = textInput,
                    onValueChange = { textInput = it },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("task_input"),
                    placeholder = { Text("Enter task...") },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )

                Button(
                    modifier = Modifier.testTag("add_button"),
                    onClick = {
                        if (textInput.isNotBlank()) {
                            viewModel.saveTask(textInput.trim())
                            textInput = ""
                            onBack()
                        }
                    }
                ) {
                    Text(if (editingTask != null) "Update" else "Add")
                }
            }
        }
    }
}
