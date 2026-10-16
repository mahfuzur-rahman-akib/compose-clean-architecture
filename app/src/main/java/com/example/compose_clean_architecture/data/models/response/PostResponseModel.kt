package com.example.compose_clean_architecture.data.models.response

import com.google.gson.annotations.SerializedName

data class PostResponseModel(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("body") val body: String,
    @SerializedName("userId") val userId: Int
)
