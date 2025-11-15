package com.example.sberexamplefinassitant.domain.usecase

import com.example.sberexamplefinassitant.domain.model.AnalyticsData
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

class GetAnalyticsUseCaseTest {

    private lateinit var getAnalyticsUseCase: GetAnalyticsUseCase
    private val repository: MainRepository = mockk()

    @Before
    fun setUp() {
        getAnalyticsUseCase = GetAnalyticsUseCase(repository)
    }

    @Test
    fun `invoke should call repository and return success`() = runTest {
        val analytics = listOf(AnalyticsData("cat", 100.0, 1.0))
        val expectedResponse = Resource.Success(analytics)
        coEvery { repository.getAnalytics() } returns flowOf(expectedResponse)

        val result = getAnalyticsUseCase.invoke().first()

        assertEquals(expectedResponse, result)
    }
}
