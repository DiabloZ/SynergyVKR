package com.example.sberexamplefinassitant.domain.usecase

import com.example.sberexamplefinassitant.domain.model.Category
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

class GetCategoriesUseCaseTest {

    private lateinit var getCategoriesUseCase: GetCategoriesUseCase
    private val repository: MainRepository = mockk()

    @Before
    fun setUp() {
        getCategoriesUseCase = GetCategoriesUseCase(repository)
    }

    @Test
    fun `invoke should call repository and return success`() = runTest {
        val categories = listOf(Category("1", "Food"))
        val expectedResponse = Resource.Success(categories)
        coEvery { repository.getCategories() } returns flowOf(expectedResponse)

        val result = getCategoriesUseCase.invoke().first()

        assertEquals(expectedResponse, result)
    }
}
