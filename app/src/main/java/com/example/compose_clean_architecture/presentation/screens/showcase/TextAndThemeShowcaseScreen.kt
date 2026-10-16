package com.example.compose_clean_architecture.presentation.screens.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.compose_clean_architecture.core.utils.AppScreen
import com.example.compose_clean_architecture.presentation.components.AppText
import com.example.compose_clean_architecture.presentation.widgets.app_bar.CustomAppBar

class TextAndThemeShowcaseScreen : AppScreen {

    @Composable
    override fun BuildCompact() {
        TextAndThemeContent()
    }
}

@Composable
private fun TextAndThemeContent() {
    val navigator = LocalNavigator.currentOrThrow

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Typography Showcase",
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
            item {
                Column {
                    AppText.LabelSmall("DISPLAY STYLES")
                    AppText.DisplayLarge("Display Large")
                    AppText.DisplayLargeBold("Display Large Bold")
                    AppText.DisplayMedium("Display Medium")
                    AppText.DisplayMediumBold("Display Medium Bold")
                    AppText.DisplaySmall("Display Small")
                    AppText.DisplaySmallBold("Display Small Bold")
                }
            }

            item { HorizontalDivider() }

            item {
                Column {
                    AppText.LabelSmall("HEADLINE STYLES")
                    AppText.HeadlineLarge("Headline Large")
                    AppText.HeadlineLargeBold("Headline Large Bold")
                    AppText.HeadlineMedium("Headline Medium")
                    AppText.HeadlineMediumBold("Headline Medium Bold")
                    AppText.HeadlineSmall("Headline Small")
                    AppText.HeadlineSmallBold("Headline Small Bold")
                }
            }

            item { HorizontalDivider() }

            item {
                Column {
                    AppText.LabelSmall("TITLE STYLES")
                    AppText.TitleLarge("Title Large")
                    AppText.TitleLargeBold("Title Large Bold")
                    AppText.TitleMedium("Title Medium")
                    AppText.TitleMediumBold("Title Medium Bold")
                    AppText.TitleSmall("Title Small")
                    AppText.TitleSmallBold("Title Small Bold")
                }
            }

            item { HorizontalDivider() }

            item {
                Column {
                    AppText.LabelSmall("BODY STYLES")
                    AppText.BodyLarge("Body Large - Clean Architecture Jetpack Compose")
                    AppText.BodyLargeBold("Body Large Bold")
                    AppText.BodyMedium("Body Medium - Flexible and re-usable components")
                    AppText.BodyMediumBold("Body Medium Bold")
                    AppText.BodySmall("Body Small - Additional details text")
                    AppText.BodySmallBold("Body Small Bold")
                }
            }

            item { HorizontalDivider() }

            item {
                Column {
                    AppText.LabelSmall("LABEL STYLES")
                    AppText.LabelLarge("Label Large")
                    AppText.LabelLargeBold("Label Large Bold")
                    AppText.LabelMedium("Label Medium")
                    AppText.LabelMediumBold("Label Medium Bold")
                    AppText.LabelSmall("Label Small")
                    AppText.LabelSmallBold("Label Small Bold")
                }
            }
        }
    }
}
