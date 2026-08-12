package com.fara7.se_fashion_store.presentation.screens.search

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.SearchViewModel

@Composable
fun SearchScreen(
    viewModel:      SearchViewModel,
    onProductClick: (Int) -> Unit,
    onBack:         () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(Modifier.fillMaxSize().background(Color.White)) {
        // ── Search bar with back ──────────────────────────────
        Row(
            modifier          = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, null, tint = TextPrimary)
            }
            OutlinedTextField(
                value         = uiState.query,
                onValueChange = { viewModel.search(it) },
                modifier      = Modifier.weight(1f),
                placeholder   = { Text("Search", color = TextSecondary) },
                leadingIcon   = { Icon(Icons.Default.Search, null, tint = TextSecondary) },
                shape         = RoundedCornerShape(12.dp),
                singleLine    = true,
                colors        = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = SurfaceColor,
                    focusedContainerColor   = SurfaceColor,
                    unfocusedBorderColor    = Color.Transparent,
                    focusedBorderColor      = Primary
                )
            )
        }

        // ── Results or empty state ────────────────────────────
        if (uiState.query.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Search for clothes, shoes and more", color = TextSecondary, fontSize = 14.sp)
            }
        } else if (uiState.isLoading) {
            LoadingScreen()
        } else {
            LazyVerticalGrid(
                columns               = GridCells.Fixed(2),
                contentPadding        = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement   = Arrangement.spacedBy(12.dp),
                modifier              = Modifier.fillMaxSize()
            ) {
                if (uiState.products.isEmpty()) {
                    item(span = { GridItemSpan(2) }) {
                        Box(
                            modifier = Modifier.fillMaxWidth().padding(top = 32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "No results for \"${uiState.query}\"",
                                color = TextSecondary
                            )
                        }
                    }
                } else {
                    items(uiState.products) { product ->
                        ProductCard(
                            product          = product,
                            onProductClick   = onProductClick,
                            onWishlistToggle = { viewModel.toggleWishlist(it) }
                        )
                    }
                }
            }
        }
    }
}
