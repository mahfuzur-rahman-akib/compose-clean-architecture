package com.example.compose_clean_architecture.presentation.screens.post

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberNavigatorScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.compose_clean_architecture.core.error.ErrorLocalization
import com.example.compose_clean_architecture.core.state_status.BaseStatus
import com.example.compose_clean_architecture.core.utils.AppScreen
import com.example.compose_clean_architecture.domain.entity.PostEntity
import com.example.compose_clean_architecture.presentation.components.AppText
import com.example.compose_clean_architecture.presentation.screens.post.view_model.CreatePostViewModel
import com.example.compose_clean_architecture.presentation.widgets.app_bar.CustomAppBar
import com.example.compose_clean_architecture.presentation.widgets.buttons.PrimaryButton
import com.example.compose_clean_architecture.presentation.widgets.input_widget.AppTextField
import com.example.compose_clean_architecture.presentation.widgets.input_widget.AppTextFieldType
import org.koin.mp.KoinPlatform.getKoin

class CreatePostScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        CreatePostLayout()
    }
}

@Composable
private fun CreatePostLayout() {
    val navigator = LocalNavigator.currentOrThrow
    val viewModel = navigator.rememberNavigatorScreenModel {
        getKoin().get<CreatePostViewModel>()
    }
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Create Post (POST API)",
                showBackIcon = true,
                onBackIconTap = { navigator.pop() }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "POST API",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            AppText.TitleMediumBold("POST https://jsonplaceholder.typicode.com/posts")
                            AppText.BodySmall("Sends title, body & userId parameters to the endpoint and receives created Post JSON response.")
                        }
                    }
                }
            }

            item {
                AppText.TitleMediumBold("Post Title")
                AppTextField(
                    value = state.title,
                    onValueChange = { viewModel.updateTitle(it) },
                    hint = "e.g. foo",
                    label = "Title"
                )
            }

            item {
                AppText.TitleMediumBold("Post Body")
                AppTextField(
                    value = state.body,
                    onValueChange = { viewModel.updateBody(it) },
                    hint = "e.g. bar",
                    label = "Body",
                    maxLines = 4,
                    minLines = 3
                )
            }

            item {
                AppText.TitleMediumBold("User ID")
                AppTextField(
                    value = state.userId,
                    onValueChange = { viewModel.updateUserId(it) },
                    hint = "1",
                    label = "User ID",
                    textFieldType = AppTextFieldType.NUMBER
                )
            }

            item {
                PrimaryButton(
                    title = if (state.status is BaseStatus.Loading) "Submitting..." else "Submit Post (POST)",
                    onPressed = { viewModel.submitPost() },
                    backgroundColor = MaterialTheme.colorScheme.primary,
                    borderRadius = 12.dp
                )
            }

            item {
                when (val status = state.status) {
                    is BaseStatus.Loading -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    is BaseStatus.Failure -> {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            AppText.BodyMedium(
                                text = ErrorLocalization.getString(status.error),
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    is BaseStatus.Success<PostEntity> -> {
                        val post = status.data
                        AnimatedVisibility(
                            visible = true,
                            enter = fadeIn() + slideInVertically()
                        ) {
                            PostSuccessCard(post = post)
                        }
                    }

                    else -> {}
                }
            }
        }
    }
}

@Composable
private fun PostSuccessCard(post: PostEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE8F5E9)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF4CAF50)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Success",
                        tint = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    AppText.TitleMediumBold("Post Created Successfully!", color = Color(0xFF2E7D32))
                    AppText.BodySmall("Server Response (HTTP 201 Created)", color = Color(0xFF388E3C))
                }
            }

            HorizontalDivider(color = Color(0xFFC8E6C9))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                AppText.BodyMediumBold("Response ID:", color = Color(0xFF1B5E20))
                AppText.BodyLargeBold(post.id.toString(), color = Color(0xFF2E7D32))
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                AppText.BodyMediumBold("User ID:", color = Color(0xFF1B5E20))
                AppText.BodyMedium(post.userId.toString(), color = Color(0xFF1B5E20))
            }

            Column {
                AppText.BodyMediumBold("Title:", color = Color(0xFF1B5E20))
                AppText.BodyLarge(post.title, color = Color(0xFF1B5E20))
            }

            Column {
                AppText.BodyMediumBold("Body:", color = Color(0xFF1B5E20))
                AppText.BodyMedium(post.body, color = Color(0xFF1B5E20))
            }
        }
    }
}
