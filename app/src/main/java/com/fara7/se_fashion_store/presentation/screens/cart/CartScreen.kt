package com.fara7.se_fashion_store.presentation.screens.cart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.fara7.se_fashion_store.domain.model.CartItem
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.CartViewModel

@Composable
fun CartScreen(
    viewModel:  CartViewModel,
    onCheckout: () -> Unit,
    onBack:     () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(Modifier.fillMaxSize()) {
        FashionTopBar("Cart", onBack = onBack)

        if (uiState.items.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.ShoppingCart, null,
                        tint     = TextSecondary,
                        modifier = Modifier.size(64.dp)
                    )
                    Text(
                        "Your cart is empty",
                        color    = TextSecondary,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }
            }
            return
        }

        LazyColumn(
            modifier       = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(uiState.items) { item ->
                CartItemRow(
                    item       = item,
                    onRemove   = { viewModel.removeItem(item.product.id) },
                    onIncrease = { viewModel.updateQuantity(item.product.id, item.quantity + 1) },
                    onDecrease = { viewModel.updateQuantity(item.product.id, item.quantity - 1) }
                )
            }
        }

        // ── Bottom total ──────────────────────────────────────
        Column {
            HorizontalDivider(color = DividerColor)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("Total price :", color = TextSecondary, fontSize = 14.sp)
                Text(
                    "${uiState.totalPrice.toInt()} EGP",
                    fontWeight = FontWeight.Bold,
                    fontSize   = 18.sp
                )
            }
            PrimaryButton(
                text     = "Check out",
                onClick  = onCheckout,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
            )
        }
    }
}

@Composable
private fun CartItemRow(
    item:       CartItem,
    onRemove:   () -> Unit,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Card(
        shape     = RoundedCornerShape(12.dp),
        colors    = CardDefaults.cardColors(containerColor = SurfaceColor),
        elevation = CardDefaults.cardElevation(0.dp),
        modifier  = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier          = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model              = item.product.imageUrl,
                contentDescription = item.product.name,
                contentScale       = ContentScale.Crop,
                modifier           = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                Text(item.product.name, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(
                    item.product.description.take(50) + "...",
                    color    = TextSecondary,
                    fontSize = 12.sp,
                    maxLines = 2,
                    modifier = Modifier.padding(top = 2.dp)
                )
                Text(
                    "${item.product.price.toInt()} EGP",
                    fontWeight = FontWeight.Bold,
                    fontSize   = 14.sp,
                    modifier   = Modifier.padding(top = 4.dp)
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier            = Modifier.padding(start = 8.dp)
            ) {
                IconButton(onClick = onRemove, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Default.Delete, null, tint = ErrorColor, modifier = Modifier.size(16.dp))
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier          = Modifier.padding(top = 8.dp)
                ) {
                    IconButton(onClick = onDecrease, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.Remove, null, tint = Primary, modifier = Modifier.size(16.dp))
                    }
                    Text(
                        "${item.quantity}",
                        fontWeight = FontWeight.Bold,
                        fontSize   = 14.sp,
                        modifier   = Modifier.padding(horizontal = 4.dp)
                    )
                    IconButton(onClick = onIncrease, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.Add, null, tint = Primary, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}
