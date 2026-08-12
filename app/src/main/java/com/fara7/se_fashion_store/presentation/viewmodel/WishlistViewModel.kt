package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class WishlistViewModel(
    private val getWishlistUseCase:    GetWishlistUseCase,
    private val toggleWishlistUseCase: ToggleWishlistUseCase,
    private val addToCartUseCase:      AddToCartUseCase
) : ViewModel() {

    val wishlistItems: StateFlow<List<Product>> = getWishlistUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun removeFromWishlist(product: Product) = viewModelScope.launch {
        toggleWishlistUseCase(product)
    }

    fun addToCart(product: Product) = viewModelScope.launch {
        addToCartUseCase(
            CartItem(
                product       = product,
                quantity      = 1,
                selectedSize  = product.sizes.firstOrNull() ?: "M",
                selectedColor = product.colors.firstOrNull() ?: "#000000"
            )
        )
    }
}
