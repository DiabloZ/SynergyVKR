
package com.example.sberexamplefinassitant.data.network.dto

import com.example.sberexamplefinassitant.domain.model.Transaction
import kotlinx.serialization.Serializable

@Serializable
data class TransactionDto(
    val id: String,
    val date: String,
    val amount: Double,
    val category: String,
    val description: String
)

fun TransactionDto.toDomain(): Transaction {
    return Transaction(
        id = id,
        date = date,
        amount = amount,
        category = category,
        description = description
    )
}

fun main() {
    val transactionDto = TransactionDto(
	    id = "1",
	    date = "",
	    amount = 0.0,
	    category = "TODO()",
	    description = "TODO()"
    )
    transactionDto
}