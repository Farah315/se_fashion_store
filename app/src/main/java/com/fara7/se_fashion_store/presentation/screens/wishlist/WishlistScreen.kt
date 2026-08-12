package com.fara7.se_fashion_store.presentation.screens.wishlist

import androidx.compose.foundation.*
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.fara7.se_fashion_store.domain.model.Product
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.WishlistViewModel

@Composable
fun WishlistScreen(
    viewModel:      WishlistViewModel,
    onProductClick: (Int) -> Unit,
    onCartClick:    () -> Unit
) {
    val wishlistItems by viewModel.wishlistItems.collectAsState()

    Column(Modifier.fillMaxSize()) {
        FashionTopBar(
            title   = "Wishlist",
            actions = {
                IconButton(onClick = onCartClick) {
                    Icon(Icons.Default.ShoppingCart, null, tint = TextPrimary)
                }
            }
        )

        if (wishlistItems.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.FavoriteBorder, null,
                        tint     = TextSecondary,
                        modifier = Modifier.size(64.dp)
                    )
                    Text(
                        "Your wishlist is empty",
                        color    = TextSecondary,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }
            }
        } else {
            LazyColumn(
                contentPadding  = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(wishlistItems) { product ->
                    WishlistItemRow(
                        product    = product,
                        onRemove   = { viewModel.removeFromWishlist(product) },
                        onAddToCart= { viewModel.addToCart(product) },
                        onClick    = { onProductClick(product.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun WishlistItemRow(
    product:     Product,
    onRemove:    () -> Unit,
    onAddToCart: () -> Unit,
    onClick:     () -> Unit
) {
    Card(
        modifier  = Modifier.fillMaxWidth().clickable { onClick() },
        shape     = RoundedCornerShape(12.dp),
        colors    = CardDefaults.cardColors(containerColor = SurfaceColor),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier          = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model              = product.imageUrl,
                contentDescription = product.name,
                contentScale       = ContentScale.Crop,
                modifier           = Modifier.size(72.dp).clip(RoundedCornerShape(10.dp))
            )
            Column(
                modifier = Modifier.weight(1f).padding(start = 12.dp)
            ) {
                Text(product.name, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(
                    product.description.take(60) + "...",
                    color    = TextSecondary,
                    fontSize = 12.sp,
                    maxLines = 2,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    "${product.price.toInt()} EGP",
                    fontWeight = FontWeight.Bold,
                    fontSize   = 14.sp,
                    modifier   = Modifier.padding(top = 4.dp)
                )
            }
            Column(
                modifier             = Modifier.padding(start = 8.dp),
                verticalArrangement  = Arrangement.spacedBy(8.dp),
                horizontalAlignment  = Alignment.CenterHorizontally
            ) {
                IconButton(onClick = onRemove, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Delete, null, tint = ErrorColor, modifier = Modifier.size(18.dp))
                }
                Surface(
                    color    = Primary,
                    shape    = RoundedCornerShape(8.dp),
                    modifier = Modifier.clickable { onAddToCart() }
                ) {
                    Text(
                        "Add to cart",
                        color    = Color.White,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                    )
                }
            }
        }
    }
}
