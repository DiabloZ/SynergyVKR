
package com.example.sberexamplefinassitant.ui.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sberexamplefinassitant.domain.model.LoginRequest
import com.example.sberexamplefinassitant.domain.usecase.LoginUseCase
import com.example.sberexamplefinassitant.domain.util.Resource
import com.example.sberexamplefinassitant.ui.util.AppStrings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

class LoginViewModel @Inject constructor(private val loginUseCase: LoginUseCase) : ViewModel(), ILoginViewModel {

    private val _loginState = mutableStateOf(LoginState())
    override val loginState: State<LoginState> = _loginState

    private val _loginFlow = MutableStateFlow<LoginResult?>(null)
    override val loginFlow = _loginFlow.asStateFlow()

    override fun onLoginChanged(value: String) {
        _loginState.value = loginState.value.copy(login = value)
    }

    override fun onPasswordChanged(value: String) {
        _loginState.value = loginState.value.copy(password = value)
    }

    override fun performLogin() {
        val request = LoginRequest(loginState.value.login, loginState.value.password)
        loginUseCase(request).onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _loginState.value = loginState.value.copy(isLoading = true, error = null)
                }
                is Resource.Success -> {
                    _loginState.value = loginState.value.copy(isLoading = false)
                    if (result.data?.success == true) {
                        _loginFlow.value = LoginResult.Success
                    } else {
                        _loginState.value = loginState.value.copy(error = AppStrings.invalidLoginOrPassword)
                    }
                }
                is Resource.Error -> {
                    _loginState.value = loginState.value.copy(
                        isLoading = false,
                        error = result.message ?: AppStrings.somethingWentWrong
                    )
                }
            }
        }.launchIn(viewModelScope)
    }
}

data class LoginState(val login: String = "", val password: String = "", val isLoading: Boolean = false, val error: String? = null)
sealed class LoginResult {
    object Success : LoginResult()
}
