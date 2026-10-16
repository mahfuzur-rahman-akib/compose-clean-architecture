package com.example.compose_clean_architecture.presentation.widgets.input_widget

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Numbers
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.compose_clean_architecture.core.constants.AppConstant
import com.example.compose_clean_architecture.presentation.components.AppText

enum class AppTextFieldType {
    NONE, EMAIL, PASSWORD, PHONE, NUMBER, SEARCH
}

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier,
    label: String? = null,
    isObscure: Boolean = false,
    textFieldType: AppTextFieldType = AppTextFieldType.NONE,
    showCounter: Boolean = false,
    maxLength: Int = 200,
    maxLines: Int = 1,
    minLines: Int = 1,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    prefixIcon: (@Composable () -> Unit)? = null,
    suffixIcon: (@Composable () -> Unit)? = null,
    suffixClick: (() -> Unit)? = null,
    titleStyle: TextStyle? = null,
    hintStyle: TextStyle? = null,
    activeBorderColor: Color? = null,
    fillColor: Color = Color(0xFFF1F3FC),
    radius: Dp = AppConstant.borderRadius12,
    errorMessage: String? = null
) {
    var passwordVisible by remember { mutableStateOf(false) }

    val isPassword = textFieldType == AppTextFieldType.PASSWORD || isObscure
    val visualTransformation = if (isPassword && !passwordVisible) {
        PasswordVisualTransformation()
    } else {
        VisualTransformation.None
    }

    val keyboardType = when (textFieldType) {
        AppTextFieldType.EMAIL -> KeyboardType.Email
        AppTextFieldType.PHONE -> KeyboardType.Phone
        AppTextFieldType.NUMBER -> KeyboardType.Number
        AppTextFieldType.PASSWORD -> KeyboardType.Password
        else -> KeyboardType.Text
    }

    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = { newValue ->
                if (showCounter && newValue.length > maxLength) return@OutlinedTextField
                onValueChange(newValue)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            readOnly = readOnly,
            label = label?.let { { AppText.BodyMedium(it) } },
            placeholder = {
                AppText.BodyMedium(
                    text = hint,
                    style = hintStyle ?: MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )
                )
            },
            textStyle = titleStyle ?: MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            singleLine = maxLines == 1,
            maxLines = maxLines,
            minLines = minLines,
            visualTransformation = visualTransformation,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            shape = RoundedCornerShape(radius),
            isError = errorMessage != null,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = fillColor,
                unfocusedContainerColor = fillColor,
                disabledContainerColor = fillColor.copy(alpha = 0.5f),
                focusedBorderColor = activeBorderColor ?: MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = Color.Transparent,
                errorBorderColor = MaterialTheme.colorScheme.error
            ),
            leadingIcon = prefixIcon ?: when (textFieldType) {
                AppTextFieldType.EMAIL -> { { Icon(Icons.Default.Email, contentDescription = "Email") } }
                AppTextFieldType.PASSWORD -> { { Icon(Icons.Default.Lock, contentDescription = "Password") } }
                AppTextFieldType.SEARCH -> { { Icon(Icons.Default.Search, contentDescription = "Search") } }
                AppTextFieldType.PHONE -> { { Icon(Icons.Default.Phone, contentDescription = "Phone") } }
                AppTextFieldType.NUMBER -> { { Icon(Icons.Default.Numbers, contentDescription = "Number") } }
                AppTextFieldType.NONE -> null
            },
            trailingIcon = {
                if (isPassword) {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (passwordVisible) "Hide password" else "Show password"
                        )
                    }
                } else if (suffixIcon != null) {
                    Box(modifier = Modifier.clickable(enabled = suffixClick != null) { suffixClick?.invoke() }) {
                        suffixIcon()
                    }
                }
            }
        )

        if (errorMessage != null) {
            AppText.BodySmall(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(start = 8.dp, top = 4.dp)
            )
        } else if (showCounter) {
            AppText.BodySmall(
                text = "${value.length}/$maxLength",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(end = 8.dp, top = 4.dp)
            )
        }
    }
}
