package com.example.sberexamplefinassitant.ui.screens

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.sberexamplefinassitant.ui.theme.SberExampleFinAssitantTheme
import com.example.sberexamplefinassitant.ui.viewmodel.ILoginViewModel
import com.example.sberexamplefinassitant.ui.viewmodel.LoginResult
import com.example.sberexamplefinassitant.ui.viewmodel.LoginState
import com.example.sberexamplefinassitant.util.Constants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private class FakeLoginViewModel : ILoginViewModel {
        private val _loginState = mutableStateOf(LoginState())
        override val loginState: State<LoginState> = _loginState

        private val _loginFlow = MutableStateFlow<LoginResult?>(null)
        override val loginFlow: StateFlow<LoginResult?> = _loginFlow

        var onLoginChangedCalledWith: String? = null
        var onPasswordChangedCalledWith: String? = null
        var performLoginCalled = false

        override fun onLoginChanged(value: String) {
            onLoginChangedCalledWith = value
            _loginState.value = _loginState.value.copy(login = value)
        }

        override fun onPasswordChanged(value: String) {
            onPasswordChangedCalledWith = value
            _loginState.value = _loginState.value.copy(password = value)
        }

        override fun performLogin() {
            performLoginCalled = true
        }

        fun setState(newState: LoginState) {
            _loginState.value = newState
        }
    }

    @Test
    fun loginScreen_displaysAllElements() {
        val fakeViewModel = FakeLoginViewModel()

        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                LoginScreen(viewModel = fakeViewModel, onLoginSuccess = { })
            }
        }

        composeTestRule.onNodeWithText(Constants.TITLE_LOGIN).assertIsDisplayed()
        composeTestRule.onNodeWithText(Constants.LOGIN_LABEL).assertIsDisplayed()
        composeTestRule.onNodeWithText(Constants.PASSWORD_LABEL).assertIsDisplayed()
        composeTestRule.onNodeWithText(Constants.LOGIN_BUTTON).assertIsDisplayed()
    }

    @Test
    fun loginScreen_interaction_callsViewModel() {
        val fakeViewModel = FakeLoginViewModel()

        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                LoginScreen(viewModel = fakeViewModel, onLoginSuccess = { })
            }
        }

        composeTestRule.onNodeWithText(Constants.LOGIN_LABEL).performTextInput("testuser")
        composeTestRule.onNodeWithText(Constants.PASSWORD_LABEL).performTextInput("password")

        composeTestRule.onNodeWithText(Constants.LOGIN_BUTTON).performClick()

        assertTrue(fakeViewModel.performLoginCalled)
    }

    @Test
    fun loginScreen_loadingState_showsLoading() {
        val fakeViewModel = FakeLoginViewModel()
        fakeViewModel.setState(LoginState(isLoading = true))

        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                LoginScreen(viewModel = fakeViewModel, onLoginSuccess = { })
            }
        }

        composeTestRule.onNodeWithText(Constants.LOGIN_BUTTON).assertDoesNotExist()
    }

    @Test
    fun loginScreen_errorState_showsError() {
        val fakeViewModel = FakeLoginViewModel()
        val errorMessage = "Неверный логин или пароль"
        fakeViewModel.setState(LoginState(error = errorMessage))

        composeTestRule.setContent {
            SberExampleFinAssitantTheme {
                LoginScreen(viewModel = fakeViewModel, onLoginSuccess = { })
            }
        }

        composeTestRule.onNodeWithText("🤔 $errorMessage").assertIsDisplayed()
    }
}
