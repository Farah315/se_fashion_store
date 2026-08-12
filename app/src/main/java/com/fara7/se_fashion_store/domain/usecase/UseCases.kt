package com.fara7.se_fashion_store.domain.usecase

import com.fara7.se_fashion_store.domain.model.*
import com.fara7.se_fashion_store.domain.repository.*
import kotlinx.coroutines.flow.Flow

// ─── Auth ──────────────────────────────────────────────────────
class LoginUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(email: String, password: String) = repo.login(email, password)
}

class RegisterUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(fullName: String, email: String, phone: String, password: String) =
        repo.register(fullName, email, phone, password)
}

class SendVerificationCodeUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(email: String) = repo.sendVerificationCode(email)
}

class VerifyCodeUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(code: String) = repo.verifyCode(code)
}

class ResetPasswordUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(newPassword: String) = repo.resetPassword(newPassword)
}

class LogoutUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke() = repo.logout()
}

class IsLoggedInUseCase(private val repo: AuthRepository) {
    operator fun invoke() = repo.isLoggedIn()
}

class GetCurrentUserUseCase(private val repo: AuthRepository) {
    operator fun invoke() = repo.getCurrentUser()
}

// ─── Products ──────────────────────────────────────────────────
class GetProductsUseCase(private val repo: ProductRepository) {
    operator fun invoke(): Flow<List<Product>> = repo.getProducts()
}

class GetPopularProductsUseCase(private val repo: ProductRepository) {
    operator fun invoke(): Flow<List<Product>> = repo.getPopularProducts()
}

class GetOffersProductsUseCase(private val repo: ProductRepository) {
    operator fun invoke(): Flow<List<Product>> = repo.getOffersProducts()
}

class GetProductByCategoryUseCase(private val repo: ProductRepository) {
    operator fun invoke(category: String): Flow<List<Product>> =
        repo.getProductsByCategory(category)
}

class GetProductByIdUseCase(private val repo: ProductRepository) {
    suspend operator fun invoke(id: Int): Product? = repo.getProductById(id)
}

class SearchProductsUseCase(private val repo: ProductRepository) {
    suspend operator fun invoke(query: String): List<Product> = repo.searchProducts(query)
}

class GetCategoriesUseCase(private val repo: ProductRepository) {
    operator fun invoke(): Flow<List<Category>> = repo.getCategories()
}

class GetOffersUseCase(private val repo: ProductRepository) {
    operator fun invoke(): Flow<List<Offer>> = repo.getOffers()
}

// ─── Cart ──────────────────────────────────────────────────────
class GetCartItemsUseCase(private val repo: CartRepository) {
    operator fun invoke(): Flow<List<CartItem>> = repo.getCartItems()
}

class AddToCartUseCase(private val repo: CartRepository) {
    suspend operator fun invoke(cartItem: CartItem) = repo.addToCart(cartItem)
}

class RemoveFromCartUseCase(private val repo: CartRepository) {
    suspend operator fun invoke(productId: Int) = repo.removeFromCart(productId)
}

class UpdateCartQuantityUseCase(private val repo: CartRepository) {
    suspend operator fun invoke(productId: Int, quantity: Int) =
        repo.updateQuantity(productId, quantity)
}

class GetCartCountUseCase(private val repo: CartRepository) {
    operator fun invoke(): Flow<Int> = repo.getCartCount()
}

// ─── Wishlist ──────────────────────────────────────────────────
class GetWishlistUseCase(private val repo: WishlistRepository) {
    operator fun invoke(): Flow<List<Product>> = repo.getWishlistItems()
}

class ToggleWishlistUseCase(private val repo: WishlistRepository) {
    suspend operator fun invoke(product: Product) {
        if (repo.isWishlisted(product.id)) repo.removeFromWishlist(product.id)
        else repo.addToWishlist(product)
    }
}

// ─── Orders ────────────────────────────────────────────────────
class GetOrdersUseCase(private val repo: OrderRepository) {
    operator fun invoke(): Flow<List<Order>> = repo.getOrders()
}

class PlaceOrderUseCase(
    private val orderRepo: OrderRepository,
    private val cartRepo: CartRepository
) {
    suspend operator fun invoke(
        items: List<CartItem>,
        address: Address,
        paymentMethod: PaymentMethod,
        promoCode: String?
    ): Result<Order> {
        val result = orderRepo.placeOrder(items, address, paymentMethod, promoCode)
        if (result.isSuccess) cartRepo.clearCart()
        return result
    }
}
