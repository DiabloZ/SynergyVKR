package com.example.sberexamplefinassitant.shared.data.network.dto

import com.example.sberexamplefinassitant.data.network.dto.AnalyticsDataDto
import com.example.sberexamplefinassitant.data.network.dto.toDomain
import org.junit.Assert.assertEquals
import org.junit.Test

class AnalyticsDataDtoTest {

    @Test
    fun `AnalyticsDataDto toDomain mapping is correct`() {
        val analyticsDataDto = AnalyticsDataDto(
            category = "Shopping",
            amount = 500.0,
            percentage = 0.5
        )

        val analyticsData = analyticsDataDto.toDomain()

        assertEquals("Shopping", analyticsData.category)
        assertEquals(500.0, analyticsData.amount, 0.0)
        assertEquals(0.5, analyticsData.percentage, 0.0)
    }
}
