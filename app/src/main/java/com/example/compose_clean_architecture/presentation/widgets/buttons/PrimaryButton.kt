package com.example.compose_clean_architecture.presentation.widgets.buttons

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.compose_clean_architecture.core.constants.AppConstant
import com.example.compose_clean_architecture.presentation.components.AppText
import kotlinx.coroutines.launch

@Composable
fun PrimaryButton(
    onPressed: suspend () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    internetRequired: Boolean = false,
    expanded: Boolean = true,
    elevation: Dp = 0.dp,
    loadingColor: Color? = null,
    titleColor: Color? = null,
    titleStyle: TextStyle? = null,
    borderRadius: Dp = AppConstant.borderRadius12,
    backgroundColor: Color? = null,
    foregroundColor: Color? = null,
    borderColor: Color? = null,
    padding: PaddingValues = PaddingValues(0.dp),
    child: (@Composable () -> Unit)? = null
) {
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val containerColor = backgroundColor ?: MaterialTheme.colorScheme.primary
    val contentColor = foregroundColor ?: MaterialTheme.colorScheme.onPrimary

    val buttonModifier = modifier
        .padding(padding)
        .then(if (expanded) Modifier.fillMaxWidth() else Modifier)
        .height(48.dp)

    Button(
        onClick = {
            if (isLoading) return@Button
            scope.launch {
                isLoading = true
                try {
                    onPressed()
                } finally {
                    isLoading = false
                }
            }
        },
        modifier = buttonModifier,
        enabled = !isLoading,
        shape = RoundedCornerShape(borderRadius),
        border = borderColor?.let { BorderStroke(1.dp, it) },
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = elevation)
    ) {
        AnimatedContent(
            targetState = isLoading,
            label = "PrimaryButtonLoading"
        ) { loading ->
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = loadingColor ?: contentColor,
                    strokeWidth = 2.dp
                )
            } else if (child != null) {
                child()
            } else {
                AppText.BodyMedium(
                    text = title ?: "",
                    color = titleColor ?: contentColor,
                    style = titleStyle ?: MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
