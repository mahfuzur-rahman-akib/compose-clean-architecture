package com.example.compose_clean_architecture.presentation.screens.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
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
import com.example.compose_clean_architecture.presentation.widgets.buttons.PrimaryButton
import com.example.compose_clean_architecture.presentation.widgets.custom_bottom_modal_sheet.CustomBottomModalSheet
import com.example.compose_clean_architecture.presentation.widgets.dialog.AppMaintenanceDialog
import com.example.compose_clean_architecture.presentation.widgets.dialog.AppUpdateDialog

class DialogsAndSheetsShowcaseScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        DialogsAndSheetsShowcaseContent()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DialogsAndSheetsShowcaseContent() {
    val navigator = LocalNavigator.currentOrThrow

    var showOptionalUpdate by remember { mutableStateOf(false) }
    var showForceUpdate by remember { mutableStateOf(false) }
    var showMaintenanceDialog by remember { mutableStateOf(false) }
    var showCustomBottomSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Dialogs & Modal Sheets",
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
                AppText.TitleMediumBold("Optional App Update Sheet")
                PrimaryButton(
                    title = "Trigger Optional Update",
                    onPressed = { showOptionalUpdate = true }
                )
            }

            item {
                AppText.TitleMediumBold("Force App Update Sheet")
                PrimaryButton(
                    title = "Trigger Force Update",
                    onPressed = { showForceUpdate = true }
                )
            }

            item {
                AppText.TitleMediumBold("Maintenance Alert Dialog")
                PrimaryButton(
                    title = "Trigger Maintenance Dialog",
                    onPressed = { showMaintenanceDialog = true }
                )
            }

            item {
                AppText.TitleMediumBold("Custom Bottom Modal Sheet")
                PrimaryButton(
                    title = "Trigger Custom Bottom Sheet",
                    onPressed = { showCustomBottomSheet = true }
                )
            }
        }

        if (showOptionalUpdate) {
            AppUpdateDialog(
                title = "Update Available",
                description = "A new version 2.0.0 is available with exciting features and bug fixes.",
                force = false,
                onDismissRequest = { showOptionalUpdate = false },
                onUpdate = { showOptionalUpdate = false }
            )
        }

        if (showForceUpdate) {
            AppUpdateDialog(
                title = "Critical Update Required",
                description = "Please update the app to continue using services.",
                force = true,
                onDismissRequest = {},
                onUpdate = { showForceUpdate = false }
            )
        }

        if (showMaintenanceDialog) {
            AppMaintenanceDialog(
                title = "Server Under Maintenance",
                description = "We are upgrading our backend system. Please try again in 1 hour.",
                onDismissRequest = { showMaintenanceDialog = false }
            )
        }

        if (showCustomBottomSheet) {
            CustomBottomModalSheet(
                onDismissRequest = { showCustomBottomSheet = false }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    AppText.HeadlineSmallBold("Custom Bottom Sheet")
                    Spacer(modifier = Modifier.height(12.dp))
                    AppText.BodyMedium("This is a flexible custom bottom modal sheet component built with Material 3 ModalBottomSheet.")
                    Spacer(modifier = Modifier.height(24.dp))
                    PrimaryButton(
                        title = "Close Sheet",
                        onPressed = { showCustomBottomSheet = false }
                    )
                }
            }
        }
    }
}
