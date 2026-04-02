package com.example.compose_clean_architecture.presentation.screens.user

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.example.compose_clean_architecture.core.state_status.BaseStatus
import com.example.compose_clean_architecture.domain.entity.UserEntity
import com.example.compose_clean_architecture.presentation.components.AppTexts
import com.example.compose_clean_architecture.presentation.screens.user.viewModel.UserListViewModel

class UserListScreen : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val viewModel: UserListViewModel = koinScreenModel()
        val state by viewModel.state.collectAsState()

        Scaffold(
            topBar = {
                TopAppBar(title = { AppTexts.TitleMedium(text = "User List") })
            }) { padding ->
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                when (val status = state.status) {
                    is BaseStatus.Loading -> CircularProgressIndicator(
                        modifier = Modifier.align(
                            Alignment.Center
                        )
                    )

                    is BaseStatus.Failure -> AppTexts.BodyLarge(
                        text = status.message,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )

                    is BaseStatus.Success<List<UserEntity>> -> UserList(status.data)
                    else -> {}
                }
            }
        }

        LaunchedEffect(Unit) {
            viewModel.loadUsers()
        }
    }

    @Composable
    fun UserList(users: List<UserEntity>) {
        LazyColumn {
            items(users) { user ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        AppTexts.TitleMedium(text = user.name)
                        AppTexts.BodyLarge(text = user.email)
                        AppTexts.BodyLarge(
                            text = "${user.city}, ${user.address}",
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }
            }
        }
    }
}