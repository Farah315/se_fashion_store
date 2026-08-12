package com.fara7.se_fashion_store.presentation.screens.verification

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.*

@Composable
fun VerificationScreen(
    viewModel:  AuthViewModel,
    email:      String,
    onVerified: () -> Unit,
    onBack:     () -> Unit
) {
    val codeLength = 6
    var code    by remember { mutableStateOf(List(codeLength) { "" }) }
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) {
            viewModel.resetState()
            onVerified()
        }
    }

    Column(Modifier.fillMaxSize().background(Color.White)) {
        FashionTopBar("Verification", onBack = onBack)

        Column(Modifier.padding(horizontal = 24.dp)) {
            Text(
                "Enter the Verification code that was sent to your e-mail.",
                color    = TextSecondary,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 28.dp, bottom = 24.dp)
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(codeLength) { index ->
                    OutlinedTextField(
                        value         = code[index],
                        onValueChange = { v ->
                            if (v.length <= 1 && v.all { it.isDigit() })
                                code = code.toMutableList().also { it[index] = v }
                        },
                        modifier    = Modifier.weight(1f).aspectRatio(1f),
                        singleLine  = true,
                        textStyle   = LocalTextStyle.current.copy(
                            textAlign  = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            fontSize   = 18.sp
                        ),
                        shape            = RoundedCornerShape(10.dp),
                        keyboardOptions  = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors           = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor      = Primary,
                            unfocusedContainerColor = SurfaceColor
                        )
                    )
                }
            }

            PrimaryButton(
                text      = "Verify",
                onClick   = { viewModel.verifyCode(code.joinToString("")) },
                isLoading = uiState is AuthUiState.Loading,
                modifier  = Modifier.padding(top = 24.dp)
            )

            TextButton(
                onClick  = { viewModel.sendVerificationCode(email) },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ) {
                Text("Resend code", color = TextSecondary)
            }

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
