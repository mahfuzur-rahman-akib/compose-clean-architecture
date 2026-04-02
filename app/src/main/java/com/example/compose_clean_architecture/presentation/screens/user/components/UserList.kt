package com.example.compose_clean_architecture.presentation.screens.user.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.compose_clean_architecture.domain.entity.UserEntity
import com.example.compose_clean_architecture.presentation.components.AppTexts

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