package com.example.sberexamplefinassitant.ui.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.sberexamplefinassitant.domain.model.AnalyticsData
import com.example.sberexamplefinassitant.domain.model.Category
import com.example.sberexamplefinassitant.domain.model.Transaction
import com.example.sberexamplefinassitant.domain.usecase.GetAnalyticsUseCase
import com.example.sberexamplefinassitant.domain.usecase.GetCategoriesUseCase
import com.example.sberexamplefinassitant.domain.usecase.GetTransactionsUseCase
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
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class MainViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var getTransactionsUseCase: GetTransactionsUseCase
    private lateinit var getCategoriesUseCase: GetCategoriesUseCase
    private lateinit var getAnalyticsUseCase: GetAnalyticsUseCase
    private lateinit var viewModel: MainViewModel

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        getTransactionsUseCase = mockk(relaxed = true)
        getCategoriesUseCase = mockk(relaxed = true)
        getAnalyticsUseCase = mockk(relaxed = true)
        viewModel = MainViewModel(getTransactionsUseCase, getCategoriesUseCase, getAnalyticsUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadData success`() = runTest {
        val transactions = listOf(Transaction("1", "2023-10-27", -5.0, "Coffee", "Coffee"))
        val categories = listOf(Category("1", "Food"))
        val analytics = listOf(AnalyticsData("cat", 100.0, 1.0))

        coEvery { getTransactionsUseCase() } returns flowOf(Resource.Success(transactions))
        coEvery { getCategoriesUseCase() } returns flowOf(Resource.Success(categories))
        coEvery { getAnalyticsUseCase() } returns flowOf(Resource.Success(analytics))

        viewModel.loadData()

        testDispatcher.scheduler.advanceUntilIdle()

        with(viewModel.state.value) {
            assertFalse(isLoading)
            assertEquals(transactions, this.transactions)
            assertEquals(categories, this.categories)
            assertEquals(analytics, this.analytics)
        }
    }

    @Test
    fun `loadData error`() = runTest {
        val errorMessage = "Network error"
        coEvery { getTransactionsUseCase() } returns flowOf(Resource.Error(errorMessage))
        coEvery { getCategoriesUseCase() } returns flowOf(Resource.Error(errorMessage))
        coEvery { getAnalyticsUseCase() } returns flowOf(Resource.Error(errorMessage))

        viewModel.loadData()

        testDispatcher.scheduler.advanceUntilIdle()

        with(viewModel.state.value) {
            assertFalse(isLoading)
            assertEquals(errorMessage, error)
        }
    }
}
