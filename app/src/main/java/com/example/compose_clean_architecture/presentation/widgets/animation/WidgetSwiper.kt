package com.example.compose_clean_architecture.presentation.widgets.animation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun WidgetSwiper(
    isInitial: Boolean,
    initialChild: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    secondChild: (@Composable () -> Unit)? = null,
    alignment: Alignment = Alignment.Center
) {
    Box(modifier = modifier, contentAlignment = alignment) {
        AnimatedContent(
            targetState = isInitial,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "WidgetSwiper"
        ) { targetIsInitial ->
            if (targetIsInitial) {
                initialChild()
            } else {
                secondChild?.invoke()
            }
        }
    }
}
