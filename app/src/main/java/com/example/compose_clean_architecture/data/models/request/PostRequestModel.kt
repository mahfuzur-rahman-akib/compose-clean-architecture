package com.example.compose_clean_architecture.data.models.request

import com.google.gson.annotations.SerializedName

data class PostRequestModel(
    @SerializedName("title") val title: String,
    @SerializedName("body") val body: String,
    @SerializedName("userId") val userId: Int
)
