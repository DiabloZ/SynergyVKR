package com.example.sberexamplefinassitant.shared.data.network.dto

import com.example.sberexamplefinassitant.data.network.dto.CategoryDto
import com.example.sberexamplefinassitant.data.network.dto.toDomain
import org.junit.Assert.assertEquals
import org.junit.Test

class CategoryDtoTest {

    @Test
    fun `CategoryDto toDomain mapping is correct`() {
        val categoryDto = CategoryDto(id = "1", name = "Food")
        val category = categoryDto.toDomain()

        assertEquals("1", category.id)
        assertEquals("Food", category.name)
    }
}
