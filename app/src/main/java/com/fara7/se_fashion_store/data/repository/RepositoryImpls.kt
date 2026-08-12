package com.fara7.se_fashion_store.data.repository

import com.fara7.se_fashion_store.data.local.FakeDataSource
import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.domain.repository.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*

// ─── ProductRepositoryImpl ─────────────────────────────────────
class ProductRepositoryImpl : ProductRepository {

    override fun getProducts(): Flow<List<Product>> = flow {
        delay(500); emit(FakeDataSource.products)
    }

    override fun getProductsByCategory(category: String): Flow<List<Product>> = flow {
        delay(300)
        emit(FakeDataSource.products.filter { it.category.equals(category, ignoreCase = true) })
    }

    override fun getPopularProducts(): Flow<List<Product>> = flow {
        delay(300)
        emit(FakeDataSource.products.filter { it.rating >= 4.3f })
    }

    override fun getOffersProducts(): Flow<List<Product>> = flow {
        delay(300)
        emit(FakeDataSource.products.filter { it.hasDiscount })
    }

    override suspend fun getProductById(id: Int): Product? {
        delay(200)
        return FakeDataSource.products.find { it.id == id }
    }

    override suspend fun searchProducts(query: String): List<Product> {
        delay(400)
        return FakeDataSource.products.filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.category.contains(query, ignoreCase = true)
        }
    }

    override fun getCategories(): Flow<List<Category>> = flow {
        delay(200); emit(FakeDataSource.categories)
    }

    override fun getOffers(): Flow<List<Offer>> = flow {
        delay(200); emit(FakeDataSource.offers)
    }
}

// ─── CartRepositoryImpl ────────────────────────────────────────
class CartRepositoryImpl : CartRepository {

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())

    override fun getCartItems(): Flow<List<CartItem>> = _cartItems.asStateFlow()

    override suspend fun addToCart(cartItem: CartItem) {
        val current = _cartItems.value.toMutableList()
        val index   = current.indexOfFirst { it.product.id == cartItem.product.id }
        if (index >= 0) current[index] = current[index].copy(quantity = current[index].quantity + cartItem.quantity)
        else current.add(cartItem)
        _cartItems.value = current
    }

    override suspend fun removeFromCart(productId: Int) {
        _cartItems.value = _cartItems.value.filter { it.product.id != productId }
    }

    override suspend fun updateQuantity(productId: Int, quantity: Int) {
        if (quantity <= 0) { removeFromCart(productId); return }
        _cartItems.value = _cartItems.value.map {
            if (it.product.id == productId) it.copy(quantity = quantity) else it
        }
    }

    override suspend fun clearCart() { _cartItems.value = emptyList() }

    override fun getCartCount(): Flow<Int> =
        _cartItems.map { it.sumOf { item -> item.quantity } }
}

// ─── WishlistRepositoryImpl ────────────────────────────────────
class WishlistRepositoryImpl : WishlistRepository {

    private val _items = MutableStateFlow<List<Product>>(emptyList())

    override fun getWishlistItems(): Flow<List<Product>> = _items.asStateFlow()

    override suspend fun addToWishlist(product: Product) {
        if (!_items.value.any { it.id == product.id })
            _items.value = _items.value + product.copy(isWishlisted = true)
    }

    override suspend fun removeFromWishlist(productId: Int) {
        _items.value = _items.value.filter { it.id != productId }
    }

    override suspend fun isWishlisted(productId: Int): Boolean =
        _items.value.any { it.id == productId }
}

// ─── AuthRepositoryImpl ────────────────────────────────────────
class AuthRepositoryImpl : AuthRepository {

    private var loggedInUser: User? = null

    override suspend fun login(email: String, password: String): Result<User> {
        delay(1000)
        return if (email.isNotBlank() && password.length >= 6) {
            val user = FakeDataSource.currentUser.copy(email = email)
            loggedInUser = user
            Result.success(user)
        } else Result.failure(Exception("Invalid credentials"))
    }

    override suspend fun register(fullName: String, email: String, phone: String, password: String): Result<User> {
        delay(1000)
        return if (fullName.isNotBlank() && email.contains("@") && phone.isNotBlank() && password.length >= 6) {
            val user = User(99, fullName, email, phone, emptyList())
            loggedInUser = user
            Result.success(user)
        } else Result.failure(Exception("Registration failed"))
    }

    override suspend fun sendVerificationCode(email: String): Result<Unit> {
        delay(800); return Result.success(Unit)
    }

    override suspend fun verifyCode(code: String): Result<Unit> {
        delay(600)
        return if (code.length == 6 && code.all { it.isDigit() }) Result.success(Unit)
        else Result.failure(Exception("Invalid code"))
    }

    override suspend fun resetPassword(newPassword: String): Result<Unit> {
        delay(800)
        return if (newPassword.length >= 6) Result.success(Unit)
        else Result.failure(Exception("Password too short"))
    }

    override suspend fun logout() { loggedInUser = null }

    override fun isLoggedIn(): Boolean = loggedInUser != null

    override fun getCurrentUser(): User? = loggedInUser ?: FakeDataSource.currentUser
}

// ─── OrderRepositoryImpl ───────────────────────────────────────
class OrderRepositoryImpl : OrderRepository {

    private val _orders = MutableStateFlow(FakeDataSource.sampleOrders)

    override fun getOrders(): Flow<List<Order>> = _orders.asStateFlow()

    override suspend fun placeOrder(
        items: List<CartItem>,
        address: Address,
        paymentMethod: PaymentMethod,
        promoCode: String?
    ): Result<Order> {
        delay(1500)
        val total     = items.sumOf { it.totalPrice }
        val discounted = if (promoCode == "FASHION10") total * 0.9 else total
        val order = Order(
            id             = "ORD-${System.currentTimeMillis()}",
            items          = items,
            totalPrice     = discounted,
            status         = OrderStatus.PROCESSING,
            deliveryAddress = address.fullAddress,
            serialNumber   = "AC${(1000000..9999999).random()}",
            paymentMethod  = paymentMethod
        )
        _orders.value = listOf(order) + _orders.value
        return Result.success(order)
    }
}
