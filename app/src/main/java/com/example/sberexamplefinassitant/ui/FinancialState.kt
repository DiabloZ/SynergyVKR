
package com.example.sberexamplefinassitant.ui

import com.example.sberexamplefinassitant.domain.model.AnalyticsData
import com.example.sberexamplefinassitant.domain.model.Category
import com.example.sberexamplefinassitant.domain.model.Transaction

data class FinancialState(
    val transactions: List<Transaction> = emptyList(),
    val categories: List<Category> = emptyList(),
    val analytics: List<AnalyticsData> = emptyList(),
    val isLoading: Boolean = false,
    val error: String = ""
)
