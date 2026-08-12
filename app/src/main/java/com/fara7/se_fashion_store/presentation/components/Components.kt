package com.fara7.se_fashion_store.presentation.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.fara7.se_fashion_store.domain.model.Gender
import com.fara7.se_fashion_store.domain.model.Product
import com.fara7.se_fashion_store.presentation.theme.*

// ─── Brand Wordmark (single source of truth for the "Fashion" logo text) ───
// Fixes: font family/size were previously hardcoded separately in
// SplashScreen, LoginScreen, RegisterScreen and HomeScreen (4 copies,
// inconsistent sizes, easy to drift). Now every screen calls this one
// composable so the brand font only needs to change in one place.
@Composable
fun BrandWordmark(
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 30.sp,
    showTagline: Boolean = true
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier) {
        Text(
            text       = "Fashion",
            fontSize   = fontSize,
            fontWeight = FontWeight.Bold,
            color      = TextPrimary,
            fontFamily = FontFamily.Serif
        )
        if (showTagline) {
            Text(
                text          = "CLOTHING STORE",
                fontSize      = 11.sp,
                letterSpacing = 2.sp,
                color         = TextSecondary,
                modifier      = Modifier.padding(top = 4.dp)
            )
        }
    }
}

// ─── TextField ─────────────────────────────────────────────────
@Composable
fun FashionTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false
) {
    var passwordVisible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value         = value,
        onValueChange = onValueChange,
        placeholder   = { Text(placeholder, color = TextSecondary) },
        leadingIcon   = {
            Icon(leadingIcon, contentDescription = null, tint = TextSecondary,
                modifier = Modifier.size(20.dp))
        },
        trailingIcon  = if (isPassword) {
            {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        if (passwordVisible) Icons.Default.Visibility
                        else Icons.Default.VisibilityOff,
                        contentDescription = null,
                        tint = TextSecondary
                    )
                }
            }
        } else null,
        visualTransformation = if (isPassword && !passwordVisible)
            androidx.compose.ui.text.input.PasswordVisualTransformation()
        else
            androidx.compose.ui.text.input.VisualTransformation.None,
        singleLine = true,
        modifier   = modifier.fillMaxWidth(),
        shape      = RoundedCornerShape(12.dp),
        colors     = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = SurfaceColor,
            focusedContainerColor   = SurfaceColor,
            unfocusedBorderColor    = Color.Transparent,
            focusedBorderColor      = Primary
        )
    )
}

// ─── Primary Button ────────────────────────────────────────────
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    Button(
        onClick  = onClick,
        modifier = modifier.fillMaxWidth().height(52.dp),
        enabled  = enabled && !isLoading,
        shape    = RoundedCornerShape(12.dp),
        colors   = ButtonDefaults.buttonColors(containerColor = Primary)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color       = Color.White,
                modifier    = Modifier.size(20.dp),
                strokeWidth = 2.dp
            )
        } else {
            Text(text, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
        }
    }
}

// ─── Outlined Button ───────────────────────────────────────────
@Composable
fun OutlinedPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick  = onClick,
        modifier = modifier.fillMaxWidth().height(52.dp),
        shape    = RoundedCornerShape(12.dp),
        border   = BorderStroke(1.dp, Primary)
    ) {
        Text(text, color = Primary, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
    }
}

// ─── Top Bar ───────────────────────────────────────────────────
@Composable
fun FashionTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    Column {
        Row(
            modifier          = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onBack != null) {
                IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                }
                Spacer(Modifier.width(8.dp))
            }
            Text(title, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(1f))
            actions()
        }
        HorizontalDivider(color = DividerColor)
    }
}

// ─── Product Card ──────────────────────────────────────────────
@Composable
fun ProductCard(
    product: Product,
    onProductClick: (Int) -> Unit,
    onWishlistToggle: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier  = modifier.fillMaxWidth().clickable { onProductClick(product.id) },
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(containerColor = SurfaceColor),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Box {
            AsyncImage(
                model          = product.imageUrl,
                contentDescription = product.name,
                contentScale   = ContentScale.Crop,
                modifier       = Modifier.fillMaxWidth().height(160.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            )
            if (product.hasDiscount) {
                Surface(
                    color    = DiscountColor,
                    shape    = RoundedCornerShape(bottomEnd = 8.dp),
                    modifier = Modifier.align(Alignment.TopStart)
                ) {
                    Text(
                        "-${product.discountPercent}%",
                        color      = Color.White,
                        fontSize   = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier   = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                    )
                }
            }
            IconButton(
                onClick  = { onWishlistToggle(product) },
                modifier = Modifier.align(Alignment.TopEnd)
            ) {
                Icon(
                    imageVector = if (product.isWishlisted) Icons.Default.Favorite
                                  else Icons.Default.FavoriteBorder,
                    contentDescription = "Wishlist",
                    tint = if (product.isWishlisted) HeartRed else TextSecondary
                )
            }
        }
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                product.name,
                style    = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                "${product.price.toInt()} EGP",
                fontWeight = FontWeight.Bold,
                fontSize   = 14.sp,
                color      = TextPrimary,
                modifier   = Modifier.padding(top = 2.dp)
            )
        }
    }
}

// ─── Section Header ────────────────────────────────────────────
@Composable
fun SectionHeader(title: String, onSeeAll: () -> Unit) {
    Row(
        modifier                  = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement     = Arrangement.SpaceBetween,
        verticalAlignment         = Alignment.CenterVertically
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        TextButton(onClick = onSeeAll) {
            Text("See All >", color = Primary, fontSize = 13.sp)
        }
    }
}

// ─── Loading ───────────────────────────────────────────────────
@Composable
fun LoadingScreen() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = Primary)
    }
}

// ─── Error ─────────────────────────────────────────────────────
@Composable
fun ErrorScreen(message: String, onRetry: () -> Unit) {
    Column(
        modifier              = Modifier.fillMaxSize(),
        horizontalAlignment   = Alignment.CenterHorizontally,
        verticalArrangement   = Arrangement.Center
    ) {
        Icon(Icons.Default.Error, null, tint = ErrorColor, modifier = Modifier.size(48.dp))
        Text(message, color = TextSecondary, modifier = Modifier.padding(top = 8.dp))
        PrimaryButton(
            text     = "Retry",
            onClick  = onRetry,
            modifier = Modifier.padding(top = 16.dp, start = 64.dp, end = 64.dp)
        )
    }
}

// ─── Cart Badge ────────────────────────────────────────────────
@Composable
fun CartIconWithBadge(cartCount: Int, onClick: () -> Unit) {
    Box {
        IconButton(onClick = onClick) {
            Icon(Icons.Default.ShoppingCart, "Cart", tint = TextPrimary)
        }
        if (cartCount > 0) {
            Surface(
                modifier = Modifier.size(16.dp).align(Alignment.TopEnd).offset((-4).dp, 4.dp),
                shape    = CircleShape,
                color    = Primary
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        if (cartCount > 9) "9+" else "$cartCount",
                        color      = Color.White,
                        fontSize   = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// ─── Gender Tab Row ────────────────────────────────────────────
@Composable
fun GenderTabRow(selectedGender: Gender, onGenderSelect: (Gender) -> Unit) {
    val tabs = listOf("Men" to Gender.MEN, "Women" to Gender.WOMEN, "Kids" to Gender.KIDS)
    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        tabs.forEach { (label, gender) ->
            val isSelected = selectedGender == gender
            Column(
                modifier              = Modifier.weight(1f).clickable { onGenderSelect(gender) }
                    .padding(vertical = 8.dp),
                horizontalAlignment   = Alignment.CenterHorizontally
            ) {
                Text(
                    label,
                    color      = if (isSelected) Primary else TextSecondary,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                    fontSize   = 15.sp
                )
                if (isSelected) {
                    Box(
                        Modifier.padding(top = 4.dp).width(40.dp).height(2.dp)
                            .background(Primary, RoundedCornerShape(1.dp))
                    )
                }
            }
        }
    }
}
