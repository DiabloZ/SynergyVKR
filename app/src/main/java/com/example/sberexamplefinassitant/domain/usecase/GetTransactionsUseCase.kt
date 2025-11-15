
package com.example.sberexamplefinassitant.domain.usecase

import com.example.sberexamplefinassitant.domain.model.Transaction
import com.example.sberexamplefinassitant.domain.repository.MainRepository
import com.example.sberexamplefinassitant.domain.util.Resource
import kotlinx.coroutines.flow.Flow

class GetTransactionsUseCase(private val repository: MainRepository) {
    operator fun invoke(): Flow<Resource<List<Transaction>>> {
        return repository.getTransactions()
    }
}
