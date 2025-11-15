package com.example.sberexamplefinassitant.domain.usecase

import com.example.sberexamplefinassitant.domain.model.Transaction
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

class GetTransactionsUseCaseTest {

    private lateinit var getTransactionsUseCase: GetTransactionsUseCase
    private val repository: MainRepository = mockk()

    @Before
    fun setUp() {
        getTransactionsUseCase = GetTransactionsUseCase(repository)
    }

    @Test
    fun `invoke should call repository and return success`() = runTest {
        val transactions = listOf(Transaction("1", "2023-10-27", -5.0, "Coffee", "Coffee"))
        val expectedResponse = Resource.Success(transactions)
        coEvery { repository.getTransactions() } returns flowOf(expectedResponse)

        val result = getTransactionsUseCase.invoke().first()

        assertEquals(expectedResponse, result)
    }
}
