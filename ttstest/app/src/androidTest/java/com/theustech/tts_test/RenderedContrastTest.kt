package com.theustech.tts_test

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RenderedContrastTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun loginError_shouldFailRenderedContrast() {
        composeRule
            .onNodeWithText("Entrar")
            .performClick()

        composeRule.waitForIdle()

        composeRule
            .onNodeWithTag("email_error", useUnmergedTree = true)
            .assertRenderedContrast(minRatio = 4.5)

        composeRule
            .onNodeWithTag("password_error", useUnmergedTree = true)
            .assertRenderedContrast(minRatio = 4.5)
    }
}