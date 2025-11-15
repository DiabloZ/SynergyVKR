package com.example.sberexamplefinassitant.data.repository

import com.example.sberexamplefinassitant.data.network.ApiService
import com.example.sberexamplefinassitant.data.network.dto.AnalyticsDataDto
import com.example.sberexamplefinassitant.data.network.dto.CategoryDto
import com.example.sberexamplefinassitant.data.network.dto.LoginRequestDto
import com.example.sberexamplefinassitant.data.network.dto.LoginResponseDto
import com.example.sberexamplefinassitant.data.network.dto.TransactionDto
import com.example.sberexamplefinassitant.domain.model.LoginRequest
import com.example.sberexamplefinassitant.domain.util.Resource
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class MainRepositoryImplTest {

    private lateinit var repository: MainRepositoryImpl
    private val apiService: ApiService = mockk()

    @Before
    fun setUp() {
        repository = MainRepositoryImpl(apiService)
    }

    @Test
    fun `login success should emit Loading and then Success`() = runTest {
        val loginRequest = LoginRequest("user", "pass")
        val requestDto = LoginRequestDto("user", "pass")
        val responseDto = LoginResponseDto(true)

        coEvery { apiService.login(requestDto) } returns responseDto

        val emissions = repository.login(loginRequest).toList()

        assertEquals(2, emissions.size)
        assertTrue(emissions[0] is Resource.Loading)
        assertTrue(emissions[1] is Resource.Success)
        assertEquals(true, (emissions[1] as Resource.Success).data?.success)
    }

    @Test
    fun `login http exception should emit Loading and then Error`() = runTest {
        val loginRequest = LoginRequest("user", "pass")
        val requestDto = LoginRequestDto("user", "pass")
        val exception = HttpException(Response.error<Any>(401, mockk(relaxed = true)))

        coEvery { apiService.login(requestDto) } throws exception

        val emissions = repository.login(loginRequest).toList()

        assertEquals(2, emissions.size)
        assertTrue(emissions[0] is Resource.Loading)
        assertTrue(emissions[1] is Resource.Error)
        assertEquals("Invalid login or password", (emissions[1] as Resource.Error).message)
    }

    @Test
    fun `login io exception should emit Loading and then Error`() = runTest {
        val loginRequest = LoginRequest("user", "pass")
        val requestDto = LoginRequestDto("user", "pass")
        val exception = IOException("Network error")

        coEvery { apiService.login(requestDto) } throws exception

        val emissions = repository.login(loginRequest).toList()

        assertEquals(2, emissions.size)
        assertTrue(emissions[0] is Resource.Loading)
        assertTrue(emissions[1] is Resource.Error)
        assertEquals("Couldn't reach server, check your internet connection.", (emissions[1] as Resource.Error).message)
    }

    @Test
    fun `getTransactions success should emit Loading and then Success with correct data`() = runTest {
        val transactionDtos = listOf(TransactionDto(id = "1", description = "Coffee", date = "2023-10-27", amount = -4.5, category = "Food"))
        coEvery { apiService.getTransactions() } returns transactionDtos

        val emissions = repository.getTransactions().toList()

        assertEquals(2, emissions.size)
        assertTrue(emissions[0] is Resource.Loading)
        val success = emissions[1] as Resource.Success
        assertEquals(1, success.data?.size)
        assertEquals("Coffee", success.data?.first()?.description)
        assertEquals(-4.5, success.data?.first()?.amount)
    }

    @Test
    fun `getTransactions http exception should emit Loading and then Error`() = runTest {
        val exception = HttpException(Response.error<Any>(500, mockk(relaxed = true)))
        coEvery { apiService.getTransactions() } throws exception

        val emissions = repository.getTransactions().toList()

        assertEquals(2, emissions.size)
        assertTrue(emissions[0] is Resource.Loading)
        assertTrue(emissions[1] is Resource.Error)
        assertEquals("Oops, something went wrong!", (emissions[1] as Resource.Error).message)
    }

    @Test
    fun `getTransactions io exception should emit Loading and then Error`() = runTest {
        val exception = IOException("Network error")
        coEvery { apiService.getTransactions() } throws exception

        val emissions = repository.getTransactions().toList()

        assertEquals(2, emissions.size)
        assertTrue(emissions[0] is Resource.Loading)
        assertTrue(emissions[1] is Resource.Error)
        assertEquals("Couldn't reach server, check your internet connection.", (emissions[1] as Resource.Error).message)
    }

    @Test
    fun `getCategories success should emit Loading and then Success with correct data`() = runTest {
        val categoryDtos = listOf(CategoryDto(id = "1", name = "Groceries"))
        coEvery { apiService.getCategories() } returns categoryDtos

        val emissions = repository.getCategories().toList()

        assertEquals(2, emissions.size)
        assertTrue(emissions[0] is Resource.Loading)
        val success = emissions[1] as Resource.Success
        assertEquals(1, success.data?.size)
        assertEquals("Groceries", success.data?.first()?.name)
    }

    @Test
    fun `getAnalytics success should emit Loading and then Success with correct data`() = runTest {
        val analyticsDtos = listOf(AnalyticsDataDto("Transport", 150.0, 0.25))
        coEvery { apiService.getAnalytics() } returns analyticsDtos

        val emissions = repository.getAnalytics().toList()

        assertEquals(2, emissions.size)
        assertTrue(emissions[0] is Resource.Loading)
        val success = emissions[1] as Resource.Success
        assertEquals(1, success.data?.size)
        assertEquals("Transport", success.data?.first()?.category)
        assertEquals(150.0, success.data?.first()?.amount)
    }
}
