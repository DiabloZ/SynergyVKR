
package com.example.sberexamplefinassitant.domain.usecase

import com.example.sberexamplefinassitant.domain.model.LoginRequest
import com.example.sberexamplefinassitant.domain.repository.MainRepository

class LoginUseCase(private val repository: MainRepository) {
    operator fun invoke(loginRequest: LoginRequest) = repository.login(loginRequest)
}
