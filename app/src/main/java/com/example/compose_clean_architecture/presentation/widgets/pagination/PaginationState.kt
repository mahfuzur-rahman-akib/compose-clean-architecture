package com.example.compose_clean_architecture.presentation.widgets.pagination

import com.example.compose_clean_architecture.core.state_status.BaseStatus

data class PaginationState<T, P>(
    val pagination: PaginationList<T> = PaginationList.empty(),
    val params: P,
    val status: BaseStatus<Unit> = BaseStatus.Initial
)
