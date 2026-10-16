package com.example.compose_clean_architecture.presentation.screens.post.view_model

import com.example.compose_clean_architecture.core.state_status.BaseStatus
import com.example.compose_clean_architecture.domain.entity.PostEntity

data class CreatePostState(
    val title: String = "",
    val body: String = "",
    val userId: String = "1",
    val status: BaseStatus<PostEntity> = BaseStatus.Initial
)
