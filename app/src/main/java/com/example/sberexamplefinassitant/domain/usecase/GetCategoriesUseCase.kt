
package com.example.sberexamplefinassitant.domain.usecase

import com.example.sberexamplefinassitant.domain.model.Category
import com.example.sberexamplefinassitant.domain.repository.MainRepository
import com.example.sberexamplefinassitant.domain.util.Resource
import kotlinx.coroutines.flow.Flow

class GetCategoriesUseCase(private val repository: MainRepository) {
    operator fun invoke(): Flow<Resource<List<Category>>> {
        return repository.getCategories()
    }
}
