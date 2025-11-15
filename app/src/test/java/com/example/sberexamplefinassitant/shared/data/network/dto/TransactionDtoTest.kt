package com.example.sberexamplefinassitant.shared.data.network.dto

import com.example.sberexamplefinassitant.data.network.dto.TransactionDto
import com.example.sberexamplefinassitant.data.network.dto.toDomain
import org.junit.Assert.assertEquals
import org.junit.Test

class TransactionDtoTest {

    @Test
    fun `TransactionDto toDomain mapping is correct`() {
        val transactionDto = TransactionDto(
            id = "1",
            description = "Test Transaction",
            date = "2023-01-01",
            amount = 123.45,
            category = "Test"
        )

        val transactionDomain = transactionDto.toDomain()

        assertEquals("1", transactionDomain.id)
        assertEquals("Test Transaction", transactionDomain.description)
        assertEquals("2023-01-01", transactionDomain.date)
        assertEquals(123.45, transactionDomain.amount, 0.0)
        assertEquals("Test", transactionDomain.category)
    }
}
