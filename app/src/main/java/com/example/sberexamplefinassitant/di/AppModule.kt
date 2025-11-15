package com.example.sberexamplefinassitant.di

import com.example.sberexamplefinassitant.data.network.ApiService
import com.example.sberexamplefinassitant.data.network.RetrofitClient
import com.example.sberexamplefinassitant.data.repository.MainRepositoryImpl
import com.example.sberexamplefinassitant.domain.repository.MainRepository
import com.example.sberexamplefinassitant.domain.usecase.GetAnalyticsUseCase
import com.example.sberexamplefinassitant.domain.usecase.GetCategoriesUseCase
import com.example.sberexamplefinassitant.domain.usecase.GetTransactionsUseCase
import com.example.sberexamplefinassitant.domain.usecase.LoginUseCase
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class AppModule {

    @Provides
    @Singleton
    fun provideApiService(): ApiService {
        return RetrofitClient.apiService
    }

    @Provides
    @Singleton
    fun provideMainRepository(apiService: ApiService): MainRepository {
        return MainRepositoryImpl(apiService)
    }

    @Provides
    @Singleton
    fun provideLoginUseCase(mainRepository: MainRepository): LoginUseCase {
        return LoginUseCase(mainRepository)
    }

    @Provides
    @Singleton
    fun provideGetTransactionsUseCase(mainRepository: MainRepository): GetTransactionsUseCase {
        return GetTransactionsUseCase(mainRepository)
    }

    @Provides
    @Singleton
    fun provideGetCategoriesUseCase(mainRepository: MainRepository): GetCategoriesUseCase {
        return GetCategoriesUseCase(mainRepository)
    }

    @Provides
    @Singleton
    fun provideGetAnalyticsUseCase(mainRepository: MainRepository): GetAnalyticsUseCase {
        return GetAnalyticsUseCase(mainRepository)
    }
}
