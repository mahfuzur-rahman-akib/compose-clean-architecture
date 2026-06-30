package com.example.compose_clean_architecture.data.remapper.model_to_entity

import com.example.compose_clean_architecture.data.models.response.UserResponseModel
import com.example.compose_clean_architecture.domain.entity.UserEntity


fun UserResponseModel.toEntity(): UserEntity {
    return UserEntity(
        name = name ?: "",
        email = email ?: "",
        address = address?.street ?: "",
        city = address?.city ?: "",
        latitude = address?.geo?.lat?.toDoubleOrNull() ?: 0.0,
        longitude = address?.geo?.lng?.toDoubleOrNull() ?: 0.0
    )
}

fun List<UserResponseModel>.toEntity(): List<UserEntity> {
    return map { it.toEntity() }
}