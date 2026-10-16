package com.example.compose_clean_architecture.presentation.widgets

import androidx.compose.runtime.Composable
import com.example.compose_clean_architecture.core.utils.DeviceType
import com.example.compose_clean_architecture.core.utils.getDeviceType

@Composable
fun ResponsiveScreen(
    compactContent: @Composable () -> Unit,
    tabletContent: @Composable () -> Unit = compactContent,
    desktopContent: @Composable () -> Unit = tabletContent
) {
    val deviceType = getDeviceType()
    when (deviceType) {
        DeviceType.MOBILE -> compactContent()
        DeviceType.TABLET -> tabletContent()
        DeviceType.DESKTOP -> desktopContent()
    }
}
