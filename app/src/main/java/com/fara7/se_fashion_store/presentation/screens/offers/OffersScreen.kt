package com.fara7.se_fashion_store.presentation.screens.offers

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.TextPrimary
import com.fara7.se_fashion_store.presentation.viewmodel.OffersViewModel

@Composable
fun OffersScreen(
    viewModel:      OffersViewModel,
    onProductClick: (Int) -> Unit,
    onCartClick:    () -> Unit
) {
    val products       by viewModel.products.collectAsState()
    val selectedGender by viewModel.selectedGender.collectAsState()

    Column(Modifier.fillMaxSize()) {
        FashionTopBar(
            title   = "Top offers",
            actions = {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Search, null, tint = TextPrimary)
                }
                IconButton(onClick = onCartClick) {
                    Icon(Icons.Default.ShoppingCart, null, tint = TextPrimary)
                }
            }
        )

        GenderTabRow(selectedGender, viewModel::selectGender)

        LazyVerticalGrid(
            columns               = GridCells.Fixed(2),
            contentPadding        = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement   = Arrangement.spacedBy(12.dp),
            modifier              = Modifier.fillMaxSize()
        ) {
            items(products) { product ->
                ProductCard(
                    product          = product,
                    onProductClick   = onProductClick,
                    onWishlistToggle = { viewModel.toggleWishlist(it) }
                )
            }
        }
    }
}
