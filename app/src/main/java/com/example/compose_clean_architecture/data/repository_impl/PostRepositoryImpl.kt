package com.example.compose_clean_architecture.data.repository_impl

import com.example.compose_clean_architecture.data.data_source.PostRemoteDataSource
import com.example.compose_clean_architecture.data.models.request.PostRequestModel
import com.example.compose_clean_architecture.data.remapper.model_to_entity.toEntity
import com.example.compose_clean_architecture.domain.entity.PostEntity
import com.example.compose_clean_architecture.domain.repository.PostRepository
import org.koin.core.annotation.Single

@Single(binds = [PostRepository::class])
class PostRepositoryImpl(
    private val postRemoteDataSource: PostRemoteDataSource
) : PostRepository {
    override suspend fun createPost(title: String, body: String, userId: Int): PostEntity {
        val request = PostRequestModel(title = title, body = body, userId = userId)
        return postRemoteDataSource.createPost(request).toEntity()
    }
}
