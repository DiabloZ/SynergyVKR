package com.example.sberexamplefinassitant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.example.sberexamplefinassitant.ui.theme.Dimens
import com.example.sberexamplefinassitant.ui.viewmodel.ILoginViewModel
import com.example.sberexamplefinassitant.ui.viewmodel.LoginViewModel
import com.example.sberexamplefinassitant.util.Constants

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
            if (it is com.example.sberexamplefinassitant.ui.viewmodel.LoginResult.Success) {
                onLoginSuccess()
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(Dimens.spacing_xlarge)
        ) {
            Text(Constants.TITLE_LOGIN, style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(Dimens.spacing_medium))
            Text(Constants.LOGIN_HINT, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(Dimens.spacing_xlarge))

            OutlinedTextField(
                value = state.login,
                onValueChange = viewModel::onLoginChanged,
                label = { Text(Constants.LOGIN_LABEL) },
                isError = state.error != null,
                singleLine = true,
                modifier = Modifier.focusRequester(loginFocusRequester),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(onNext = { passwordFocusRequester.requestFocus() })
            )
            Spacer(modifier = Modifier.height(Dimens.spacing_medium))
            OutlinedTextField(
                value = state.password,
                onValueChange = viewModel::onPasswordChanged,
                label = { Text(Constants.PASSWORD_LABEL) },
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
                Spacer(modifier = Modifier.height(Dimens.spacing_medium))
                Text("${Constants.ERROR_PREFIX}${state.error!!}", color = MaterialTheme.colorScheme.error)
            }
            Spacer(modifier = Modifier.height(Dimens.spacing_large))
            Button(onClick = viewModel::performLogin, enabled = !state.isLoading) {
                if (state.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(Dimens.login_button_progress_size))
                } else {
                    Text(Constants.LOGIN_BUTTON)
                }
            }
        }
    }
}
