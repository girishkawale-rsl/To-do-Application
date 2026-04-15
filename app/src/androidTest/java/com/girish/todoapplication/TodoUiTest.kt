package com.girish.todoapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class TodoUiTest {

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        hiltRule.inject()   // ✅ VERY IMPORTANT
    }

    @Test
    fun addTask_isDisplayedInList() {

        // 1. Click FAB
        composeTestRule.onNodeWithTag("fab_add_task").performClick()

        // 2. Enter text
        composeTestRule.onNodeWithTag("task_input")
            .performTextInput("Buy Groceries")

        // 3. Click Add button
        composeTestRule.onNodeWithTag("add_button").performClick()

        // 4. Verify task appears
        composeTestRule.onNodeWithText("Buy Groceries")
            .assertIsDisplayed()
    }
}