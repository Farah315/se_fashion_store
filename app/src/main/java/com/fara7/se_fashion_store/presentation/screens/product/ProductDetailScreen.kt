package com.fara7.se_fashion_store.presentation.screens.product

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.fara7.se_fashion_store.domain.model.Review
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.ProductDetailViewModel

@Composable
fun ProductDetailScreen(
    productId:  Int,
    viewModel:  ProductDetailViewModel,
    onBack:     () -> Unit,
    onCartClick:() -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(productId) { viewModel.loadProduct(productId) }

    if (uiState.isLoading) { LoadingScreen(); return }

    val product = uiState.product ?: run {
        ErrorScreen("Product not found") { viewModel.loadProduct(productId) }
        return
    }

    if (uiState.isAddedToCart) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            viewModel.dismissAddedToCart()
        }
    }

    var selectedTab by remember { mutableIntStateOf(0) }

    Box(Modifier.fillMaxSize().background(Color.White)) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
            // ── Product Image ─────────────────────────────────
            Box {
                AsyncImage(
                    model              = product.imageUrl,
                    contentDescription = product.name,
                    contentScale       = ContentScale.Crop,
                    modifier           = Modifier.fillMaxWidth().height(320.dp)
                )
                // Top bar overlay
                Row(
                    modifier          = Modifier.fillMaxWidth().padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Surface(shape = CircleShape, color = Color.White.copy(alpha = 0.9f)) {
                            Icon(Icons.Default.ArrowBack, null, tint = TextPrimary, modifier = Modifier.padding(8.dp))
                        }
                    }
                    Row {
                        IconButton(onClick = onCartClick) {
                            Surface(shape = CircleShape, color = Color.White.copy(alpha = 0.9f)) {
                                Icon(Icons.Default.ShoppingCart, null, tint = TextPrimary, modifier = Modifier.padding(8.dp))
                            }
                        }
                        IconButton(onClick = { viewModel.toggleWishlist() }) {
                            Surface(shape = CircleShape, color = Color.White.copy(alpha = 0.9f)) {
                                Icon(
                                    if (uiState.isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    null,
                                    tint    = if (uiState.isWishlisted) HeartRed else TextPrimary,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }

                if (product.hasDiscount) {
                    Surface(
                        color    = DiscountColor,
                        shape    = RoundedCornerShape(bottomEnd = 10.dp),
                        modifier = Modifier.align(Alignment.BottomStart)
                    ) {
                        Text(
                            "-${product.discountPercent}%",
                            color      = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier   = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                // ── Title & Price ──────────────────────────────
                Row(
                    modifier              = Modifier.fillMaxWidth().padding(top = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Text(
                        product.name,
                        style    = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.weight(1f)
                    )
                    Column(horizontalAlignment = Alignment.End) {
                        Text("${product.price.toInt()} EGP", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        if (product.hasDiscount && product.originalPrice != null) {
                            Text(
                                "${product.originalPrice.toInt()} EGP",
                                color           = TextSecondary,
                                fontSize        = 12.sp,
                                textDecoration  = TextDecoration.LineThrough
                            )
                        }
                    }
                }

                // ── Rating ────────────────────────────────────
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier          = Modifier.padding(top = 8.dp)
                ) {
                    Icon(Icons.Default.Star, null, tint = StarYellow, modifier = Modifier.size(16.dp))
                    Text(" ${product.rating}", fontSize = 13.sp, color = TextPrimary)
                    Text("  (${product.reviewCount} reviews)", fontSize = 13.sp, color = TextSecondary)
                }

                // ── Size Selector ─────────────────────────────
                Text(
                    "Size",
                    fontWeight = FontWeight.SemiBold,
                    fontSize   = 15.sp,
                    modifier   = Modifier.padding(top = 16.dp)
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier              = Modifier.padding(top = 8.dp)
                ) {
                    items(product.sizes) { size ->
                        val isSelected = uiState.selectedSize == size
                        Surface(
                            modifier = Modifier.size(42.dp).clickable { viewModel.selectSize(size) },
                            shape    = RoundedCornerShape(8.dp),
                            color    = if (isSelected) Primary else SurfaceColor,
                            border   = if (isSelected) null else BorderStroke(1.dp, DividerColor)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    size,
                                    color      = if (isSelected) Color.White else TextPrimary,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize   = 13.sp
                                )
                            }
                        }
                    }
                }

                // ── Color Selector ────────────────────────────
                Text(
                    "Color",
                    fontWeight = FontWeight.SemiBold,
                    fontSize   = 15.sp,
                    modifier   = Modifier.padding(top = 16.dp)
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier              = Modifier.padding(top = 8.dp)
                ) {
                    product.colors.forEach { colorHex ->
                        val color = try {
                            Color(android.graphics.Color.parseColor(colorHex))
                        } catch (e: Exception) {
                            Color.Black
                        }
                        val isSelected = uiState.selectedColor == colorHex
                        Box(
                            Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(color)
                                .border(
                                    if (isSelected) 2.dp else 0.dp,
                                    if (isSelected) Primary else Color.Transparent,
                                    CircleShape
                                )
                                .clickable { viewModel.selectColor(colorHex) }
                        )
                    }
                }

                // ── Tabs ──────────────────────────────────────
                val tabs = listOf(
                    "Details",
                    "Description",
                    "Reviews (${product.reviewCount})"
                )
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor   = Color.White,
                    contentColor     = Primary,
                    modifier         = Modifier.padding(top = 20.dp)
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick  = { selectedTab = index },
                            text     = { Text(title, fontSize = 13.sp) }
                        )
                    }
                }

                // ── Tab Content ───────────────────────────────
                Spacer(Modifier.height(12.dp))
                when (selectedTab) {
                    0 -> DetailsTab(product.name, product.brand, product.category)
                    1 -> Text(
                        product.description,
                        color   = TextSecondary,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )
                    2 -> ReviewsTab(uiState.reviews)
                }
            }
        }

        // ── Bottom Button ─────────────────────────────────────
        Column(Modifier.align(Alignment.BottomCenter).background(Color.White).fillMaxWidth()) {
            HorizontalDivider(color = DividerColor)
            if (uiState.isAddedToCart) {
                Surface(color = Primary.copy(alpha = 0.1f), modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier          = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.CheckCircle, null, tint = Primary, modifier = Modifier.size(18.dp))
                        Text(
                            "This product was added to the cart successfully",
                            color    = Primary,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }
            Row(
                modifier              = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedPrimaryButton("Cancel", onBack, modifier = Modifier.weight(1f))
                PrimaryButton("Add to cart", { viewModel.addToCart() }, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun DetailsTab(name: String, brand: String, category: String) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        DetailRow("Type", name)
        DetailRow("Brand", brand)
        DetailRow("Category", category)
        DetailRow("Material", "Premium Cotton Blend")
        DetailRow("Care", "Machine wash cold")
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth()) {
        Text(label, color = TextSecondary, modifier = Modifier.width(90.dp), fontSize = 14.sp)
        Text(value, color = TextPrimary, fontWeight = FontWeight.Medium, fontSize = 14.sp)
    }
    HorizontalDivider(color = DividerColor, modifier = Modifier.padding(top = 4.dp))
}

@Composable
private fun ReviewsTab(reviews: List<Review>) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(bottom = 24.dp)) {
        reviews.forEach { review ->
            ReviewItem(review)
        }
    }
}

@Composable
private fun ReviewItem(review: Review) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                shape    = CircleShape,
                color    = Primary.copy(alpha = 0.1f),
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        review.userName.first().toString(),
                        color      = Primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
                Text(review.userName, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Row {
                    repeat(5) { i ->
                        Icon(
                            Icons.Default.Star,
                            null,
                            tint     = if (i < review.rating.toInt()) StarYellow else DividerColor,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
            Text(review.date, color = TextSecondary, fontSize = 12.sp)
        }
        Text(
            review.comment,
            color      = TextSecondary,
            fontSize   = 13.sp,
            lineHeight = 20.sp,
            modifier   = Modifier.padding(top = 6.dp)
        )
        HorizontalDivider(color = DividerColor, modifier = Modifier.padding(top = 12.dp))
    }
}
