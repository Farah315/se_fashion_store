package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class CategoryUiState(
    val isLoading:        Boolean        = true,
    val categories:       List<Category> = emptyList(),
    val products:         List<Product>  = emptyList(),
    val selectedGender:   Gender         = Gender.MEN,
    val selectedCategory: String         = ""
)

class CategoryViewModel(
    private val getCategoriesUseCase:       GetCategoriesUseCase,
    private val getProductsUseCase:         GetProductsUseCase,
    private val searchProductsUseCase:      SearchProductsUseCase,
    private val getProductByCategoryUseCase:GetProductByCategoryUseCase,
    private val getWishlistUseCase:         GetWishlistUseCase,
    private val toggleWishlistUseCase:      ToggleWishlistUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CategoryUiState())
    val uiState: StateFlow<CategoryUiState> = _uiState.asStateFlow()

    private var wishlistIds: Set<Int> = emptySet()

    init {
        loadCategories()
        loadAllProducts()
        observeWishlist()
    }

    private fun loadCategories() = viewModelScope.launch {
        getCategoriesUseCase().collect { cats ->
            _uiState.value = _uiState.value.copy(categories = cats, isLoading = false)
        }
    }

    private fun loadAllProducts() = viewModelScope.launch {
        getProductsUseCase().collect { products ->
            _uiState.value = _uiState.value.copy(products = tagWishlist(products))
        }
    }

    // Bug fix: keep a live snapshot of wishlist ids and re-tag whichever
    // product list is currently shown, so the heart icon here always
    // matches the real wishlist state instead of always showing "not saved".
    private fun observeWishlist() = viewModelScope.launch {
        getWishlistUseCase().collect { wishlist ->
            wishlistIds = wishlist.map { it.id }.toSet()
            _uiState.value = _uiState.value.copy(products = tagWishlist(_uiState.value.products))
        }
    }

    private fun tagWishlist(products: List<Product>): List<Product> =
        products.map { it.copy(isWishlisted = it.id in wishlistIds) }

    fun selectCategory(category: String) {
        _uiState.value = _uiState.value.copy(selectedCategory = category)
        viewModelScope.launch {
            if (category.isBlank()) {
                getProductsUseCase().collect { _uiState.value = _uiState.value.copy(products = tagWishlist(it)) }
            } else {
                getProductByCategoryUseCase(category).collect {
                    _uiState.value = _uiState.value.copy(products = tagWishlist(it))
                }
            }
        }
    }

    fun selectGender(gender: Gender) {
        _uiState.value = _uiState.value.copy(selectedGender = gender)
    }

    fun search(query: String) = viewModelScope.launch {
        val results = searchProductsUseCase(query)
        _uiState.value = _uiState.value.copy(products = tagWishlist(results))
    }

    fun toggleWishlist(product: Product) = viewModelScope.launch {
        toggleWishlistUseCase(product)
    }
}
