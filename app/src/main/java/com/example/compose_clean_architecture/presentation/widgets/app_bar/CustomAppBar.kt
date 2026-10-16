package com.example.compose_clean_architecture.presentation.widgets.app_bar

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.example.compose_clean_architecture.core.constants.AppConstant
import com.example.compose_clean_architecture.presentation.components.AppText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar(
    modifier: Modifier = Modifier,
    title: String? = null,
    showBackIcon: Boolean = false,
    showSettingsIcon: Boolean = false,
    showNotificationIcon: Boolean = false,
    onBackIconTap: (() -> Unit)? = null,
    onSettingsTap: (() -> Unit)? = null,
    onNotificationTap: (() -> Unit)? = null,
    leading: (@Composable () -> Unit)? = null,
    actions: (@Composable RowScope.() -> Unit)? = null,
    actionSpacing: Dp = AppConstant.horizontalGap12,
    centerTitle: Boolean = false,
    backgroundColor: Color = MaterialTheme.colorScheme.background
) {
    TopAppBar(
        modifier = modifier,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = backgroundColor
        ),
        title = {
            if (title != null) {
                AppText.HeadlineSmall(
                    text = title,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        },
        navigationIcon = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (showBackIcon) {
                    IconButton(onClick = { onBackIconTap?.invoke() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                } else if (leading != null) {
                    leading()
                }
            }
        },
        actions = {
            if (actions != null) {
                actions()
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (showNotificationIcon) {
                        IconButton(onClick = { onNotificationTap?.invoke() }) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notifications"
                            )
                        }
                    }
                    if (showSettingsIcon) {
                        if (showNotificationIcon) Spacer(modifier = Modifier.width(actionSpacing))
                        IconButton(onClick = { onSettingsTap?.invoke() }) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Settings"
                            )
                        }
                    }
                }
            }
        }
    )
}
