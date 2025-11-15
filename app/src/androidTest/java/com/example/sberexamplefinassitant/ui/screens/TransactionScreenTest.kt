package com.example.sberexamplefinassitant.ui.screens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.sberexamplefinassitant.domain.model.Transaction
import com.example.sberexamplefinassitant.ui.theme.SberExampleFinAssitantTheme
import com.example.sberexamplefinassitant.util.Constants
import org.junit.Rule
import org.junit.Test

class TransactionScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun transactionScreen_displaysTransactions() {
        val transactions = listOf(
            Transaction("1", "2023-10-27", -5.0, "Coffee", "Coffee"),
            Transaction("2", "2023-10-25", 1000.0, "Salary", "Salary")
        )

        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                TransactionScreen(transactions = transactions, color = Color.White)
            }
        }

        composeTestRule.onNodeWithText(Constants.TITLE_TRANSACTIONS).assertIsDisplayed()
        composeTestRule.onNodeWithText("Coffee").assertIsDisplayed()
        composeTestRule.onNodeWithText("Salary").assertIsDisplayed()
    }

    @Test
    fun transactionScreen_displaysEmptyMessage_whenNoTransactions() {
        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                TransactionScreen(transactions = emptyList(), color = Color.White)
            }
        }

        composeTestRule.onNodeWithText(Constants.TITLE_TRANSACTIONS).assertIsDisplayed()
        composeTestRule.onNodeWithText("Список транзакций пуст").assertIsDisplayed()
    }
}
