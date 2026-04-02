package com.example.compose_clean_architecture.presentation.screens.user.viewModel

import com.example.compose_clean_architecture.domain.entity.UserEntity


data class UserListState(
    val isLoading: Boolean = false,
    val users: List<UserEntity> = emptyList(),
    val error: String? = null
)
