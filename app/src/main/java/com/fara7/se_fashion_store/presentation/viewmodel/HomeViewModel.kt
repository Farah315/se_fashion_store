package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading:       Boolean       = true,
    val offers:          List<Offer>   = emptyList(),
    val categories:      List<Category> = emptyList(),
    val popularProducts: List<Product> = emptyList(),
    val forYouProducts:  List<Product> = emptyList(),
    val cartCount:       Int           = 0,
    val error:           String?       = null
)

class HomeViewModel(
    private val getOffersUseCase:        GetOffersUseCase,
    private val getCategoriesUseCase:    GetCategoriesUseCase,
    private val getPopularProductsUseCase: GetPopularProductsUseCase,
    private val getProductsUseCase:      GetProductsUseCase,
    private val getCartCountUseCase:     GetCartCountUseCase,
    private val getWishlistUseCase:      GetWishlistUseCase,
    private val toggleWishlistUseCase:   ToggleWishlistUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
        observeCartCount()
    }

    // Bug fix: previously popular/for-you products were loaded straight from
    // ProductRepository, which always returns isWishlisted = false, so the
    // heart icon on Home never reflected products actually saved to the
    // wishlist. Now we combine with the live wishlist flow and re-tag each
    // product every time either the product list or the wishlist changes.
    private fun loadData() = viewModelScope.launch {
        combine(
            getOffersUseCase(),
            getCategoriesUseCase(),
            getPopularProductsUseCase(),
            getProductsUseCase(),
            getWishlistUseCase()
        ) { offers, categories, popular, products, wishlist ->
            val wishlistIds = wishlist.map { it.id }.toSet()
            _uiState.value = _uiState.value.copy(
                isLoading       = false,
                offers          = offers,
                categories      = categories,
                popularProducts = popular.map { it.copy(isWishlisted = it.id in wishlistIds) },
                forYouProducts  = products.take(6).map { it.copy(isWishlisted = it.id in wishlistIds) }
            )
        }.collect()
    }

    private fun observeCartCount() = viewModelScope.launch {
        getCartCountUseCase().collect { count ->
            _uiState.value = _uiState.value.copy(cartCount = count)
        }
    }

    fun toggleWishlist(product: Product) = viewModelScope.launch {
        toggleWishlistUseCase(product)
    }
}
