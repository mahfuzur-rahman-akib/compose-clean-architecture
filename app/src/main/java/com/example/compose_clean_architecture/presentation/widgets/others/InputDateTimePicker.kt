package com.example.compose_clean_architecture.presentation.widgets.others

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Icon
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import com.example.compose_clean_architecture.core.constants.AppConstant
import com.example.compose_clean_architecture.presentation.components.AppText
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun InputDateTimePicker(
    hintText: String,
    modifier: Modifier = Modifier,
    initialDate: Date? = null,
    onDateSelected: ((Date?) -> Unit)? = null,
    dateOnly: Boolean = false,
    enabled: Boolean = true,
    fillColor: Color = Color(0xFFF1F3FC),
    radius: Dp = AppConstant.borderRadius12,
    activeBorderColor: Color? = null
) {
    val context = LocalContext.current
    var selectedDate by remember(initialDate) { mutableStateOf(initialDate) }

    val dateFormat = remember(dateOnly) {
        if (dateOnly) SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        else SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    }

    fun openPicker() {
        if (!enabled) return
        val calendar = Calendar.getInstance()
        selectedDate?.let { calendar.time = it }

        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                calendar.set(Calendar.YEAR, year)
                calendar.set(Calendar.MONTH, month)
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                if (dateOnly) {
                    val result = calendar.time
                    selectedDate = result
                    onDateSelected?.invoke(result)
                } else {
                    TimePickerDialog(
                        context,
                        { _, hourOfDay, minute ->
                            calendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
                            calendar.set(Calendar.MINUTE, minute)
                            val result = calendar.time
                            selectedDate = result
                            onDateSelected?.invoke(result)
                        },
                        calendar.get(Calendar.HOUR_OF_DAY),
                        calendar.get(Calendar.MINUTE),
                        true
                    ).show()
                }
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    OutlinedTextField(
        value = selectedDate?.let { dateFormat.format(it) } ?: "",
        onValueChange = {},
        readOnly = true,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .clickable(enabled = enabled) { openPicker() },
        placeholder = { AppText.BodyMedium(hintText) },
        trailingIcon = {
            Icon(
                imageVector = Icons.Default.CalendarMonth,
                contentDescription = "Select Date",
                modifier = Modifier.clickable(enabled = enabled) { openPicker() }
            )
        },
        shape = RoundedCornerShape(radius),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = fillColor,
            unfocusedContainerColor = fillColor,
            focusedBorderColor = activeBorderColor ?: MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = Color.Transparent
        )
    )
}
