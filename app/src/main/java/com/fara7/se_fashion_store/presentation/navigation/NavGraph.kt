package com.fara7.se_fashion_store.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.fara7.se_fashion_store.presentation.screens.account.AccountScreen
import com.fara7.se_fashion_store.presentation.screens.addcard.AddCardScreen
import com.fara7.se_fashion_store.presentation.screens.cart.CartScreen
import com.fara7.se_fashion_store.presentation.screens.category.CategoryScreen
import com.fara7.se_fashion_store.presentation.screens.checkout.CheckoutScreen
import com.fara7.se_fashion_store.presentation.screens.forgot.ForgotPasswordScreen
import com.fara7.se_fashion_store.presentation.screens.home.HomeScreen
import com.fara7.se_fashion_store.presentation.screens.login.LoginScreen
import com.fara7.se_fashion_store.presentation.screens.newpassword.NewPasswordScreen
import com.fara7.se_fashion_store.presentation.screens.offers.OffersScreen
import com.fara7.se_fashion_store.presentation.screens.orders.OrdersScreen
import com.fara7.se_fashion_store.presentation.screens.ordersuccess.OrderSuccessScreen
import com.fara7.se_fashion_store.presentation.screens.product.ProductDetailScreen
import com.fara7.se_fashion_store.presentation.screens.register.RegisterScreen
import com.fara7.se_fashion_store.presentation.screens.search.SearchScreen
import com.fara7.se_fashion_store.presentation.screens.splash.SplashScreen
import com.fara7.se_fashion_store.presentation.screens.verification.VerificationScreen
import com.fara7.se_fashion_store.presentation.screens.wishlist.WishlistScreen
import com.fara7.se_fashion_store.presentation.theme.Primary
import com.fara7.se_fashion_store.presentation.theme.TextSecondary
import com.fara7.se_fashion_store.presentation.viewmodel.*
import org.koin.androidx.compose.koinViewModel

data class BottomNavItem(val label: String, val icon: ImageVector, val route: String)

val bottomNavItems = listOf(
    BottomNavItem("home",     Icons.Default.Home,             Screen.Home.route),
    BottomNavItem("category", Icons.Default.GridView,         Screen.Category.route),
    BottomNavItem("offers",   Icons.Default.LocalOffer,       Screen.Offers.route),
    BottomNavItem("wishlist", Icons.Default.FavoriteBorder,   Screen.Wishlist.route),
    BottomNavItem("Account",  Icons.Default.Person,           Screen.Account.route)
)

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val navBackStack  by navController.currentBackStackEntryAsState()
    val currentRoute  = navBackStack?.destination?.route

    val showBottomBar = currentRoute in bottomNavItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = androidx.compose.ui.graphics.Color.White) {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick  = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState    = true
                                }
                            },
                            icon  = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label, fontSize = androidx.compose.ui.unit.TextUnit(11f, androidx.compose.ui.unit.TextUnitType.Sp)) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor   = Primary,
                                selectedTextColor   = Primary,
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary,
                                indicatorColor      = Primary.copy(alpha = 0.1f)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController    = navController,
            startDestination = Screen.Splash.route,
            modifier         = Modifier.padding(innerPadding)
        ) {
            // ── Splash ─────────────────────────────────────────
            composable(Screen.Splash.route) {
                val vm: AuthViewModel = koinViewModel()
                SplashScreen(onNavigate = { isLoggedIn ->
                    val dest = if (isLoggedIn) Screen.Home.route else Screen.Login.route
                    navController.navigate(dest) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                })
            }

            // ── Auth ───────────────────────────────────────────
            composable(Screen.Login.route) {
                val vm: AuthViewModel = koinViewModel()
                LoginScreen(
                    viewModel = vm,
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onSignUp = { navController.navigate(Screen.Register.route) },
                    onForgotPass = { navController.navigate(Screen.ForgotPass.route) }
                )
            }

            composable(Screen.Register.route) {
                val vm: AuthViewModel = koinViewModel()
                RegisterScreen(
                    viewModel         = vm,
                    onRegisterSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onLogin           = { navController.popBackStack() }
                )
            }

            composable(Screen.ForgotPass.route) {
                val vm: AuthViewModel = koinViewModel()
                ForgotPasswordScreen(
                    viewModel   = vm,
                    onCodeSent  = { email ->
                        navController.navigate(Screen.Verification.createRoute(email))
                    },
                    onBack      = { navController.popBackStack() }
                )
            }

            composable(Screen.Verification.route) { backStack ->
                val email = backStack.arguments?.getString("email") ?: ""
                val vm: AuthViewModel = koinViewModel()
                VerificationScreen(
                    viewModel  = vm,
                    email      = email,
                    onVerified = { navController.navigate(Screen.NewPassword.route) },
                    onBack     = { navController.popBackStack() }
                )
            }

            composable(Screen.NewPassword.route) {
                val vm: AuthViewModel = koinViewModel()
                NewPasswordScreen(
                    viewModel       = vm,
                    onPasswordReset = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.ForgotPass.route) { inclusive = true }
                        }
                    },
                    onBack          = { navController.popBackStack() }
                )
            }

            // ── Main Tabs ──────────────────────────────────────
            composable(Screen.Home.route) {
                val vm: HomeViewModel = koinViewModel()
                HomeScreen(
                    viewModel        = vm,
                    onProductClick   = { navController.navigate(Screen.ProductDetail.createRoute(it)) },
                    onSeeAllCategory = { navController.navigate(Screen.Category.route) },
                    onSeeAllPopular  = { navController.navigate(Screen.Offers.route) },
                    onCartClick      = { navController.navigate(Screen.Cart.route) },
                    onSearchClick    = { navController.navigate(Screen.Search.route) }
                )
            }

            composable(Screen.Category.route) {
                val vm: CategoryViewModel = koinViewModel()
                CategoryScreen(
                    viewModel      = vm,
                    onProductClick = { navController.navigate(Screen.ProductDetail.createRoute(it)) }
                )
            }

            composable(Screen.Offers.route) {
                val vm: OffersViewModel = koinViewModel()
                OffersScreen(
                    viewModel      = vm,
                    onProductClick = { navController.navigate(Screen.ProductDetail.createRoute(it)) },
                    onCartClick    = { navController.navigate(Screen.Cart.route) }
                )
            }

            composable(Screen.Wishlist.route) {
                val vm: WishlistViewModel = koinViewModel()
                WishlistScreen(
                    viewModel      = vm,
                    onProductClick = { navController.navigate(Screen.ProductDetail.createRoute(it)) },
                    onCartClick    = { navController.navigate(Screen.Cart.route) }
                )
            }

            composable(Screen.Account.route) {
                val vm: AccountViewModel = koinViewModel()
                AccountScreen(
                    viewModel  = vm,
                    onLogout   = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    onMyOrders = { navController.navigate(Screen.Orders.route) }
                )
            }

            // ── Product Detail ─────────────────────────────────
            composable(Screen.ProductDetail.route) { backStack ->
                val productId = backStack.arguments?.getString("productId")?.toIntOrNull() ?: 0
                val vm: ProductDetailViewModel = koinViewModel()
                ProductDetailScreen(
                    productId    = productId,
                    viewModel    = vm,
                    onBack       = { navController.popBackStack() },
                    onCartClick  = { navController.navigate(Screen.Cart.route) }
                )
            }

            // ── Cart / Checkout ────────────────────────────────
            composable(Screen.Cart.route) {
                val vm: CartViewModel = koinViewModel()
                CartScreen(
                    viewModel  = vm,
                    onCheckout = { navController.navigate(Screen.Checkout.route) },
                    onBack     = { navController.popBackStack() }
                )
            }

            composable(Screen.Checkout.route) {
                val vm: CheckoutViewModel = koinViewModel()
                CheckoutScreen(
                    viewModel       = vm,
                    onOrderSuccess  = {
                        navController.navigate(Screen.OrderSuccess.route) {
                            popUpTo(Screen.Cart.route) { inclusive = true }
                        }
                    },
                    onBack          = { navController.popBackStack() },
                    onAddCard       = { navController.navigate(Screen.AddCard.route) }
                )
            }

            composable(Screen.OrderSuccess.route) {
                OrderSuccessScreen(
                    onContinueShopping = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    onTrackOrder       = { navController.navigate(Screen.Orders.route) }
                )
            }

            // ── Search ─────────────────────────────────────────
            composable(Screen.Search.route) {
                val vm: SearchViewModel = koinViewModel()
                SearchScreen(
                    viewModel      = vm,
                    onProductClick = { navController.navigate(Screen.ProductDetail.createRoute(it)) },
                    onBack         = { navController.popBackStack() }
                )
            }

            // ── Orders ─────────────────────────────────────────
            composable(Screen.Orders.route) {
                val vm: AccountViewModel = koinViewModel()
                OrdersScreen(viewModel = vm, onBack = { navController.popBackStack() })
            }

            // ── Add Card ───────────────────────────────────────
            composable(Screen.AddCard.route) {
                AddCardScreen(
                    onBack      = { navController.popBackStack() },
                    onCardAdded = { navController.popBackStack() }
                )
            }
        }
    }
}
