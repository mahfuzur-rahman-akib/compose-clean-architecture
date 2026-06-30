package com.example.compose_clean_architecture.presentation.screens.user_details

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.compose_clean_architecture.core.utils.AppScreen
import com.example.compose_clean_architecture.domain.entity.UserEntity
import com.example.compose_clean_architecture.presentation.components.AppText

data class UserDetailsScreen(val user: UserEntity) : AppScreen {

    @Composable
    override fun BuildCompact() {
        UserDetailsContent(user = user)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun UserDetailsContent(user: UserEntity) {
    val navigator = LocalNavigator.currentOrThrow
    Scaffold(
        topBar = {
            TopAppBar(
                title = { AppText.TitleMedium("User Details") },
                navigationIcon = {
                    IconButton(onClick = { navigator.pop() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AppText.TitleMedium(user.name)
            AppText.BodyLarge(user.email)
            AppText.BodyLarge("${user.city}, ${user.address}")
            AppText.BodyLarge("Lat: ${user.latitude}, Lng: ${user.longitude}")
        }
    }
}