package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class OffersViewModel(
    private val getOffersProductsUseCase: GetOffersProductsUseCase,
    private val getWishlistUseCase:       GetWishlistUseCase,
    private val toggleWishlistUseCase:    ToggleWishlistUseCase
) : ViewModel() {

    private val _selectedGender = MutableStateFlow(Gender.MEN)
    val selectedGender: StateFlow<Gender> = _selectedGender.asStateFlow()

    // Bug fix: combine with the live wishlist flow so the heart icon on
    // offer cards correctly reflects products already saved to the wishlist.
    val products: StateFlow<List<Product>> = combine(
        getOffersProductsUseCase(),
        _selectedGender,
        getWishlistUseCase()
    ) { products, gender, wishlist ->
        val wishlistIds = wishlist.map { it.id }.toSet()
        products
            .filter { it.gender == gender }
            .map { it.copy(isWishlisted = it.id in wishlistIds) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectGender(gender: Gender) { _selectedGender.value = gender }

    fun toggleWishlist(product: Product) = viewModelScope.launch {
        toggleWishlistUseCase(product)
    }
}
