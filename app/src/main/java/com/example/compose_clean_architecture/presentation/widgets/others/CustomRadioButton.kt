package com.example.compose_clean_architecture.presentation.widgets.others

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.compose_clean_architecture.core.constants.AppConstant
import com.example.compose_clean_architecture.presentation.components.AppText

@Composable
fun <T> CustomRadioButton(
    value: T,
    selectedValue: T?,
    onSelect: (T) -> Unit,
    title: String,
    modifier: Modifier = Modifier
) {
    val isSelected = value == selectedValue

    Row(
        modifier = modifier
            .clickable { onSelect(value) }
            .padding(vertical = AppConstant.verticalGap4),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = isSelected,
            onClick = { onSelect(value) },
            colors = RadioButtonDefaults.colors(
                selectedColor = MaterialTheme.colorScheme.primary,
                unselectedColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
        Spacer(modifier = Modifier.width(AppConstant.horizontalGap4))
        AppText.TitleMedium(text = title)
    }
}
