package com.example.compose_clean_architecture.presentation.screens.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.compose_clean_architecture.core.utils.AppScreen
import com.example.compose_clean_architecture.presentation.components.AppText
import com.example.compose_clean_architecture.presentation.widgets.app_bar.CustomAppBar
import com.example.compose_clean_architecture.presentation.widgets.others.InputDateRangePicker
import com.example.compose_clean_architecture.presentation.widgets.others.InputDateTimePicker
import java.util.Date

class DateTimeShowcaseScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        DateTimeShowcaseContent()
    }
}

@Composable
private fun DateTimeShowcaseContent() {
    val navigator = LocalNavigator.currentOrThrow

    var selectedDateTime by remember { mutableStateOf<Date?>(null) }
    var selectedDateOnly by remember { mutableStateOf<Date?>(null) }

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Date & Time Pickers",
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
                AppText.TitleMediumBold("Date & Time Picker")
                InputDateTimePicker(
                    hintText = "Select Date & Time",
                    initialDate = selectedDateTime,
                    onDateSelected = { selectedDateTime = it }
                )
            }

            item {
                AppText.TitleMediumBold("Date Only Picker")
                InputDateTimePicker(
                    hintText = "Select Birth Date",
                    dateOnly = true,
                    initialDate = selectedDateOnly,
                    onDateSelected = { selectedDateOnly = it }
                )
            }

            item {
                AppText.TitleMediumBold("Date Range Picker")
                InputDateRangePicker(
                    hintText = "Select Start & End Date"
                )
            }
        }
    }
}
