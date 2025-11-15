
package com.example.sberexamplefinassitant.data.network

import com.example.sberexamplefinassitant.data.network.dto.AnalyticsDataDto
import com.example.sberexamplefinassitant.data.network.dto.CategoryDto
import com.example.sberexamplefinassitant.data.network.dto.LoginRequestDto
import com.example.sberexamplefinassitant.data.network.dto.LoginResponseDto
import com.example.sberexamplefinassitant.data.network.dto.TransactionDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @POST("login")
    suspend fun login(@Body request: LoginRequestDto): LoginResponseDto

    @GET("transactions")
    suspend fun getTransactions(): List<TransactionDto>

    @GET("categories")
    suspend fun getCategories(): List<CategoryDto>

    @GET("analytics")
    suspend fun getAnalytics(): List<AnalyticsDataDto>
}
