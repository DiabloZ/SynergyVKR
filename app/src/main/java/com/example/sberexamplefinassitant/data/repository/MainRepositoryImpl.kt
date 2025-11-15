
package com.example.sberexamplefinassitant.data.repository

import android.util.Log
import com.example.sberexamplefinassitant.data.network.ApiService
import com.example.sberexamplefinassitant.data.network.dto.toDomain
import com.example.sberexamplefinassitant.data.network.dto.toDto
import com.example.sberexamplefinassitant.domain.model.AnalyticsData
import com.example.sberexamplefinassitant.domain.model.Category
import com.example.sberexamplefinassitant.domain.model.LoginRequest
import com.example.sberexamplefinassitant.domain.model.LoginResponse
import com.example.sberexamplefinassitant.domain.model.Transaction
import com.example.sberexamplefinassitant.domain.repository.MainRepository
import com.example.sberexamplefinassitant.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class MainRepositoryImpl(private val apiService: ApiService) : MainRepository {

    override fun login(loginRequest: LoginRequest): Flow<Resource<LoginResponse>> = flow {
        emit(Resource.Loading())
        try {
            val response = apiService.login(loginRequest.toDto())
            emit(Resource.Success(response.toDomain()))
        } catch (e: HttpException) {
            emit(Resource.Error("Invalid login or password"))
        } catch (e: IOException) {
            Log.e("MainRepositoryImpl", "Login failed 🔌: ${e.message}", e)
            emit(Resource.Error("Couldn't reach server, check your internet connection."))
        }
    }

    override fun getTransactions(): Flow<Resource<List<Transaction>>> = flow {
        emit(Resource.Loading())
        try {
            val transactions = apiService.getTransactions().map { it.toDomain() }
            emit(Resource.Success(transactions))
        } catch (e: HttpException) {
            emit(Resource.Error("Oops, something went wrong!"))
        } catch (e: IOException) {
            Log.e("MainRepositoryImpl", "getTransactions failed 📡: ${e.message}", e)
            emit(Resource.Error("Couldn't reach server, check your internet connection."))
        }
    }

    override fun getCategories(): Flow<Resource<List<Category>>> = flow {
        emit(Resource.Loading())
        try {
            val categories = apiService.getCategories().map { it.toDomain() }
            emit(Resource.Success(categories))
        } catch (e: HttpException) {
            emit(Resource.Error("Oops, something went wrong!"))
        } catch (e: IOException) {
            Log.e("MainRepositoryImpl", "getCategories failed 📡: ${e.message}", e)
            emit(Resource.Error("Couldn't reach server, check your internet connection."))
        }
    }

    override fun getAnalytics(): Flow<Resource<List<AnalyticsData>>> = flow {
        emit(Resource.Loading())
        try {
            val analytics = apiService.getAnalytics().map { it.toDomain() }
            emit(Resource.Success(analytics))
        } catch (e: HttpException) {
            emit(Resource.Error("Oops, something went wrong!"))
        } catch (e: IOException) {
            Log.e("MainRepositoryImpl", "getAnalytics failed 📡: ${e.message}", e)
            emit(Resource.Error("Couldn't reach server, check your internet connection."))
        }
    }
}
