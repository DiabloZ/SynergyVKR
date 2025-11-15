
package com.example.sberexamplefinassitant.domain.model

data class LoginRequest(val login: String, val pass: String)
data class LoginResponse(val success: Boolean)
