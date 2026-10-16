package com.example.compose_clean_architecture.presentation.widgets.buttons

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun TimeLapseButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    expanded: Boolean = true,
    tapTimeLapseMillis: Long = 1000L,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    content: @Composable () -> Unit
) {
    var lastTimeClicked by remember { mutableLongStateOf(0L) }

    val buttonModifier = if (expanded) modifier.fillMaxWidth() else modifier

    Button(
        onClick = {
            val now = System.currentTimeMillis()
            if (now - lastTimeClicked >= tapTimeLapseMillis) {
                lastTimeClicked = now
                onClick()
            }
        },
        modifier = buttonModifier,
        enabled = enabled,
        colors = colors
    ) {
        content()
    }
}
