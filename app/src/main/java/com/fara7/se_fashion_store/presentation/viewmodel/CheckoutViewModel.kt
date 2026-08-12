package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class CheckoutUiState(
    val isLoading:           Boolean = false,
    val isSuccess:           Boolean = false,
    val selectedPaymentIndex:Int     = 0,
    val promoCode:           String  = "",
    val promoApplied:        Boolean = false,
    val error:               String? = null
)

class CheckoutViewModel(
    private val getCartItemsUseCase:  GetCartItemsUseCase,
    private val placeOrderUseCase:    PlaceOrderUseCase,
    private val getCurrentUserUseCase:GetCurrentUserUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CheckoutUiState())
    val uiState: StateFlow<CheckoutUiState> = _uiState.asStateFlow()

    val cartItems: StateFlow<List<CartItem>> = getCartItemsUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val currentUser: User? get() = getCurrentUserUseCase()

    fun selectPayment(index: Int) { _uiState.value = _uiState.value.copy(selectedPaymentIndex = index) }

    fun updatePromoCode(code: String) { _uiState.value = _uiState.value.copy(promoCode = code) }

    fun applyPromoCode() {
        _uiState.value = _uiState.value.copy(promoApplied = _uiState.value.promoCode == "FASHION10")
    }

    fun placeOrder() = viewModelScope.launch {
        val user = currentUser
        if (user == null) {
            _uiState.value = _uiState.value.copy(isLoading = false, error = "Please log in again to continue.")
            return@launch
        }
        val address = user.addresses.firstOrNull()
        if (address == null) {
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                error = "You don't have a saved delivery address yet. Please add one before checking out."
            )
            return@launch
        }

        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
        val items = cartItems.value
        val pm    = if (_uiState.value.selectedPaymentIndex == 0)
            PaymentMethod(0, PaymentType.CASH)
        else
            PaymentMethod(1, PaymentType.CREDIT_CARD, "1234", "01/26")

        val result = placeOrderUseCase(
            items, address, pm,
            if (_uiState.value.promoApplied) _uiState.value.promoCode else null
        )
        _uiState.value = _uiState.value.copy(
            isLoading = false,
            isSuccess = result.isSuccess,
            error     = result.exceptionOrNull()?.message
        )
    }
}
