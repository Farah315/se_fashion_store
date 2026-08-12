package com.fara7.se_fashion_store.presentation.navigation

sealed class Screen(val route: String) {
    object Splash        : Screen("splash")
    object Login         : Screen("login")
    object Register      : Screen("register")
    object ForgotPass    : Screen("forgot_password")
    object Verification  : Screen("verification/{email}") {
        fun createRoute(email: String) = "verification/$email"
    }
    object NewPassword   : Screen("new_password")
    object Home          : Screen("home")
    object Category      : Screen("category")
    object Offers        : Screen("offers")
    object Wishlist      : Screen("wishlist")
    object Account       : Screen("account")
    object ProductDetail : Screen("product/{productId}") {
        fun createRoute(id: Int) = "product/$id"
    }
    object Cart          : Screen("cart")
    object Checkout      : Screen("checkout")
    object OrderSuccess  : Screen("order_success")
    object Orders        : Screen("orders")
    object Search        : Screen("search")
    object AddCard       : Screen("add_card")
}
