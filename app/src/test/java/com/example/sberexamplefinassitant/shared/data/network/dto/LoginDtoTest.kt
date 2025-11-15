package com.example.sberexamplefinassitant.shared.data.network.dto

import com.example.sberexamplefinassitant.data.network.dto.LoginResponseDto
import com.example.sberexamplefinassitant.data.network.dto.toDomain
import com.example.sberexamplefinassitant.data.network.dto.toDto
import com.example.sberexamplefinassitant.domain.model.LoginRequest
import org.junit.Assert.assertEquals
import org.junit.Test

class LoginDtoTest {

    @Test
    fun `LoginRequest toDto mapping is correct`() {
        val loginRequest = LoginRequest("user", "pass")
        val loginRequestDto = loginRequest.toDto()

        assertEquals("user", loginRequestDto.login)
        assertEquals("pass", loginRequestDto.pass)
    }

    @Test
    fun `LoginResponseDto toDomain mapping is correct`() {
        val loginResponseDto = LoginResponseDto(true)
        val loginResponse = loginResponseDto.toDomain()

        assertEquals(true, loginResponse.success)
    }
}
