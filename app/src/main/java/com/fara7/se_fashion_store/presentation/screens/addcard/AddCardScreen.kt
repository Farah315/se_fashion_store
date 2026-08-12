package com.fara7.se_fashion_store.presentation.screens.addcard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*

@Composable
fun AddCardScreen(
    onBack:      () -> Unit,
    onCardAdded: () -> Unit
) {
    var cardNumber by remember { mutableStateOf("") }
    var expDate    by remember { mutableStateOf("") }
    var cvv        by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(Color.White)) {
        FashionTopBar("Add new card", onBack = onBack)

        Column(modifier = Modifier.padding(horizontal = 24.dp)) {
            Text(
                "Card Number",
                color    = TextSecondary,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 24.dp)
            )
            OutlinedTextField(
                value         = cardNumber,
                onValueChange = { cardNumber = it },
                modifier      = Modifier.fillMaxWidth().padding(top = 8.dp),
                placeholder   = { Text("Enter card number") },
                leadingIcon   = { Icon(Icons.Default.CreditCard, null, tint = TextSecondary) },
                singleLine    = true,
                shape         = RoundedCornerShape(10.dp),
                colors        = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = SurfaceColor,
                    unfocusedBorderColor    = Color.Transparent
                )
            )

            Row(
                modifier              = Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Exp Date", color = TextSecondary, fontSize = 13.sp)
                    OutlinedTextField(
                        value         = expDate,
                        onValueChange = { expDate = it },
                        modifier      = Modifier.fillMaxWidth().padding(top = 8.dp),
                        placeholder   = { Text("01/26") },
                        singleLine    = true,
                        shape         = RoundedCornerShape(10.dp),
                        colors        = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = SurfaceColor,
                            unfocusedBorderColor    = Color.Transparent
                        )
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("CVV", color = TextSecondary, fontSize = 13.sp)
                    OutlinedTextField(
                        value         = cvv,
                        onValueChange = { cvv = it },
                        modifier      = Modifier.fillMaxWidth().padding(top = 8.dp),
                        placeholder   = { Text("392") },
                        singleLine    = true,
                        shape         = RoundedCornerShape(10.dp),
                        colors        = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = SurfaceColor,
                            unfocusedBorderColor    = Color.Transparent
                        )
                    )
                }
            }

            PrimaryButton(
                text     = "Next",
                onClick  = onCardAdded,
                modifier = Modifier.padding(top = 32.dp)
            )
        }
    }
}
