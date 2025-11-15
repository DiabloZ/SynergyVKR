package com.example.sberexamplefinassitant.domain.usecase

import com.example.sberexamplefinassitant.domain.model.LoginRequest
import com.example.sberexamplefinassitant.domain.model.LoginResponse
import com.example.sberexamplefinassitant.domain.repository.MainRepository
import com.example.sberexamplefinassitant.domain.util.Resource
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LoginUseCaseTest {

    private lateinit var loginUseCase: LoginUseCase
    private val repository: MainRepository = mockk()

    @Before
    fun setUp() {
        loginUseCase = LoginUseCase(repository)
    }

    @Test
    fun `invoke should call repository and return success`() = runTest {
        val loginRequest = LoginRequest("user", "pass")
        val expectedResponse = Resource.Success(LoginResponse(true))
        coEvery { repository.login(loginRequest) } returns flowOf(expectedResponse)

        val result = loginUseCase.invoke(loginRequest).first()

        assertEquals(expectedResponse, result)
    }
}
