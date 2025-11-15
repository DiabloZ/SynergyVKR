package com.example.sberexamplefinassitant

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.sberexamplefinassitant.ui.FinancialState
import com.example.sberexamplefinassitant.ui.theme.SberExampleFinAssitantTheme
import com.example.sberexamplefinassitant.ui.viewmodel.IMainViewModel
import com.example.sberexamplefinassitant.util.Constants
import org.junit.Rule
import org.junit.Test

class MainActivityTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private class FakeMainViewModel : IMainViewModel {
        private val _state = mutableStateOf(FinancialState())
        override val state: State<FinancialState> = _state

        var loadDataCalled = false

        override fun loadData() {
            loadDataCalled = true
        }

        fun setState(newState: FinancialState) {
            _state.value = newState
        }
    }

    @Test
    fun tabbedScreen_initialState_displaysTransactionsScreen() {
        // Arrange
        val fakeViewModel = FakeMainViewModel()

        // Act
        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                TabbedScreen(viewModel = fakeViewModel)
            }
        }

        // Assert
        composeTestRule.onNodeWithText(Constants.TAB_TRANSACTIONS).assertIsDisplayed()
    }

    @Test
    fun tabbedScreen_clickOnAnalyticsTab_displaysAnalyticsScreen() {
        // Arrange
        val fakeViewModel = FakeMainViewModel()

        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                TabbedScreen(viewModel = fakeViewModel)
            }
        }

        // Act
        composeTestRule.onNodeWithText(Constants.TAB_ANALYTICS).performClick()

        // Assert
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Аналитика").assertIsDisplayed()
    }

    @Test
    fun tabbedScreen_loadingState_displaysLoadingIndicator() {
        // Arrange
        val fakeViewModel = FakeMainViewModel()
        fakeViewModel.setState(FinancialState(isLoading = true, transactions = emptyList()))

        // Act
        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                TabbedScreen(viewModel = fakeViewModel)
            }
        }

        // Assert
        composeTestRule.onNodeWithTag("loading_indicator").assertIsDisplayed()
        composeTestRule.onNodeWithText(Constants.TAB_TRANSACTIONS).assertIsDisplayed()
    }

    @Test
    fun tabbedScreen_errorState_displaysErrorMessage() {
        // Arrange
        val errorMessage = "Ошибка сети"
        val fakeViewModel = FakeMainViewModel()
        fakeViewModel.setState(FinancialState(error = errorMessage))

        // Act
        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                TabbedScreen(viewModel = fakeViewModel)
            }
        }

        // Assert
        composeTestRule.onNodeWithText("${Constants.NETWORK_ERROR_PREFIX}$errorMessage").assertIsDisplayed()
    }
}
