package com.example.compose_clean_architecture.domain.use_cases

import com.example.compose_clean_architecture.domain.entity.PostEntity
import com.example.compose_clean_architecture.domain.repository.PostRepository
import org.koin.core.annotation.Single

@Single
class CreatePostUseCase(
    private val postRepository: PostRepository
) {
    suspend fun execute(title: String, body: String, userId: Int): PostEntity {
        return postRepository.createPost(title = title, body = body, userId = userId)
    }
}
