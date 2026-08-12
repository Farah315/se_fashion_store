package com.fara7.se_fashion_store.domain.model

// ─── Product ───────────────────────────────────────────────────
data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double?,
    val discountPercent: Int?,
    val imageUrl: String,
    val category: String,
    val gender: Gender,
    val sizes: List<String>,
    val colors: List<String>,
    val rating: Float,
    val reviewCount: Int,
    val brand: String,
    val isWishlisted: Boolean = false
) {
    val hasDiscount: Boolean get() = discountPercent != null && discountPercent > 0
}

// ─── Enums ─────────────────────────────────────────────────────
enum class Gender { MEN, WOMEN, KIDS, ALL }

enum class OrderStatus { PROCESSING, SHIPPED, DELIVERED, CANCELLED }

enum class PaymentType { CASH, CREDIT_CARD }

// ─── Category ──────────────────────────────────────────────────
data class Category(
    val id: Int,
    val name: String,
    val imageUrl: String
)

// ─── Cart ──────────────────────────────────────────────────────
data class CartItem(
    val product: Product,
    val quantity: Int,
    val selectedSize: String,
    val selectedColor: String
) {
    val totalPrice: Double get() = product.price * quantity
}

// ─── Order ─────────────────────────────────────────────────────
data class Order(
    val id: String,
    val items: List<CartItem>,
    val totalPrice: Double,
    val status: OrderStatus,
    val deliveryAddress: String,
    val serialNumber: String,
    val paymentMethod: PaymentMethod
)

// ─── Address ───────────────────────────────────────────────────
data class Address(
    val id: Int,
    val label: String,
    val fullAddress: String,
    val isDefault: Boolean = false
)

// ─── Payment ───────────────────────────────────────────────────
data class PaymentMethod(
    val id: Int,
    val type: PaymentType,
    val lastFourDigits: String? = null,
    val expiryDate: String? = null
)

// ─── User ──────────────────────────────────────────────────────
data class User(
    val id: Int,
    val fullName: String,
    val email: String,
    val phone: String,
    val addresses: List<Address>
)

// ─── Review ────────────────────────────────────────────────────
data class Review(
    val id: Int,
    val userName: String,
    val rating: Float,
    val comment: String,
    val date: String
)

// ─── Offer ─────────────────────────────────────────────────────
data class Offer(
    val id: Int,
    val title: String,
    val subtitle: String,
    val discountPercent: Int,
    val imageUrl: String,
    val backgroundColor: Long
)
