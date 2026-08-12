package com.fara7.se_fashion_store.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fara7.se_fashion_store.domain.model.User
import com.fara7.se_fashion_store.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class AuthUiState {
    object Idle    : AuthUiState()
    object Loading : AuthUiState()
    data class Success(val user: User? = null) : AuthUiState()
    data class Error(val message: String)      : AuthUiState()
}

class AuthViewModel(
    private val loginUseCase:                LoginUseCase,
    private val registerUseCase:             RegisterUseCase,
    private val sendVerificationCodeUseCase: SendVerificationCodeUseCase,
    private val verifyCodeUseCase:           VerifyCodeUseCase,
    private val resetPasswordUseCase:        ResetPasswordUseCase,
    private val logoutUseCase:               LogoutUseCase,
    private val isLoggedInUseCase:           IsLoggedInUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    val isLoggedIn: Boolean get() = isLoggedInUseCase()

    fun login(email: String, password: String) = viewModelScope.launch {
        _uiState.value = AuthUiState.Loading
        _uiState.value = loginUseCase(email, password).fold(
            onSuccess = { AuthUiState.Success(it) },
            onFailure = { AuthUiState.Error(it.message ?: "Login failed") }
        )
    }

    fun register(fullName: String, email: String, phone: String, password: String) = viewModelScope.launch {
        _uiState.value = AuthUiState.Loading
        _uiState.value = registerUseCase(fullName, email, phone, password).fold(
            onSuccess = { AuthUiState.Success(it) },
            onFailure = { AuthUiState.Error(it.message ?: "Registration failed") }
        )
    }

    fun sendVerificationCode(email: String) = viewModelScope.launch {
        _uiState.value = AuthUiState.Loading
        _uiState.value = sendVerificationCodeUseCase(email).fold(
            onSuccess = { AuthUiState.Success() },
            onFailure = { AuthUiState.Error(it.message ?: "Failed to send code") }
        )
    }

    fun verifyCode(code: String) = viewModelScope.launch {
        _uiState.value = AuthUiState.Loading
        _uiState.value = verifyCodeUseCase(code).fold(
            onSuccess = { AuthUiState.Success() },
            onFailure = { AuthUiState.Error(it.message ?: "Invalid code") }
        )
    }

    fun resetPassword(newPassword: String) = viewModelScope.launch {
        _uiState.value = AuthUiState.Loading
        _uiState.value = resetPasswordUseCase(newPassword).fold(
            onSuccess = { AuthUiState.Success() },
            onFailure = { AuthUiState.Error(it.message ?: "Failed to reset password") }
        )
    }

    fun logout() = viewModelScope.launch { logoutUseCase() }

    fun resetState() { _uiState.value = AuthUiState.Idle }
}
