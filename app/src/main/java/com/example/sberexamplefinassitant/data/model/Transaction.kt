
package com.example.sberexamplefinassitant.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Transaction(
    val id: String,
    val date: String,
    val amount: Double,
    val category: String,
    val description: String
)
