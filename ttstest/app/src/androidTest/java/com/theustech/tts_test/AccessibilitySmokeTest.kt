package com.theustech.tts_test

import androidx.compose.ui.test.junit4.accessibility.enableAccessibilityChecks
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.tryPerformAccessibilityChecks
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.android.apps.common.testing.accessibility.framework.AccessibilityCheckResult.AccessibilityCheckResultType.WARNING
import com.google.android.apps.common.testing.accessibility.framework.integrations.espresso.AccessibilityValidator
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AccessibilitySmokeTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    private fun enableStrictAccessibilityChecks() {
        val validator = AccessibilityValidator()
            .setRunChecksFromRootView(true)
            .setThrowExceptionFor(WARNING)

        composeRule.enableAccessibilityChecks()
    }

    @Test
    fun loginScreen_shouldPassAccessibilityChecks() {
        enableStrictAccessibilityChecks()

        composeRule
            .onNodeWithText("Acessar conta")
            .assertExists()

        composeRule
            .onNodeWithText("E-mail")
            .assertExists()

        composeRule
            .onNodeWithText("Senha")
            .assertExists()

        composeRule
            .onNodeWithText("Entrar")
            .assertExists()

        composeRule
            .onRoot()
            .tryPerformAccessibilityChecks()
    }

    @Test
    fun loginErrorState_shouldFailAccessibilityChecks() {
        enableStrictAccessibilityChecks()

        composeRule
            .onNodeWithText("Entrar")
            .performClick()

        composeRule.waitForIdle()

        composeRule
            .onRoot()
            .tryPerformAccessibilityChecks()
    }
}