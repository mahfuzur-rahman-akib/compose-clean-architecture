package com.example.compose_clean_architecture.presentation.screens.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.compose_clean_architecture.core.utils.AppScreen
import com.example.compose_clean_architecture.presentation.components.AppText
import com.example.compose_clean_architecture.presentation.widgets.animation.WidgetSwiper
import com.example.compose_clean_architecture.presentation.widgets.app_bar.CustomAppBar
import com.example.compose_clean_architecture.presentation.widgets.buttons.PrimaryButton
import com.example.compose_clean_architecture.presentation.widgets.internet_checker.InternetOverlay
import com.example.compose_clean_architecture.presentation.widgets.others.CustomCheckbox
import com.example.compose_clean_architecture.presentation.widgets.others.InkWidget
import com.example.compose_clean_architecture.presentation.widgets.others.WebViewVoyagerScreen

class MiscShowcaseScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        MiscShowcaseContent()
    }
}

@Composable
private fun MiscShowcaseContent() {
    val navigator = LocalNavigator.currentOrThrow

    var isInitialSwiperState by remember { mutableStateOf(true) }
    var mockHasInternet by remember { mutableStateOf(true) }
    var inkInteractionText by remember { mutableStateOf("Tap, Double Tap or Long Press below") }

    InternetOverlay(hasInternet = mockHasInternet) {
        Scaffold(
            topBar = {
                CustomAppBar(
                    title = "Misc Showcase",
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
                    AppText.TitleMediumBold("WidgetSwiper Animation")
                    PrimaryButton(
                        title = "Toggle Swiper View",
                        onPressed = { isInitialSwiperState = !isInitialSwiperState }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    WidgetSwiper(
                        isInitial = isInitialSwiperState,
                        initialChild = {
                            AppText.HeadlineMedium("View A (Initial Content)")
                        },
                        secondChild = {
                            AppText.HeadlineMedium("View B (Swapped Content)", color = MaterialTheme.colorScheme.primary)
                        }
                    )
                }

                item {
                    AppText.TitleMediumBold("InkWidget (Tap Gestures)")
                    InkWidget(
                        backgroundColor = MaterialTheme.colorScheme.primaryContainer,
                        borderColor = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(12.dp),
                        onTap = { inkInteractionText = "Single Tapped!" },
                        onDoubleTap = { inkInteractionText = "Double Tapped!!" },
                        onLongPress = { inkInteractionText = "Long Pressed!!!" },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            AppText.BodyLargeBold(inkInteractionText)
                        }
                    }
                }

                item {
                    AppText.TitleMediumBold("Internet Connection Banner Overlay")
                    CustomCheckbox(
                        checked = !mockHasInternet,
                        onCheckedChange = { mockHasInternet = !it },
                        text = "Simulate Network Loss"
                    )
                }

                item {
                    AppText.TitleMediumBold("WebView Component")
                    PrimaryButton(
                        title = "Open Android Developer Documentation in WebView",
                        onPressed = {
                            navigator.push(
                                WebViewVoyagerScreen(
                                    url = "https://developer.android.com",
                                    appbarTitle = "Android Developers"
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}
