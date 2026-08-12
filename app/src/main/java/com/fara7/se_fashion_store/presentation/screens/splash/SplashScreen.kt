package com.fara7.se_fashion_store.presentation.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fara7.se_fashion_store.presentation.components.BrandWordmark
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.AuthViewModel
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel

@Composable
fun SplashScreen(onNavigate: (Boolean) -> Unit) {
    val vm: AuthViewModel = koinViewModel()

    LaunchedEffect(Unit) {
        delay(1800)
        onNavigate(vm.isLoggedIn)
    }

    Box(
        modifier          = Modifier.fillMaxSize().background(Color.White),
        contentAlignment  = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector        = Icons.Default.Checkroom,
                contentDescription = null,
                tint               = Primary,
                modifier           = Modifier.size(80.dp)
            )
            BrandWordmark(fontSize = 38.sp, modifier = Modifier.padding(top = 8.dp))
        }
    }
}
