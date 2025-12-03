package com.example.pr15

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.*
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun addWaterButton_increasesWaterCount() {
        composeTestRule.setContent {
            WaterTracker()
        }

        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("250 мл").assertIsDisplayed()
    }

    @Test
    fun endDayButton_resetsWaterCountAndUpdatesConsecutiveDays() {
        composeTestRule.setContent {
            WaterTracker()
        }

        repeat(6) { composeTestRule.onNodeWithText("+250 мл").performClick() }
        composeTestRule.onNodeWithText("1500 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("Дней подряд ≥1500 мл: 1").assertIsDisplayed()
    }

    @Test
    fun consecutiveDays_resetsIfLessThan1500() {
        composeTestRule.setContent {
            WaterTracker()
        }
        repeat(4) { composeTestRule.onNodeWithText("+250 мл").performClick() }
        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("Дней подряд ≥1500 мл: 0").assertIsDisplayed()
    }
}
