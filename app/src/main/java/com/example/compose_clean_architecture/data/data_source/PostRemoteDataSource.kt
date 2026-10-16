package com.example.compose_clean_architecture.data.data_source

import com.example.compose_clean_architecture.data.models.request.PostRequestModel
import com.example.compose_clean_architecture.data.models.response.PostResponseModel
import retrofit2.http.Body
import retrofit2.http.POST

interface PostRemoteDataSource {
    @POST("/posts")
    suspend fun createPost(@Body request: PostRequestModel): PostResponseModel
}
