package com.fara7.se_fashion_store.presentation.screens.ordersuccess

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*

@Composable
fun OrderSuccessScreen(
    onContinueShopping: () -> Unit,
    onTrackOrder:       () -> Unit
) {
    Column(
        modifier            = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // ── Success Icon ──────────────────────────────────────
        Box {
            Surface(
                shape    = CircleShape,
                color    = Primary.copy(alpha = 0.15f),
                modifier = Modifier.size(120.dp)
            ) {}
            Surface(
                shape    = CircleShape,
                color    = Secondary,
                modifier = Modifier.size(90.dp).align(Alignment.Center)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Default.Check,
                        null,
                        tint     = Color.White,
                        modifier = Modifier.size(44.dp)
                    )
                }
            }
        }

        Text(
            "Successful check out",
            color      = Primary,
            fontWeight = FontWeight.Bold,
            fontSize   = 20.sp,
            modifier   = Modifier.padding(top = 24.dp)
        )

        Text(
            "Order information will be sent in your email",
            color    = TextSecondary,
            fontSize = 14.sp,
            modifier = Modifier.padding(top = 8.dp)
        )

        PrimaryButton(
            text     = "Continue shopping",
            onClick  = onContinueShopping,
            modifier = Modifier.padding(top = 32.dp)
        )

        OutlinedPrimaryButton(
            text     = "Track your order",
            onClick  = onTrackOrder,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}
