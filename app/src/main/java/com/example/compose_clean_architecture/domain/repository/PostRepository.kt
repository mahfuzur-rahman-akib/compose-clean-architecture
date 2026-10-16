package com.example.compose_clean_architecture.domain.repository

import com.example.compose_clean_architecture.domain.entity.PostEntity

interface PostRepository {
    suspend fun createPost(title: String, body: String, userId: Int): PostEntity
}
