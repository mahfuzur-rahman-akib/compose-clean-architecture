package com.example.compose_clean_architecture.presentation.screens.user.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.example.compose_clean_architecture.core.state_status.BaseStatus
import com.example.compose_clean_architecture.domain.entity.UserEntity
import com.example.compose_clean_architecture.domain.use_cases.GetUserListUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.annotation.Factory

@Factory
class UserListViewModel(
    private val getUserListUseCase: GetUserListUseCase
) : ScreenModel {

    private val _state = MutableStateFlow(UserListState())
    val state: StateFlow<UserListState> = _state.asStateFlow()

    fun loadUsers() {
        screenModelScope.launch {
            _state.update { it.copy(status = BaseStatus.Loading) }
            try {
                val users = getUserListUseCase.execute()
                _state.update { it.copy(status = BaseStatus.Success(users)) }
            } catch (e: Exception) {
                _state.update { it.copy(status = BaseStatus.Failure(e.message ?: "Unknown Error")) }
            }
        }
    }
}


