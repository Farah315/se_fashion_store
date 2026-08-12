package com.fara7.se_fashion_store.presentation.screens.register

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.screens.login.SocialButton
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.*

@Composable
fun RegisterScreen(
    viewModel:         AuthViewModel,
    onRegisterSuccess: () -> Unit,
    onLogin:           () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var email    by remember { mutableStateOf("") }
    var phone    by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val uiState  by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) {
            viewModel.resetState()
            onRegisterSuccess()
        }
    }

    Column(
        modifier            = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Default.Checkroom, null,
            tint     = Primary,
            modifier = Modifier.size(64.dp).padding(top = 48.dp)
        )
        BrandWordmark(fontSize = 30.sp, modifier = Modifier.padding(top = 4.dp, bottom = 32.dp))

        Text("Hi !", style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.fillMaxWidth())
        Text(
            "Sign up, Register your account",
            style    = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.fillMaxWidth().padding(top = 2.dp, bottom = 20.dp)
        )

        FashionTextField(fullName, { fullName = it }, "Enter your full name", Icons.Default.Person)

        FashionTextField(
            email, { email = it }, "Enter your E-mail", Icons.Default.Email,
            modifier = Modifier.padding(top = 12.dp)
        )

        FashionTextField(
            phone, { phone = it }, "Enter your phone number", Icons.Default.Phone,
            modifier = Modifier.padding(top = 12.dp)
        )

        FashionTextField(
            value         = password,
            onValueChange = { password = it },
            placeholder   = "Enter your Password",
            leadingIcon   = Icons.Default.Lock,
            isPassword    = true,
            modifier      = Modifier.padding(top = 12.dp, bottom = 20.dp)
        )

        if (uiState is AuthUiState.Error) {
            Text(
                (uiState as AuthUiState.Error).message,
                color = ErrorColor, fontSize = 13.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        PrimaryButton(
            "Sign Up",
            { viewModel.register(fullName, email, phone, password) },
            isLoading = uiState is AuthUiState.Loading
        )

        Row(
            modifier          = Modifier.padding(vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(modifier = Modifier.weight(1f), color = DividerColor)
            Text("  or  ", color = TextSecondary, fontSize = 13.sp)
            HorizontalDivider(modifier = Modifier.weight(1f), color = DividerColor)
        }

        Text("Login With", color = TextSecondary, fontSize = 13.sp)

        Row(
            modifier              = Modifier.padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SocialButton("F", Color(0xFF1877F2))
            SocialButton("G", Color(0xFFDB4437))
            SocialButton("A", Color.Black)
        }

        Row(modifier = Modifier.padding(top = 24.dp, bottom = 24.dp)) {
            Text("Already have account? ", color = TextSecondary, fontSize = 13.sp)
            Text(
                "Login",
                color = Primary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable { onLogin() }
            )
        }
    }
}
