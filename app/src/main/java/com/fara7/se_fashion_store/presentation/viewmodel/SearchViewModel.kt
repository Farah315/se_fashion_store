package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.domain.model.Product
import com.fara7.se_fashion_store.domain.usecase.GetWishlistUseCase
import com.fara7.se_fashion_store.domain.usecase.SearchProductsUseCase
import com.fara7.se_fashion_store.domain.usecase.ToggleWishlistUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class SearchUiState(
    val query:    String        = "",
    val products: List<Product> = emptyList(),
    val isLoading:Boolean       = false
)

class SearchViewModel(
    private val searchProductsUseCase: SearchProductsUseCase,
    private val getWishlistUseCase:    GetWishlistUseCase,
    private val toggleWishlistUseCase: ToggleWishlistUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private var wishlistIds: Set<Int> = emptySet()

    init {
        // Keep a live snapshot of the wishlist so results are re-tagged
        // immediately whenever the wishlist changes.
        viewModelScope.launch {
            getWishlistUseCase().collect { wishlist ->
                wishlistIds = wishlist.map { it.id }.toSet()
                _uiState.value = _uiState.value.copy(
                    products = _uiState.value.products.map { it.copy(isWishlisted = it.id in wishlistIds) }
                )
            }
        }
    }

    fun search(query: String) {
        _uiState.value = _uiState.value.copy(query = query)
        if (query.isBlank()) { _uiState.value = _uiState.value.copy(products = emptyList()); return }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val results = searchProductsUseCase(query).map { it.copy(isWishlisted = it.id in wishlistIds) }
            _uiState.value = _uiState.value.copy(products = results, isLoading = false)
        }
    }

    // Bug fix: SearchScreen previously wired this to an empty {} lambda,
    // so the heart button on search results did nothing at all.
    fun toggleWishlist(product: Product) = viewModelScope.launch {
        toggleWishlistUseCase(product)
    }
}
