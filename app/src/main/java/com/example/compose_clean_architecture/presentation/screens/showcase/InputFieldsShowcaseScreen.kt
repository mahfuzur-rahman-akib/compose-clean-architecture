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
import com.example.compose_clean_architecture.presentation.widgets.input_widget.AppTextField
import com.example.compose_clean_architecture.presentation.widgets.input_widget.AppTextFieldType

class InputFieldsShowcaseScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        InputFieldsShowcaseContent()
    }
}

@Composable
private fun InputFieldsShowcaseContent() {
    val navigator = LocalNavigator.currentOrThrow

    var emailText by remember { mutableStateOf("") }
    var passwordText by remember { mutableStateOf("") }
    var searchText by remember { mutableStateOf("") }
    var phoneText by remember { mutableStateOf("") }
    var numberText by remember { mutableStateOf("") }
    var counterText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Input Fields Showcase",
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
                AppText.TitleMediumBold("Email Input Field")
                AppTextField(
                    value = emailText,
                    onValueChange = { emailText = it },
                    hint = "enter.email@example.com",
                    label = "Email",
                    textFieldType = AppTextFieldType.EMAIL
                )
            }

            item {
                AppText.TitleMediumBold("Password Input Field")
                AppTextField(
                    value = passwordText,
                    onValueChange = { passwordText = it },
                    hint = "Enter password",
                    label = "Password",
                    textFieldType = AppTextFieldType.PASSWORD
                )
            }

            item {
                AppText.TitleMediumBold("Search Input Field")
                AppTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    hint = "Search users, posts...",
                    textFieldType = AppTextFieldType.SEARCH
                )
            }

            item {
                AppText.TitleMediumBold("Phone Number Field")
                AppTextField(
                    value = phoneText,
                    onValueChange = { phoneText = it },
                    hint = "+1 234 567 8900",
                    label = "Phone",
                    textFieldType = AppTextFieldType.PHONE
                )
            }

            item {
                AppText.TitleMediumBold("Numeric Input Field")
                AppTextField(
                    value = numberText,
                    onValueChange = { numberText = it },
                    hint = "Enter amount or age",
                    label = "Number",
                    textFieldType = AppTextFieldType.NUMBER
                )
            }

            item {
                AppText.TitleMediumBold("Counter & Max Length (Max 50)")
                AppTextField(
                    value = counterText,
                    onValueChange = { counterText = it },
                    hint = "Type message...",
                    showCounter = true,
                    maxLength = 50,
                    maxLines = 3
                )
            }

            item {
                AppText.TitleMediumBold("Error State Example")
                AppTextField(
                    value = "invalid-email",
                    onValueChange = {},
                    hint = "Enter email",
                    errorMessage = "Please enter a valid email address!"
                )
            }
        }
    }
}
