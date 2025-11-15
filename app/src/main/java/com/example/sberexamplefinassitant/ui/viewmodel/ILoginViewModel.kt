package com.example.sberexamplefinassitant.ui.viewmodel

import androidx.compose.runtime.State
import kotlinx.coroutines.flow.StateFlow

interface ILoginViewModel {
    val loginState: State<LoginState>
    val loginFlow: StateFlow<LoginResult?>

    fun onLoginChanged(value: String)
    fun onPasswordChanged(value: String)
    fun performLogin()
}
