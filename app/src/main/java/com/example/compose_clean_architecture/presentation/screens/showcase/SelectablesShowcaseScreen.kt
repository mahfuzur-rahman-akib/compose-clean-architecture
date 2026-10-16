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
import com.example.compose_clean_architecture.presentation.widgets.others.CustomCheckbox
import com.example.compose_clean_architecture.presentation.widgets.others.CustomRadioButton
import com.example.compose_clean_architecture.presentation.widgets.others.DropdownField

class SelectablesShowcaseScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        SelectablesShowcaseContent()
    }
}

@Composable
private fun SelectablesShowcaseContent() {
    val navigator = LocalNavigator.currentOrThrow

    var isTermsChecked by remember { mutableStateOf(false) }
    var isNotificationChecked by remember { mutableStateOf(true) }

    var selectedRole by remember { mutableStateOf("User") }
    val roles = listOf("Admin", "User", "Manager", "Guest")

    var selectedCountry by remember { mutableStateOf<String?>(null) }
    val countries = listOf("United States", "Canada", "Germany", "Japan", "Australia", "Brazil")

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Selectables & Dropdown",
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
                AppText.TitleMediumBold("CustomCheckbox")
                CustomCheckbox(
                    checked = isTermsChecked,
                    onCheckedChange = { isTermsChecked = it },
                    text = "I accept Terms & Conditions"
                )
                CustomCheckbox(
                    checked = isNotificationChecked,
                    onCheckedChange = { isNotificationChecked = it },
                    text = "Enable Push Notifications"
                )
            }

            item {
                AppText.TitleMediumBold("CustomRadioButton")
                roles.forEach { role ->
                    CustomRadioButton(
                        value = role,
                        selectedValue = selectedRole,
                        onSelect = { selectedRole = it },
                        title = role
                    )
                }
            }

            item {
                AppText.TitleMediumBold("DropdownField")
                DropdownField(
                    items = countries,
                    buildTitle = { it },
                    value = selectedCountry,
                    hintText = "Select Country",
                    onChanged = { selectedCountry = it }
                )
                if (selectedCountry != null) {
                    AppText.BodyMedium("Selected Country: $selectedCountry")
                }
            }
        }
    }
}
