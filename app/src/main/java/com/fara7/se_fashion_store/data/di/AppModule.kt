package com.fara7.se_fashion_store.data.di

import com.fara7.se_fashion_store.data.repository.*
import com.fara7.se_fashion_store.domain.repository.*
import com.fara7.se_fashion_store.domain.usecase.*
import com.fara7.se_fashion_store.presentation.viewmodel.*
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val repositoryModule = module {

    single<ProductRepository>  { ProductRepositoryImpl() }
    single<CartRepository>     { CartRepositoryImpl() }
    single<WishlistRepository> { WishlistRepositoryImpl() }
    single<AuthRepository>     { AuthRepositoryImpl() }
    single<OrderRepository>    { OrderRepositoryImpl() }
}

val useCaseModule = module {

    // Auth
    factory { LoginUseCase(get()) }
    factory { RegisterUseCase(get()) }
    factory { SendVerificationCodeUseCase(get()) }
    factory { VerifyCodeUseCase(get()) }
    factory { ResetPasswordUseCase(get()) }
    factory { LogoutUseCase(get()) }
    factory { IsLoggedInUseCase(get()) }
    factory { GetCurrentUserUseCase(get()) }

    // Products
    factory { GetProductsUseCase(get()) }
    factory { GetPopularProductsUseCase(get()) }
    factory { GetOffersProductsUseCase(get()) }
    factory { GetProductByCategoryUseCase(get()) }
    factory { GetProductByIdUseCase(get()) }
    factory { SearchProductsUseCase(get()) }
    factory { GetCategoriesUseCase(get()) }
    factory { GetOffersUseCase(get()) }

    // Cart
    factory { GetCartItemsUseCase(get()) }
    factory { AddToCartUseCase(get()) }
    factory { RemoveFromCartUseCase(get()) }
    factory { UpdateCartQuantityUseCase(get()) }
    factory { GetCartCountUseCase(get()) }

    // Wishlist
    factory { GetWishlistUseCase(get()) }
    factory { ToggleWishlistUseCase(get()) }

    // Orders
    factory { GetOrdersUseCase(get()) }
    factory { PlaceOrderUseCase(get(), get()) }
}

val viewModelModule = module {

    viewModel { AuthViewModel(get(), get(), get(), get(), get(), get(), get()) }
    viewModel { HomeViewModel(get(), get(), get(), get(), get(), get(), get()) }
    viewModel { ProductDetailViewModel(get(), get(), get()) }
    viewModel { CategoryViewModel(get(), get(), get(), get(), get(), get()) }
    viewModel { CartViewModel(get(), get(), get()) }
    viewModel { CheckoutViewModel(get(), get(), get()) }
    viewModel { WishlistViewModel(get(), get(), get()) }
    viewModel { AccountViewModel(get(), get(), get()) }
    viewModel { OffersViewModel(get(), get(), get()) }
    viewModel { SearchViewModel(get(), get(), get()) }
}

val appModules = listOf(repositoryModule, useCaseModule, viewModelModule)
