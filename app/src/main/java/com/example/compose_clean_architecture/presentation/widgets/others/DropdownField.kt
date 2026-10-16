package com.example.compose_clean_architecture.presentation.widgets.others

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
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
import androidx.compose.ui.unit.Dp
import com.example.compose_clean_architecture.core.constants.AppConstant
import com.example.compose_clean_architecture.presentation.components.AppText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> DropdownField(
    items: List<T>,
    buildTitle: (T) -> String,
    modifier: Modifier = Modifier,
    value: T? = null,
    hintText: String? = null,
    onChanged: ((T?) -> Unit)? = null,
    borderColor: Color = Color(0xFFF1F3FC),
    focusedBorderColor: Color? = null,
    borderRadius: Dp = AppConstant.borderRadius8
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedItem by remember(value) { mutableStateOf(value) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selectedItem?.let(buildTitle) ?: "",
            onValueChange = {},
            readOnly = true,
            placeholder = hintText?.let { { AppText.BodyMedium(it) } },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            shape = RoundedCornerShape(borderRadius),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = focusedBorderColor ?: MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = borderColor
            ),
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { AppText.BodyMedium(buildTitle(item)) },
                    onClick = {
                        selectedItem = item
                        expanded = false
                        onChanged?.invoke(item)
                    }
                )
            }
        }
    }
}
