package com.example.compose_clean_architecture.domain.entity

import kotlinx.serialization.Serializable

@Serializable
data class PostEntity(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int
)
