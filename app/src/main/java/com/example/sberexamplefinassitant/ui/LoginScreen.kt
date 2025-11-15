
package com.example.sberexamplefinassitant.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.sberexamplefinassitant.ui.viewmodel.ILoginViewModel
import com.example.sberexamplefinassitant.ui.viewmodel.LoginResult

@Composable
fun LoginScreen(viewModel: ILoginViewModel, onLoginSuccess: () -> Unit) {
    val state by viewModel.loginState
    val loginFocusRequester = remember { FocusRequester() }
    val passwordFocusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current

    LaunchedEffect(Unit) {
        loginFocusRequester.requestFocus()
    }

    LaunchedEffect(viewModel.loginFlow) {
        viewModel.loginFlow.collect {
            if (it is LoginResult.Success) {
                onLoginSuccess()
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            Text("Финансовый Ассистент", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text("💡 Введите логин и пароль 123 для входа", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = state.login,
                onValueChange = viewModel::onLoginChanged,
                label = { Text("Логин") },
                isError = state.error != null,
                singleLine = true,
                modifier = Modifier.focusRequester(loginFocusRequester),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(onNext = { passwordFocusRequester.requestFocus() })
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = state.password,
                onValueChange = viewModel::onPasswordChanged,
                label = { Text("Пароль") },
                visualTransformation = PasswordVisualTransformation(),
                isError = state.error != null,
                singleLine = true,
                modifier = Modifier.focusRequester(passwordFocusRequester),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = {
                    focusManager.clearFocus()
                    viewModel.performLogin()
                })
            )
            if (state.error != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("🤔 ${state.error ?: "Неизвестная ошибка"}", color = MaterialTheme.colorScheme.error)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = viewModel::performLogin, enabled = !state.isLoading) {
                if (state.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                } else {
                    Text("Войти")
                }
            }
        }
    }
}
