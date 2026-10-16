package com.example.compose_clean_architecture.presentation.screens.showcase

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.SmartButton
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.compose_clean_architecture.core.utils.AppScreen
import com.example.compose_clean_architecture.presentation.components.AppText
import com.example.compose_clean_architecture.presentation.screens.post.CreatePostScreen
import com.example.compose_clean_architecture.presentation.widgets.app_bar.CustomAppBar

data class ShowcaseCategory(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val targetScreen: Screen
)

class ComponentShowcaseScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        ComponentShowcaseContent()
    }
}

@Composable
private fun ComponentShowcaseContent() {
    val navigator = LocalNavigator.currentOrThrow

    val categories = listOf(
        ShowcaseCategory(
            title = "POST API (Create Post Demo)",
            description = "POST jsonplaceholder.typicode.com/posts with title, body, userId",
            icon = Icons.AutoMirrored.Filled.Send,
            targetScreen = CreatePostScreen()
        ),
        ShowcaseCategory(
            title = "Typography & Theme",
            description = "AppText styles (Display, Headline, Title, Label, Body)",
            icon = Icons.Default.TextFields,
            targetScreen = TextAndThemeShowcaseScreen()
        ),
        ShowcaseCategory(
            title = "Buttons",
            description = "PrimaryButton & TimeLapseButton interactive states",
            icon = Icons.Default.SmartButton,
            targetScreen = ButtonShowcaseScreen()
        ),
        ShowcaseCategory(
            title = "Input Fields",
            description = "AppTextField (Email, Password, Search, Phone, Number)",
            icon = Icons.Default.Edit,
            targetScreen = InputFieldsShowcaseScreen()
        ),
        ShowcaseCategory(
            title = "Selectables & Dropdown",
            description = "CustomCheckbox, CustomRadioButton, DropdownField",
            icon = Icons.Default.CheckBox,
            targetScreen = SelectablesShowcaseScreen()
        ),
        ShowcaseCategory(
            title = "Date & Time Pickers",
            description = "InputDateTimePicker & InputDateRangePicker",
            icon = Icons.Default.CalendarMonth,
            targetScreen = DateTimeShowcaseScreen()
        ),
        ShowcaseCategory(
            title = "Dialogs & Modal Sheets",
            description = "AppUpdateDialog, AppMaintenanceDialog, CustomBottomModalSheet",
            icon = Icons.Default.Info,
            targetScreen = DialogsAndSheetsShowcaseScreen()
        ),
        ShowcaseCategory(
            title = "Containers, Swiper & Overlay",
            description = "InkWidget, WidgetSwiper, InternetOverlay, WebViewScreen",
            icon = Icons.Default.Layers,
            targetScreen = MiscShowcaseScreen()
        )
    )

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Component Catalog",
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categories) { category ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navigator.push(category.targetScreen) },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = category.icon,
                            contentDescription = category.title,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(end = 16.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            AppText.TitleMediumBold(text = category.title)
                            AppText.BodySmall(
                                text = category.description,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Navigate",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
