package com.example.compose_clean_architecture.presentation.screens.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.compose_clean_architecture.core.utils.AppScreen
import com.example.compose_clean_architecture.presentation.components.AppText
import com.example.compose_clean_architecture.presentation.widgets.app_bar.CustomAppBar
import com.example.compose_clean_architecture.presentation.widgets.buttons.PrimaryButton
import com.example.compose_clean_architecture.presentation.widgets.buttons.TimeLapseButton
import kotlinx.coroutines.delay

class ButtonShowcaseScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        ButtonShowcaseContent()
    }
}

@Composable
private fun ButtonShowcaseContent() {
    val navigator = LocalNavigator.currentOrThrow
    var clickCount by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Buttons Showcase",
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
                AppText.TitleMediumBold("PrimaryButton (Default)")
                PrimaryButton(
                    title = "Primary Button Action",
                    onPressed = {
                        delay(1500)
                        clickCount++
                    }
                )
            }

            item {
                AppText.TitleMediumBold("PrimaryButton (Custom Style)")
                PrimaryButton(
                    title = "Success Styled Button",
                    backgroundColor = Color(0xFF4CAF50),
                    titleColor = Color.White,
                    borderRadius = 24.dp,
                    onPressed = {
                        delay(1000)
                        clickCount++
                    }
                )
            }

            item {
                AppText.TitleMediumBold("PrimaryButton (Outlined Border)")
                PrimaryButton(
                    title = "Outlined Button",
                    backgroundColor = Color.Transparent,
                    borderColor = MaterialTheme.colorScheme.primary,
                    titleColor = MaterialTheme.colorScheme.primary,
                    onPressed = {
                        delay(800)
                        clickCount++
                    }
                )
            }

            item {
                AppText.TitleMediumBold("TimeLapseButton (Debounced 1 Sec)")
                TimeLapseButton(
                    onClick = { clickCount++ }
                ) {
                    AppText.BodyMedium("Debounced Tap Me (${clickCount} clicks)", color = Color.White)
                }
            }
        }
    }
}
