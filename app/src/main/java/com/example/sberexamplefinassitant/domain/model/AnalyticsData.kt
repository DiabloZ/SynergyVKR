
package com.example.sberexamplefinassitant.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class AnalyticsData(
    val category: String,
    val amount: Double,
    val percentage: Double
)
