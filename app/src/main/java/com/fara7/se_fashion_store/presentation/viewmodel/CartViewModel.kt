package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.domain.model.CartItem
import com.fara7.se_fashion_store.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class CartUiState(
    val items:      List<CartItem> = emptyList(),
    val totalPrice: Double         = 0.0
)

class CartViewModel(
    private val getCartItemsUseCase:     GetCartItemsUseCase,
    private val removeFromCartUseCase:   RemoveFromCartUseCase,
    private val updateCartQuantityUseCase: UpdateCartQuantityUseCase
) : ViewModel() {

    val uiState: StateFlow<CartUiState> = getCartItemsUseCase()
        .map { items -> CartUiState(items, items.sumOf { it.totalPrice }) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CartUiState())

    fun removeItem(productId: Int) = viewModelScope.launch {
        removeFromCartUseCase(productId)
    }

    fun updateQuantity(productId: Int, quantity: Int) = viewModelScope.launch {
        updateCartQuantityUseCase(productId, quantity)
    }
}
