package com.adrian.fitnessapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import com.adrian.fitnessapp.screens.WeightTrackingScreen
import com.adrian.fitnessapp.ui.theme.FitnessAPPTheme
import org.junit.Rule
import org.junit.Test

class WeightTrackingIntegrationTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun guardarPes_actualitzaIMC() {
        composeRule.setContent {
            FitnessAPPTheme {
                WeightTrackingScreen(70.0, 60.0, 170)
            }
        }

        composeRule.onNode(hasSetTextAction())
            .performTextReplacement("80")
        composeRule.onNodeWithText("Guardar pes")
            .performClick()
        composeRule.onNodeWithText("27.68 ")
            .assertIsDisplayed()
    }
}
