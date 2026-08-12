package com.fara7.se_fashion_store.presentation.screens.forgot

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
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
fun ForgotPasswordScreen(
    viewModel:  AuthViewModel,
    onCodeSent: (String) -> Unit,
    onBack:     () -> Unit
) {
    var email   by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) {
            viewModel.resetState()
            onCodeSent(email)
        }
    }

    Column(Modifier.fillMaxSize().background(Color.White)) {
        FashionTopBar("Forget your password", onBack = onBack)

        Column(Modifier.padding(horizontal = 24.dp)) {
            Text(
                "Forget your password !",
                style    = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(top = 28.dp)
            )
            Text(
                "Don't worry, Enter your e-mail to send a verification code.",
                color    = TextSecondary,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
            )

            FashionTextField(email, { email = it }, "Enter your E-mail", Icons.Default.Email)

            PrimaryButton(
                text      = "Send a verification code",
                onClick   = { viewModel.sendVerificationCode(email) },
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
