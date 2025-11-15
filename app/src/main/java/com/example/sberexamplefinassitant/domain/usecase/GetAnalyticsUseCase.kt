
package com.example.sberexamplefinassitant.domain.usecase

import com.example.sberexamplefinassitant.domain.model.AnalyticsData
import com.example.sberexamplefinassitant.domain.repository.MainRepository
import com.example.sberexamplefinassitant.domain.util.Resource
import kotlinx.coroutines.flow.Flow

class GetAnalyticsUseCase(private val repository: MainRepository) {
    operator fun invoke(): Flow<Resource<List<AnalyticsData>>> {
        return repository.getAnalytics()
    }
}
