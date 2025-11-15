
package com.example.sberexamplefinassitant.domain.repository

import com.example.sberexamplefinassitant.domain.model.*
import com.example.sberexamplefinassitant.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface MainRepository {
    fun login(loginRequest: LoginRequest): Flow<Resource<LoginResponse>>
    fun getTransactions(): Flow<Resource<List<Transaction>>>
    fun getCategories(): Flow<Resource<List<Category>>>
    fun getAnalytics(): Flow<Resource<List<AnalyticsData>>>
}
