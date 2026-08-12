package com.fara7.se_fashion_store.presentation.screens.checkout

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.CheckoutViewModel

@Composable
fun CheckoutScreen(
    viewModel:      CheckoutViewModel,
    onOrderSuccess: () -> Unit,
    onBack:         () -> Unit,
    onAddCard:      () -> Unit
) {
    val uiState   by viewModel.uiState.collectAsState()
    val cartItems by viewModel.cartItems.collectAsState()

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) onOrderSuccess()
    }

    val total      = cartItems.sumOf { it.totalPrice }
    val finalTotal = if (uiState.promoApplied) total * 0.9 else total

    Column(Modifier.fillMaxSize()) {
        FashionTopBar("Check out", onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // ── Delivery ──────────────────────────────────────
            Surface(color = SurfaceColor, shape = RoundedCornerShape(10.dp)) {
                Row(
                    modifier              = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, null, tint = Primary, modifier = Modifier.size(18.dp))
                        Text(
                            "delivery to - ${viewModel.currentUser?.addresses?.firstOrNull()?.fullAddress ?: "Cairo"}",
                            fontSize = 14.sp,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    Text("change", color = Primary, fontSize = 13.sp,
                        modifier = Modifier.clickable {})
                }
            }

            // ── Payment ───────────────────────────────────────
            Text(
                "Select payment method",
                fontWeight = FontWeight.SemiBold,
                fontSize   = 15.sp,
                modifier   = Modifier.padding(top = 16.dp, bottom = 10.dp)
            )
            Surface(color = SurfaceColor, shape = RoundedCornerShape(10.dp)) {
                Column {
                    PaymentOptionRow("Payment cash", 0, uiState.selectedPaymentIndex, viewModel::selectPayment)
                    HorizontalDivider(color = DividerColor, modifier = Modifier.padding(horizontal = 12.dp))
                    PaymentOptionRow("23*********", 1, uiState.selectedPaymentIndex, viewModel::selectPayment)
                    HorizontalDivider(color = DividerColor, modifier = Modifier.padding(horizontal = 12.dp))
                    Row(
                        modifier          = Modifier.fillMaxWidth().clickable { onAddCard() }.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Add, null, tint = Primary, modifier = Modifier.size(18.dp))
                        Text("Add new credit card", fontSize = 14.sp, modifier = Modifier.padding(start = 8.dp))
                    }
                }
            }

            // ── Promo ─────────────────────────────────────────
            Text(
                "Promo code",
                fontWeight = FontWeight.SemiBold,
                fontSize   = 15.sp,
                modifier   = Modifier.padding(top = 16.dp, bottom = 10.dp)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value         = uiState.promoCode,
                    onValueChange = { viewModel.updatePromoCode(it) },
                    modifier      = Modifier.weight(1f),
                    placeholder   = { Text("Enter promo code", color = TextSecondary, fontSize = 13.sp) },
                    singleLine    = true,
                    shape         = RoundedCornerShape(10.dp),
                    colors        = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = SurfaceColor,
                        unfocusedBorderColor    = Color.Transparent
                    )
                )
                Button(
                    onClick  = { viewModel.applyPromoCode() },
                    shape    = RoundedCornerShape(10.dp),
                    colors   = ButtonDefaults.buttonColors(containerColor = Primary),
                    modifier = Modifier.height(56.dp)
                ) {
                    Text("Apply", color = Color.White)
                }
            }

            if (uiState.promoApplied) {
                Text(
                    "✓ Promo code applied! 10% discount",
                    color    = Primary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            // ── Total ─────────────────────────────────────────
            Row(
                modifier              = Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("Total price :", color = TextSecondary)
                Text(
                    "${finalTotal.toInt()} EGP",
                    fontWeight = FontWeight.Bold,
                    fontSize   = 16.sp
                )
            }
        }

        // ── Bottom CTA ────────────────────────────────────────
        Column {
            HorizontalDivider(color = DividerColor)
            if (uiState.error != null) {
                Text(
                    uiState.error ?: "",
                    color    = ErrorColor,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            PrimaryButton(
                text      = "Continue",
                onClick   = { viewModel.placeOrder() },
                isLoading = uiState.isLoading,
                modifier  = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
private fun PaymentOptionRow(
    label:    String,
    index:    Int,
    selected: Int,
    onSelect: (Int) -> Unit
) {
    Row(
        modifier          = Modifier.fillMaxWidth().clickable { onSelect(index) }.padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected == index,
            onClick  = { onSelect(index) },
            colors   = RadioButtonDefaults.colors(selectedColor = Primary)
        )
        Text(label, fontSize = 14.sp, modifier = Modifier.padding(start = 8.dp))
    }
}
