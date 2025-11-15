package com.example.sberexamplefinassitant.data.network.dto

import com.example.sberexamplefinassitant.domain.model.LoginRequest
import com.example.sberexamplefinassitant.domain.model.LoginResponse
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(val login: String, val pass: String)

@Serializable
data class LoginResponseDto(val success: Boolean)

fun LoginRequest.toDto() = LoginRequestDto(login = login, pass = pass)
fun LoginResponseDto.toDomain() = LoginResponse(success = success)
