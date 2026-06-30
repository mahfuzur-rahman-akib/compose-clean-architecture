package com.example.compose_clean_architecture.data.repository_impl

import com.example.compose_clean_architecture.data.data_source.UserRemoteDataSource
import com.example.compose_clean_architecture.data.remapper.model_to_entity.toEntity
import com.example.compose_clean_architecture.domain.entity.UserEntity
import com.example.compose_clean_architecture.domain.repository.UserRepository
import org.koin.core.annotation.Single

@Single(binds = [UserRepository::class])
class UserRepositoryImpl(
    private val userRemoteDataSource: UserRemoteDataSource
) : UserRepository {
    override suspend fun getUserList(): List<UserEntity> {
        return userRemoteDataSource.getUserList().toEntity()
    }
}
