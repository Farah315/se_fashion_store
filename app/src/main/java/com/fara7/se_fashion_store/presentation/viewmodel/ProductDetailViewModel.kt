package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.data.local.FakeDataSource
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ProductDetailUiState(
    val isLoading:    Boolean       = true,
    val product:      Product?      = null,
    val selectedSize: String        = "",
    val selectedColor:String        = "",
    val quantity:     Int           = 1,
    val isWishlisted: Boolean       = false,
    val reviews:      List<Review>  = emptyList(),
    val isAddedToCart:Boolean       = false,
    val error:        String?       = null
)

class ProductDetailViewModel(
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val addToCartUseCase:      AddToCartUseCase,
    private val toggleWishlistUseCase: ToggleWishlistUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductDetailUiState())
    val uiState: StateFlow<ProductDetailUiState> = _uiState.asStateFlow()

    fun loadProduct(productId: Int) = viewModelScope.launch {
        _uiState.value = _uiState.value.copy(isLoading = true)
        val product = getProductByIdUseCase(productId)
        _uiState.value = _uiState.value.copy(
            isLoading    = false,
            product      = product,
            selectedSize = product?.sizes?.firstOrNull() ?: "",
            selectedColor= product?.colors?.firstOrNull() ?: "",
            isWishlisted = product?.isWishlisted ?: false,
            reviews      = FakeDataSource.reviews
        )
    }

    fun selectSize(size: String)   { _uiState.value = _uiState.value.copy(selectedSize  = size) }
    fun selectColor(color: String) { _uiState.value = _uiState.value.copy(selectedColor = color) }

    fun addToCart() = viewModelScope.launch {
        val s = _uiState.value
        val p = s.product ?: return@launch
        addToCartUseCase(CartItem(p, s.quantity, s.selectedSize, s.selectedColor))
        _uiState.value = _uiState.value.copy(isAddedToCart = true)
    }

    fun toggleWishlist() = viewModelScope.launch {
        val p = _uiState.value.product ?: return@launch
        toggleWishlistUseCase(p)
        _uiState.value = _uiState.value.copy(isWishlisted = !_uiState.value.isWishlisted)
    }

    fun dismissAddedToCart() { _uiState.value = _uiState.value.copy(isAddedToCart = false) }
}
