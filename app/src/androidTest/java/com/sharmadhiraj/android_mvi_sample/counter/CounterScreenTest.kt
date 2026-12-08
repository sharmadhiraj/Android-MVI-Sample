package com.sharmadhiraj.android_mvi_sample.counter

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class CounterScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun incrementThenResetUpdatesCount() {
        composeRule.setContent { CounterScreen() }
        composeRule.onNodeWithText("Increment").performClick()
        composeRule.onNodeWithText("Count: 1").assertExists()
        composeRule.onNodeWithText("Reset").performClick()
        composeRule.onNodeWithText("Count: 0").assertExists()
    }
}
