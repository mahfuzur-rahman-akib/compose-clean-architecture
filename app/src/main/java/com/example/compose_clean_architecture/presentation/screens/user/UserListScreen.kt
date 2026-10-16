package com.example.compose_clean_architecture.presentation.screens.user

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.model.rememberNavigatorScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.compose_clean_architecture.core.error.ErrorLocalization
import com.example.compose_clean_architecture.core.state_status.BaseStatus
import com.example.compose_clean_architecture.core.utils.AppScreen
import com.example.compose_clean_architecture.core.utils.DeviceType
import com.example.compose_clean_architecture.core.utils.PreviewAllDevices
import com.example.compose_clean_architecture.core.utils.getDeviceType
import com.example.compose_clean_architecture.domain.entity.UserEntity
import com.example.compose_clean_architecture.presentation.components.AppText
import com.example.compose_clean_architecture.presentation.screens.post.CreatePostScreen
import com.example.compose_clean_architecture.presentation.screens.showcase.ComponentShowcaseScreen
import com.example.compose_clean_architecture.presentation.screens.user.components.UserList
import com.example.compose_clean_architecture.presentation.screens.user.view_model.UserListState
import com.example.compose_clean_architecture.presentation.screens.user.view_model.UserListViewModel
import com.example.compose_clean_architecture.presentation.widgets.app_bar.CustomAppBar
import com.example.compose_clean_architecture.ui.theme.ComposecleanarchitectureTheme
import org.koin.mp.KoinPlatform.getKoin

class UserListScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        UserListLayout(columns = 1)
    }

    @Composable
    override fun BuildTablet() {
        UserListLayout(columns = 2)
    }

    @Composable
    override fun BuildDesktop() {
        UserListLayout(columns = 3)
    }

    @Composable
    private fun UserListLayout(columns: Int) {
        val navigator = LocalNavigator.currentOrThrow
        val viewModel = navigator.rememberNavigatorScreenModel {
            getKoin().get<UserListViewModel>()
        }
        val state by viewModel.state.collectAsState()

        UserListContent(
            state = state,
            columns = columns,
            onOpenShowcase = { navigator.push(ComponentShowcaseScreen()) },
            onCreatePost = { navigator.push(CreatePostScreen()) }
        )

        LaunchedEffect(Unit) {
            if (state.status is BaseStatus.Initial) {
                viewModel.loadUsers()
            }
        }
    }
}

@Composable
private fun UserListContent(
    state: UserListState,
    columns: Int,
    onOpenShowcase: (() -> Unit)? = null,
    onCreatePost: (() -> Unit)? = null
) {
    Scaffold(
        topBar = {
            CustomAppBar(
                title = "User List",
                actions = {
                    IconButton(onClick = { onOpenShowcase?.invoke() }) {
                        Icon(
                            imageVector = Icons.Default.Widgets,
                            contentDescription = "Component Showcase",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { onCreatePost?.invoke() },
                icon = { Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Create Post") },
                text = { AppText.BodyMediumBold("Create Post (POST API)") }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when (val status = state.status) {
                is BaseStatus.Loading -> CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )

                is BaseStatus.Failure -> AppText.BodyLarge(
                    ErrorLocalization.getString(status.error),
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )

                is BaseStatus.Success -> {
                    val users = status.data
                    UserList(users = users, columns = columns)
                }

                else -> {}
            }
        }
    }
}

@PreviewAllDevices
@Composable
private fun UserListScreenPreview() {
    val deviceType = getDeviceType()
    val columns = when (deviceType) {
        DeviceType.MOBILE -> 1
        DeviceType.TABLET -> 2
        DeviceType.DESKTOP -> 3
    }

    ComposecleanarchitectureTheme {
        UserListContent(
            state = UserListState(
                status = BaseStatus.Success(
                    listOf(
                        UserEntity(
                            name = "John Doe",
                            email = "john@example.com",
                            address = "123 St",
                            city = "New York",
                            latitude = 40.7128,
                            longitude = -74.0060
                        ),
                        UserEntity(
                            name = "Jane Smith",
                            email = "jane@example.com",
                            address = "456 Ave",
                            city = "Los Angeles",
                            latitude = 34.0522,
                            longitude = -118.2437
                        ),
                        UserEntity(
                            name = "Bob Wilson",
                            email = "bob@example.com",
                            address = "789 Blvd",
                            city = "Chicago",
                            latitude = 41.8781,
                            longitude = -87.6298
                        )
                    )
                )
            ),
            columns = columns
        )
    }
}
