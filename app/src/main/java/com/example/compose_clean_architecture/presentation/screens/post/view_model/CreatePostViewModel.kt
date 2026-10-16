package com.example.compose_clean_architecture.presentation.screens.post.view_model

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.example.compose_clean_architecture.core.error.ResponseError
import com.example.compose_clean_architecture.core.state_status.BaseStatus
import com.example.compose_clean_architecture.domain.use_cases.CreatePostUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.annotation.Factory

@Factory
class CreatePostViewModel(
    private val createPostUseCase: CreatePostUseCase
) : ScreenModel {

    private val _state = MutableStateFlow(CreatePostState())
    val state: StateFlow<CreatePostState> = _state.asStateFlow()

    fun updateTitle(title: String) {
        _state.update { it.copy(title = title) }
    }

    fun updateBody(body: String) {
        _state.update { it.copy(body = body) }
    }

    fun updateUserId(userId: String) {
        _state.update { it.copy(userId = userId) }
    }

    fun submitPost() {
        val currentState = _state.value
        val title = currentState.title.trim()
        val body = currentState.body.trim()
        val userIdInt = currentState.userId.toIntOrNull() ?: 1

        if (title.isEmpty() || body.isEmpty()) return

        screenModelScope.launch {
            _state.update { it.copy(status = BaseStatus.Loading) }
            try {
                val createdPost = createPostUseCase.execute(
                    title = title,
                    body = body,
                    userId = userIdInt
                )
                _state.update { it.copy(status = BaseStatus.Success(createdPost)) }
            } catch (e: Exception) {
                _state.update { it.copy(status = BaseStatus.Failure(ResponseError.from(e))) }
            }
        }
    }

    fun reset() {
        _state.update { CreatePostState() }
    }
}
