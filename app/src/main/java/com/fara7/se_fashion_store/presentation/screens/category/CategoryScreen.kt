package com.fara7.se_fashion_store.presentation.screens.category

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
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
import com.fara7.se_fashion_store.presentation.viewmodel.CategoryViewModel

@Composable
fun CategoryScreen(
    viewModel:      CategoryViewModel,
    onProductClick: (Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(Modifier.fillMaxSize().background(Color.White)) {

        // ── Search bar ────────────────────────────────────────
        Row(
            modifier          = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value         = "",
                onValueChange = { viewModel.search(it) },
                modifier      = Modifier.weight(1f),
                placeholder   = { Text("Search", color = TextSecondary) },
                leadingIcon   = { Icon(Icons.Default.Search, null, tint = TextSecondary) },
                trailingIcon  = { Icon(Icons.Default.CameraAlt, null, tint = TextSecondary) },
                shape         = RoundedCornerShape(12.dp),
                singleLine    = true,
                colors        = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = SurfaceColor,
                    focusedContainerColor   = SurfaceColor,
                    unfocusedBorderColor    = Color.Transparent,
                    focusedBorderColor      = Primary
                )
            )
            IconButton(
                onClick  = {},
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Icon(Icons.Default.ShoppingCart, null, tint = TextPrimary)
            }
        }

        GenderTabRow(uiState.selectedGender, viewModel::selectGender)
        HorizontalDivider(color = DividerColor)

        if (uiState.isLoading) { LoadingScreen(); return@Column }

        Row(Modifier.fillMaxSize()) {
            // ── Left sidebar ──────────────────────────────────
            val sideItems = listOf(
                "For you", "Best sellers", "Clothes",
                "Shoes", "Home", "Accessories", "Brands"
            )
            LazyColumn(
                modifier       = Modifier.width(110.dp).background(SurfaceColor).fillMaxHeight(),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(sideItems) { item ->
                    val isSelected = uiState.selectedCategory == item
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isSelected) Primary else Color.Transparent)
                            .clickable { viewModel.selectCategory(if (item == "For you") "" else item) }
                            .padding(horizontal = 12.dp, vertical = 14.dp)
                    ) {
                        Text(
                            item,
                            color      = if (isSelected) Color.White else TextPrimary,
                            fontSize   = 13.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                        )
                    }
                }
            }

            // ── Right grid ────────────────────────────────────
            LazyVerticalGrid(
                columns               = GridCells.Fixed(2),
                modifier              = Modifier.fillMaxSize().padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement   = Arrangement.spacedBy(8.dp)
            ) {
                item(span = { GridItemSpan(2) }) {
                    Text(
                        "View All Clothes",
                        style    = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
                    )
                }
                items(uiState.products) { product ->
                    CategoryGridItem(product, onProductClick)
                }
            }
        }
    }
}

@Composable
private fun CategoryGridItem(product: Product, onClick: (Int) -> Unit) {
    Card(
        modifier  = Modifier.fillMaxWidth().clickable { onClick(product.id) },
        shape     = RoundedCornerShape(12.dp),
        colors    = CardDefaults.cardColors(containerColor = SurfaceColor),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Box {
            AsyncImage(
                model              = product.imageUrl,
                contentDescription = product.name,
                contentScale       = ContentScale.Crop,
                modifier           = Modifier.fillMaxWidth().height(120.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            )
            Surface(
                color    = Color.Black.copy(alpha = 0.35f),
                modifier = Modifier.fillMaxWidth().height(120.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            ) {}
            Text(
                product.category,
                color      = Color.White,
                fontWeight = FontWeight.SemiBold,
                fontSize   = 13.sp,
                modifier   = Modifier.align(Alignment.BottomStart).padding(8.dp)
            )
        }
    }
}
