package com.example.compose_clean_architecture.presentation.widgets.pagination

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PaginationView(
    hasMore: Boolean,
    isLoadingMore: Boolean,
    onFetchMore: () -> Unit,
    modifier: Modifier = Modifier,
    lazyListState: LazyListState = rememberLazyListState(),
    threshold: Int = 2,
    content: @Composable (LazyListState) -> Unit
) {
    val shouldFetchMore by remember {
        derivedStateOf {
            val totalItemsNumber = lazyListState.layoutInfo.totalItemsCount
            val lastVisibleItemIndex = (lazyListState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0) + 1
            hasMore && !isLoadingMore && (lastVisibleItemIndex >= totalItemsNumber - threshold)
        }
    }

    LaunchedEffect(shouldFetchMore) {
        if (shouldFetchMore) {
            onFetchMore()
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        content(lazyListState)

        if (isLoadingMore) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}
