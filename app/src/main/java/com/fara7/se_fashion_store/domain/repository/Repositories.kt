package com.fara7.se_fashion_store.domain.repository

import com.fara7.se_fashion_store.domain.model.*
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<List<Product>>
    fun getProductsByCategory(category: String): Flow<List<Product>>
    fun getPopularProducts(): Flow<List<Product>>
    fun getOffersProducts(): Flow<List<Product>>
    suspend fun getProductById(id: Int): Product?
    suspend fun searchProducts(query: String): List<Product>
    fun getCategories(): Flow<List<Category>>
    fun getOffers(): Flow<List<Offer>>
}

interface CartRepository {
    fun getCartItems(): Flow<List<CartItem>>
    suspend fun addToCart(cartItem: CartItem)
    suspend fun removeFromCart(productId: Int)
    suspend fun updateQuantity(productId: Int, quantity: Int)
    suspend fun clearCart()
    fun getCartCount(): Flow<Int>
}

interface WishlistRepository {
    fun getWishlistItems(): Flow<List<Product>>
    suspend fun addToWishlist(product: Product)
    suspend fun removeFromWishlist(productId: Int)
    suspend fun isWishlisted(productId: Int): Boolean
}

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(fullName: String, email: String, phone: String, password: String): Result<User>
    suspend fun sendVerificationCode(email: String): Result<Unit>
    suspend fun verifyCode(code: String): Result<Unit>
    suspend fun resetPassword(newPassword: String): Result<Unit>
    suspend fun logout()
    fun isLoggedIn(): Boolean
    fun getCurrentUser(): User?
}

interface OrderRepository {
    fun getOrders(): Flow<List<Order>>
    suspend fun placeOrder(
        items: List<CartItem>,
        address: Address,
        paymentMethod: PaymentMethod,
        promoCode: String?
    ): Result<Order>
}
