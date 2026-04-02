package com.example.compose_clean_architecture.presentation.screens.user

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.screen.Screen
import com.example.compose_clean_architecture.presentation.screens.user.components.UserList
import com.example.compose_clean_architecture.presentation.screens.user.viewModel.UserListViewModel
import org.koin.androidx.compose.koinViewModel

class UserListScreen : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val viewModel: UserListViewModel = koinViewModel()
        val state by viewModel.state.collectAsState()

        Scaffold(
            topBar = {
                TopAppBar(title = { Text("User List") })
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                when {
                    state.isLoading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    state.error != null -> Text(
                        text = state.error ?: "Unknown Error",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )

                    else -> UserList(state.users)
                }
            }
        }

        LaunchedEffect(Unit) {
            viewModel.loadUsers()
        }
    }


}
