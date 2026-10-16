package com.example.compose_clean_architecture.presentation.widgets.others

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.example.compose_clean_architecture.core.constants.AppConstant
import com.example.compose_clean_architecture.presentation.components.AppText

@Composable
fun CustomCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    text: String? = null,
    title: (@Composable () -> Unit)? = null,
    unSelectedColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    selectedColor: Color = MaterialTheme.colorScheme.primary,
    unSelectedTextStyle: TextStyle? = null,
    selectedTextStyle: TextStyle? = null,
    gap: Dp = AppConstant.horizontalGap8
) {
    val iconColor by animateColorAsState(
        targetValue = if (checked) selectedColor else unSelectedColor,
        label = "CheckboxColor"
    )

    Row(
        modifier = modifier.clickable { onCheckedChange(!checked) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (checked) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
            contentDescription = text ?: "Checkbox",
            tint = iconColor
        )

        if (title != null) {
            Spacer(modifier = Modifier.width(gap))
            title()
        } else if (!text.isNullOrEmpty()) {
            Spacer(modifier = Modifier.width(gap))
            val textStyle = if (checked) selectedTextStyle else unSelectedTextStyle
            AppText.BodyMedium(
                text = text,
                color = if (checked) selectedColor else unSelectedColor,
                style = textStyle ?: MaterialTheme.typography.bodyMedium
            )
        }
    }
}
