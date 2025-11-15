package com.example.sberexamplefinassitant.ui.screens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.sberexamplefinassitant.ui.theme.SberExampleFinAssitantTheme
import com.example.sberexamplefinassitant.util.Constants
import org.junit.Rule
import org.junit.Test

class UpcomingTransactionsScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun upcomingTransactionsScreen_displaysAllElements() {
        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                UpcomingTransactionsScreen(color = Color.White)
            }
        }

        composeTestRule.onNodeWithText(Constants.TITLE_UPCOMING).assertIsDisplayed()
        composeTestRule.onNodeWithText(Constants.MORTGAGE).assertIsDisplayed()
        composeTestRule.onNodeWithText(Constants.CREDIT).assertIsDisplayed()
        composeTestRule.onNodeWithText(Constants.RECOMMENDATION_TEXT).assertIsDisplayed()
    }
}
