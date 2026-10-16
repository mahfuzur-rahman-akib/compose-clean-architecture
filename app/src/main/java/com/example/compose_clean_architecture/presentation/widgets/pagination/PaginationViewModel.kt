package com.example.compose_clean_architecture.presentation.widgets.pagination

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose_clean_architecture.core.error.ResponseError
import com.example.compose_clean_architecture.core.state_status.BaseStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class PaginationViewModel<T, P>(
    val initialParams: P
) : ViewModel() {

    private val _state = MutableStateFlow(
        PaginationState<T, P>(
            pagination = PaginationList.empty(),
            params = initialParams,
            status = BaseStatus.Initial
        )
    )
    val state: StateFlow<PaginationState<T, P>> = _state.asStateFlow()

    val params: P get() = state.value.params

    private var isRequestActive = false

    abstract suspend fun fetchData(limit: Int, offset: Int): List<T>

    fun fetch() = executeFetch(isRefresh = false)

    fun refresh() = executeFetch(isRefresh = true)

    fun setParams(params: P, refresh: Boolean = true) {
        _state.update { it.copy(params = params) }
        if (refresh) refresh()
    }

    fun patchParams(updater: (P) -> P, refresh: Boolean = true) {
        setParams(updater(state.value.params), refresh)
    }

    fun reset() {
        _state.value = PaginationState(
            pagination = PaginationList.empty(),
            params = initialParams,
            status = BaseStatus.Initial
        )
    }

    private fun executeFetch(isRefresh: Boolean) {
        val pagination = state.value.pagination

        if (isRequestActive) return
        if (!isRefresh && (pagination.isLoadingMore || !pagination.hasMore)) return

        isRequestActive = true
        val offset = if (isRefresh) 0 else pagination.items.size

        _state.update {
            it.copy(
                status = if (isRefresh) BaseStatus.Loading else it.status,
                pagination = pagination.copy(isLoadingMore = !isRefresh)
            )
        }

        viewModelScope.launch {
            try {
                val result = fetchData(pagination.limit, offset)
                val updatedItems = if (isRefresh) result else pagination.items + result

                _state.update {
                    it.copy(
                        pagination = pagination.copy(
                            items = updatedItems,
                            offset = updatedItems.size,
                            hasMore = result.size >= pagination.limit,
                            isLoadingMore = false
                        ),
                        status = BaseStatus.Success(Unit)
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        status = BaseStatus.Failure(ResponseError.from(e)),
                        pagination = pagination.copy(isLoadingMore = false)
                    )
                }
            } finally {
                isRequestActive = false
            }
        }
    }
}
