package com.fara7.se_fashion_store.presentation.screens.orders

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.AccountViewModel

@Composable
fun OrdersScreen(
    viewModel: AccountViewModel,
    onBack:    () -> Unit
) {
    val orders by viewModel.orders.collectAsState()

    Column(Modifier.fillMaxSize()) {
        FashionTopBar("My orders", onBack = onBack)

        if (orders.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No orders yet", color = TextSecondary)
            }
            return
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier       = Modifier.fillMaxSize()
        ) {
            items(orders) { order ->
                OrderCardItem(order)
            }
        }
    }
}

@Composable
private fun OrderCardItem(order: Order) {
    Card(
        shape   = RoundedCornerShape(12.dp),
        colors  = CardDefaults.cardColors(containerColor = SurfaceColor),
        elevation = CardDefaults.cardElevation(0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("Order #${order.id}", fontWeight = FontWeight.SemiBold)
                Surface(
                    color   = when (order.status) {
                        OrderStatus.DELIVERED -> Color(0xFF4CAF50)
                        OrderStatus.SHIPPED -> Primary
                        OrderStatus.PROCESSING -> Color(0xFFFF9800)
                        OrderStatus.CANCELLED -> ErrorColor
                    }.copy(alpha = 0.15f),
                    shape   = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        order.status.name,
                        fontSize = 12.sp,
                        color    = when (order.status) {
                            OrderStatus.DELIVERED -> Color(0xFF4CAF50)
                            OrderStatus.SHIPPED -> Primary
                            OrderStatus.PROCESSING -> Color(0xFFFF9800)
                            OrderStatus.CANCELLED -> ErrorColor
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Text(
                "Serial: ${order.serialNumber}",
                color    = TextSecondary,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                "Address: ${order.deliveryAddress}",
                color    = TextSecondary,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
            Row(
                modifier              = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("${order.items.size} item(s)", color = TextSecondary, fontSize = 13.sp)
                Text(
                    "${order.totalPrice.toInt()} EGP",
                    fontWeight = FontWeight.Bold,
                    fontSize   = 14.sp
                )
            }
        }
    }
}
