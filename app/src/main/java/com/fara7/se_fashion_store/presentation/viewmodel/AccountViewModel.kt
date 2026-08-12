package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.domain.model.Order
import com.fara7.se_fashion_store.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class AccountViewModel(
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val logoutUseCase:         LogoutUseCase,
    private val getOrdersUseCase:      GetOrdersUseCase
) : ViewModel() {

    val currentUser get() = getCurrentUserUseCase()

    val orders: StateFlow<List<Order>> = getOrdersUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun logout() = viewModelScope.launch { logoutUseCase() }
}
