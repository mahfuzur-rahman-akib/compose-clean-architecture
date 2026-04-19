package com.example.compose_clean_architecture.core.constants

import androidx.activity.compose.LocalActivity
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen

abstract class AppScreen : Screen {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    @Composable
    override fun Content() {
        val activity = LocalActivity.current
        if (activity != null) {
            val windowSize = calculateWindowSizeClass(activity)
            RenderLayout(windowSize.widthSizeClass)
        } else {
            BuildCompact()
        }
    }

    @Composable
    private fun RenderLayout(windowSize: WindowWidthSizeClass) {
        when (windowSize) {
            WindowWidthSizeClass.Compact -> BuildCompact()
            WindowWidthSizeClass.Medium -> BuildTablet()
            WindowWidthSizeClass.Expanded -> BuildDesktop()
        }
    }

    @Composable
    abstract fun BuildCompact()

    @Composable
    open fun BuildTablet() {
        BuildCompact()
    }

    @Composable
    open fun BuildDesktop() {
        BuildTablet()
    }
}
