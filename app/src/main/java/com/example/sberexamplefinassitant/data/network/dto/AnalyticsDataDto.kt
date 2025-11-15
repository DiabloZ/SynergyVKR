
package com.example.sberexamplefinassitant.data.network.dto

import com.example.sberexamplefinassitant.domain.model.AnalyticsData
import kotlinx.serialization.Serializable

@Serializable
data class AnalyticsDataDto(
    val category: String,
    val amount: Double,
    val percentage: Double
)

fun AnalyticsDataDto.toDomain(): AnalyticsData {
    return AnalyticsData(
        category = category,
        amount = amount,
        percentage = percentage
    )
}
