
package com.example.sberexamplefinassitant.data.network.dto

import com.example.sberexamplefinassitant.domain.model.Category
import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto(
    val id: String,
    val name: String
)

fun CategoryDto.toDomain(): Category {
    return Category(
        id = id,
        name = name
    )
}
