package com.girish.todoapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import org.junit.Rule
import org.junit.Test

class TodoUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun addTask_isDisplayedInList() {
        val taskTitle = "Buy Groceries"

        composeTestRule.onNodeWithTag("task_input")
            .performTextInput(taskTitle)

        composeTestRule.onNodeWithTag("add_button").performClick()

        composeTestRule.onNodeWithText(taskTitle)
            .assertIsDisplayed()
    }

    @Test
    fun deleteTask_removesFromList() {
        val taskTitle = "Task to Delete"

        composeTestRule.onNodeWithTag("task_input").performTextInput(taskTitle)
        composeTestRule.onNodeWithTag("add_button").performClick()

        composeTestRule.onNodeWithText(taskTitle).assertIsDisplayed()

        composeTestRule.onNodeWithTag("delete_button_$taskTitle").performClick()

        composeTestRule.onNodeWithText(taskTitle).assertDoesNotExist()
    }

    @Test
    fun editTask_updatesTitle() {
        val oldTitle = "Initial Task"
        val newTitle = "Updated Task"

        composeTestRule.onNodeWithTag("task_input").performTextInput(oldTitle)
        composeTestRule.onNodeWithTag("add_button").performClick()

        composeTestRule.onNodeWithTag("edit_button_$oldTitle").performClick()

        composeTestRule.onNodeWithTag("edit_input_$oldTitle").performTextReplacement(newTitle)

        composeTestRule.onNodeWithTag("save_button_$oldTitle").performClick()

        composeTestRule.onNodeWithText(newTitle).assertIsDisplayed()
        composeTestRule.onNodeWithText(oldTitle).assertDoesNotExist()
    }

    @Test
    fun toggleTaskCompletion_updatesUI() {
        val taskTitle = "Incomplete Task"

        composeTestRule.onNodeWithTag("task_input").performTextInput(taskTitle)
        composeTestRule.onNodeWithTag("add_button").performClick()

        composeTestRule.onNodeWithTag("checkbox_$taskTitle").performClick()

        composeTestRule.onNodeWithTag("edit_button_$taskTitle").assertDoesNotExist()
    }
}
