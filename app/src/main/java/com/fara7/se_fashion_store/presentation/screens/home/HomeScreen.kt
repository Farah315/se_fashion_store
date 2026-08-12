package com.fara7.se_fashion_store.presentation.screens.home

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.pager.*
import androidx.compose.foundation.shape.*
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
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.presentation.components.*
import com.fara7.se_fashion_store.presentation.theme.*
import com.fara7.se_fashion_store.presentation.viewmodel.HomeViewModel

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    viewModel:        HomeViewModel,
    onProductClick:   (Int) -> Unit,
    onSeeAllCategory: () -> Unit,
    onSeeAllPopular:  () -> Unit,
    onCartClick:      () -> Unit,
    onSearchClick:    () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isLoading) { LoadingScreen(); return }

    LazyColumn(Modifier.fillMaxSize().background(Color.White)) {

        item { HomeTopBar(uiState.cartCount, onCartClick, onSearchClick) }

        item { DeliveryBanner() }

        item { OffersPager(uiState.offers) }

        item {
            SectionHeader(
                title    = "Category",
                onSeeAll = onSeeAllCategory,
                modifier = Modifier.padding(top = 20.dp)
            )
        }

        item {
            CategoriesRow(
                categories = uiState.categories,
                modifier   = Modifier.padding(top = 8.dp)
            )
        }

        item {
            SectionHeader(
                title    = "Popular products",
                onSeeAll = onSeeAllPopular,
                modifier = Modifier.padding(top = 20.dp)
            )
        }

        item {
            LazyRow(
                contentPadding        = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier              = Modifier.padding(top = 8.dp)
            ) {
                items(uiState.popularProducts) { product ->
                    ProductCard(
                        product          = product,
                        onProductClick   = onProductClick,
                        onWishlistToggle = { viewModel.toggleWishlist(it) },
                        modifier         = Modifier.width(170.dp)
                    )
                }
            }
        }

        item {
            SectionHeader(
                title    = "For you",
                onSeeAll = onSeeAllPopular,
                modifier = Modifier.padding(top = 20.dp)
            )
        }

        item {
            LazyVerticalGrid(
                columns               = GridCells.Fixed(2),
                modifier              = Modifier
                    .padding(top = 8.dp, start = 16.dp, end = 16.dp)
                    .height(500.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement   = Arrangement.spacedBy(12.dp),
                userScrollEnabled     = false
            ) {
                items(uiState.forYouProducts) { product ->
                    ProductCard(
                        product          = product,
                        onProductClick   = onProductClick,
                        onWishlistToggle = { viewModel.toggleWishlist(it) }
                    )
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun HomeTopBar(
    cartCount:     Int,
    onCartClick:   () -> Unit,
    onSearchClick: () -> Unit
) {
    Row(
        modifier          = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Checkroom, null, tint = Primary, modifier = Modifier.size(28.dp))
            BrandWordmark(fontSize = 22.sp, showTagline = false, modifier = Modifier.padding(start = 6.dp))
        }
        Row {
            IconButton(onClick = onSearchClick) {
                Icon(Icons.Default.Search, null, tint = TextPrimary)
            }
            CartIconWithBadge(cartCount, onCartClick)
        }
    }
}

@Composable
private fun DeliveryBanner() {
    Row(
        modifier          = Modifier.fillMaxWidth().background(SurfaceColor)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.LocationOn, null, tint = Primary, modifier = Modifier.size(18.dp))
        Text(
            "Delivery to - Cairo",
            fontSize = 14.sp,
            color    = TextPrimary,
            modifier = Modifier.padding(start = 4.dp)
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun OffersPager(offers: List<Offer>) {
    val pagerState = rememberPagerState { offers.size }

    Column(modifier = Modifier.padding(top = 12.dp)) {
        HorizontalPager(
            state          = pagerState,
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) { page ->
            val offer = offers[page]
            Card(
                modifier = Modifier.fillMaxWidth().height(150.dp),
                shape    = RoundedCornerShape(16.dp),
                colors   = CardDefaults.cardColors(containerColor = Color(offer.backgroundColor))
            ) {
                Row(
                    modifier          = Modifier.fillMaxSize().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model          = offer.imageUrl,
                        contentDescription = null,
                        contentScale   = ContentScale.Crop,
                        modifier       = Modifier.size(110.dp).clip(RoundedCornerShape(12.dp))
                    )
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text(offer.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                        Text(
                            offer.subtitle,
                            color    = Color.White.copy(alpha = 0.85f),
                            fontSize = 12.sp,
                            maxLines = 2,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        Surface(
                            color    = Color.White,
                            shape    = RoundedCornerShape(8.dp),
                            modifier = Modifier.padding(top = 10.dp)
                        ) {
                            Text(
                                "Get the offer",
                                color      = TextPrimary,
                                fontWeight = FontWeight.SemiBold,
                                fontSize   = 12.sp,
                                modifier   = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
        // Dots
        Row(
            modifier              = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(offers.size) { i ->
                Box(
                    Modifier
                        .padding(horizontal = 3.dp)
                        .size(if (pagerState.currentPage == i) 20.dp else 8.dp, 8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(if (pagerState.currentPage == i) Primary else DividerColor)
                )
            }
        }
    }
}

@Composable
private fun CategoriesRow(categories: List<Category>, modifier: Modifier = Modifier) {
    LazyRow(
        modifier              = modifier,
        contentPadding        = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(categories) { cat ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AsyncImage(
                    model          = cat.imageUrl,
                    contentDescription = cat.name,
                    contentScale   = ContentScale.Crop,
                    modifier       = Modifier.size(56.dp).clip(CircleShape)
                        .border(2.dp, SurfaceColor, CircleShape)
                )
                Text(
                    cat.name,
                    fontSize = 12.sp,
                    color    = TextPrimary,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

// overload with modifier param
@Composable
fun SectionHeader(title: String, onSeeAll: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier              = modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        TextButton(onClick = onSeeAll) {
            Text("See All >", color = Primary, fontSize = 13.sp)
        }
    }
}
