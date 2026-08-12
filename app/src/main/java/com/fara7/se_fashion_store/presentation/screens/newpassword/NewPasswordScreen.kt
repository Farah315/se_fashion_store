package com.fara7.se_fashion_store.presentation.screens.newpassword

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.*

@Composable
fun NewPasswordScreen(
    viewModel:       AuthViewModel,
    onPasswordReset: () -> Unit,
    onBack:          () -> Unit
) {
    var newPassword by remember { mutableStateOf("") }
    val uiState     by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) {
            viewModel.resetState()
            onPasswordReset()
        }
    }

    Column(Modifier.fillMaxSize().background(Color.White)) {
        FashionTopBar("New password", onBack = onBack)

        Column(Modifier.padding(horizontal = 24.dp)) {
            Text(
                "Enter new password for your e-mail",
                color    = TextSecondary,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 28.dp, bottom = 24.dp)
            )

            FashionTextField(
                value         = newPassword,
                onValueChange = { newPassword = it },
                placeholder   = "Enter your Password",
                leadingIcon   = Icons.Default.Lock,
                isPassword    = true
            )

            PrimaryButton(
                text      = "Confirm",
                onClick   = { viewModel.resetPassword(newPassword) },
                isLoading = uiState is AuthUiState.Loading,
                modifier  = Modifier.padding(top = 24.dp)
            )

            if (uiState is AuthUiState.Error) {
                Text(
                    (uiState as AuthUiState.Error).message,
                    color    = ErrorColor,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}
