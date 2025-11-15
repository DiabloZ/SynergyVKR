package com.example.sberexamplefinassitant.ui.screens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.sberexamplefinassitant.domain.model.AnalyticsData
import com.example.sberexamplefinassitant.ui.theme.SberExampleFinAssitantTheme
import com.example.sberexamplefinassitant.util.Constants
import org.junit.Rule
import org.junit.Test

class AnalyticsScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun analyticsScreen_displaysAnalyticsData() {
        val analytics = listOf(
            AnalyticsData("Food", 300.0, 0.3),
            AnalyticsData("Transport", 200.0, 0.2)
        )

        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                AnalyticsScreen(analytics = analytics, color = Color.White)
            }
        }

        composeTestRule.onNodeWithText(Constants.TITLE_ANALYTICS).assertIsDisplayed()
        composeTestRule.onNodeWithText("Food: 300.0 ${Constants.CURRENCY_SYMBOL} (30.0%)").assertIsDisplayed()
        composeTestRule.onNodeWithText("Transport: 200.0 ${Constants.CURRENCY_SYMBOL} (20.0%)").assertIsDisplayed()
    }

    @Test
    fun analyticsScreen_displaysEmptyMessage_whenNoAnalytics() {
        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                AnalyticsScreen(analytics = emptyList(), color = Color.White)
            }
        }

        composeTestRule.onNodeWithText(Constants.TITLE_ANALYTICS).assertIsDisplayed()
        composeTestRule.onNodeWithText("Данные для аналитики отсутствуют").assertIsDisplayed()
    }
}
