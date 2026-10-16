package com.example.compose_clean_architecture.data.remapper.model_to_entity

import com.example.compose_clean_architecture.data.models.response.PostResponseModel
import com.example.compose_clean_architecture.domain.entity.PostEntity

fun PostResponseModel.toEntity(): PostEntity {
    return PostEntity(
        id = id,
        title = title,
        body = body,
        userId = userId
    )
}
