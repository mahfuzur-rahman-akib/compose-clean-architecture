package com.example.compose_clean_architecture.presentation.widgets.pagination

data class PaginationList<T>(
    val items: List<T> = emptyList(),
    val limit: Int = 10,
    val offset: Int = 0,
    val hasMore: Boolean = true,
    val isLoadingMore: Boolean = false
) {
    companion object {
        fun <T> empty(limit: Int = 10): PaginationList<T> {
            return PaginationList(
                items = emptyList(),
                limit = limit,
                offset = 0,
                hasMore = true,
                isLoadingMore = false
            )
        }
    }

    fun append(newItems: List<T>): PaginationList<T> {
        val updatedItems = items + newItems
        return copy(
            items = updatedItems,
            offset = updatedItems.size,
            hasMore = newItems.size >= limit,
            isLoadingMore = false
        )
    }
}
