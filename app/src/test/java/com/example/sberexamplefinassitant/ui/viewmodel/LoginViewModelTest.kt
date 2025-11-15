package com.example.sberexamplefinassitant.ui.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.sberexamplefinassitant.domain.model.LoginRequest
import com.example.sberexamplefinassitant.domain.model.LoginResponse
import com.example.sberexamplefinassitant.domain.usecase.LoginUseCase
import com.example.sberexamplefinassitant.domain.util.Resource
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class LoginViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var loginUseCase: LoginUseCase
    private lateinit var viewModel: LoginViewModel

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        loginUseCase = mockk()
        viewModel = LoginViewModel(loginUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `performLogin success`() = runTest {
        val loginRequest = LoginRequest("test", "123")
        coEvery { loginUseCase(loginRequest) } returns flowOf(Resource.Success(LoginResponse(true)))

        viewModel.onLoginChanged("test")
        viewModel.onPasswordChanged("123")
        viewModel.performLogin()

        testDispatcher.scheduler.advanceUntilIdle()

        assertFalse(viewModel.loginState.value.isLoading)
        assertNull(viewModel.loginState.value.error)
        assertEquals(LoginResult.Success, viewModel.loginFlow.value)
    }

    @Test
    fun `performLogin invalid credentials`() = runTest {
        val loginRequest = LoginRequest("test", "wrong")
        coEvery { loginUseCase(loginRequest) } returns flowOf(Resource.Success(LoginResponse(false)))

        viewModel.onLoginChanged("test")
        viewModel.onPasswordChanged("wrong")
        viewModel.performLogin()

        testDispatcher.scheduler.advanceUntilIdle()

        assertFalse(viewModel.loginState.value.isLoading)
        assertEquals("Неверный логин или пароль \uD83E\uDD37\u200D♂\uFE0F", viewModel.loginState.value.error)
    }

    @Test
    fun `performLogin loading state`() = runTest {
        val loginRequest = LoginRequest("test", "123")
        coEvery { loginUseCase(loginRequest) } returns flowOf(Resource.Loading())

        viewModel.onLoginChanged("test")
        viewModel.onPasswordChanged("123")
        viewModel.performLogin()

        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.loginState.value.isLoading)
        assertNull(viewModel.loginState.value.error)
    }

    @Test
    fun `performLogin error`() = runTest {
        val loginRequest = LoginRequest("test", "123")
        val errorMessage = "Network error"
        coEvery { loginUseCase(loginRequest) } returns flowOf(Resource.Error(errorMessage))

        viewModel.onLoginChanged("test")
        viewModel.onPasswordChanged("123")
        viewModel.performLogin()

        testDispatcher.scheduler.advanceUntilIdle()

        assertFalse(viewModel.loginState.value.isLoading)
        assertEquals(errorMessage, viewModel.loginState.value.error)
    }
}
