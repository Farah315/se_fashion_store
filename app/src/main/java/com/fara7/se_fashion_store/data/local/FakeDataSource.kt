package com.fara7.se_fashion_store.data.local

import com.fara7.se_fashion_store.domain.model.*

object FakeDataSource {

    val categories = listOf(
        Category(1,  "Jacket",      "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=200"),
        Category(2,  "Pants",       "https://images.unsplash.com/photo-1604176354204-9268737828e4?w=200"),
        Category(3,  "Shirts",      "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=200"),
        Category(4,  "Shoes",       "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=200"),
        Category(5,  "Formal",      "https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=200"),
        Category(6,  "Sport",       "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?w=200"),
        Category(7,  "T-Shirts",    "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=200"),
        Category(8,  "Accessories", "https://images.unsplash.com/photo-1523170335258-f5ed11844a49?w=200")
    )

    val products = listOf(
        Product(
            id = 1, name = "Mock Neck Sweater",
            description = "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry standard dummy text ever since the 1500s.",
            price = 300.0, originalPrice = 600.0, discountPercent = 50,
            imageUrl = "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=400",
            category = "Jacket", gender = Gender.MEN,
            sizes = listOf("S", "M", "L", "XL", "XXL"),
            colors = listOf("#000000", "#1A1A2E", "#16213E"),
            rating = 4.5f, reviewCount = 20, brand = "Dazy"
        ),
        Product(
            id = 2, name = "Floral Sweatshirt",
            description = "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Beautiful floral pattern design for women.",
            price = 300.0, originalPrice = 600.0, discountPercent = 50,
            imageUrl = "https://images.unsplash.com/photo-1556821840-3a63f15732ce?w=400",
            category = "Sweaters", gender = Gender.WOMEN,
            sizes = listOf("XS", "S", "M", "L", "XL"),
            colors = listOf("#FFFFFF", "#FFB6C1", "#FFC0CB"),
            rating = 4.2f, reviewCount = 15, brand = "Dazy"
        ),
        Product(
            id = 3, name = "Polo T-Shirt",
            description = "Classic polo t-shirt perfect for casual and semi-formal occasions. Made from 100% cotton.",
            price = 250.0, originalPrice = null, discountPercent = null,
            imageUrl = "https://images.unsplash.com/photo-1586790170083-2f9ceadc732d?w=400",
            category = "T-Shirts", gender = Gender.MEN,
            sizes = listOf("S", "M", "L", "XL"),
            colors = listOf("#FFFFFF", "#000000", "#0000FF"),
            rating = 4.0f, reviewCount = 30, brand = "Dazy"
        ),
        Product(
            id = 4, name = "Formal Suit",
            description = "Elegant formal suit perfect for business meetings and special occasions. Premium quality fabric.",
            price = 1200.0, originalPrice = 1500.0, discountPercent = 20,
            imageUrl = "https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=400",
            category = "Formal", gender = Gender.MEN,
            sizes = listOf("M", "L", "XL", "XXL"),
            colors = listOf("#1C1C1C", "#2C3E50", "#34495E"),
            rating = 4.8f, reviewCount = 45, brand = "Dazy"
        ),
        Product(
            id = 5, name = "Casual Pants",
            description = "Comfortable casual pants for everyday wear. Available in multiple colors and sizes.",
            price = 350.0, originalPrice = 450.0, discountPercent = 20,
            imageUrl = "https://images.unsplash.com/photo-1604176354204-9268737828e4?w=400",
            category = "Pants", gender = Gender.MEN,
            sizes = listOf("28", "30", "32", "34", "36"),
            colors = listOf("#8B4513", "#000000", "#4169E1"),
            rating = 4.1f, reviewCount = 22, brand = "Dazy"
        ),
        Product(
            id = 6, name = "Women's Dress",
            description = "Elegant women's dress suitable for parties and special gatherings.",
            price = 450.0, originalPrice = 900.0, discountPercent = 50,
            imageUrl = "https://images.unsplash.com/photo-1572804013309-59a88b7e92f1?w=400",
            category = "Clothes", gender = Gender.WOMEN,
            sizes = listOf("XS", "S", "M", "L"),
            colors = listOf("#FF0000", "#000000", "#FFFFFF"),
            rating = 4.6f, reviewCount = 38, brand = "Dazy"
        ),
        Product(
            id = 7, name = "Sport Jacket",
            description = "Lightweight sport jacket perfect for outdoor activities and workouts.",
            price = 400.0, originalPrice = 500.0, discountPercent = 20,
            imageUrl = "https://images.unsplash.com/photo-1548036328-c9fa89d128fa?w=400",
            category = "Sport", gender = Gender.MEN,
            sizes = listOf("S", "M", "L", "XL"),
            colors = listOf("#FF6B00", "#000000", "#FFFFFF"),
            rating = 4.3f, reviewCount = 17, brand = "Dazy"
        ),
        Product(
            id = 8, name = "Kids T-Shirt",
            description = "Comfortable and colorful t-shirt for kids. Machine washable and durable.",
            price = 150.0, originalPrice = null, discountPercent = null,
            imageUrl = "https://images.unsplash.com/photo-1519238263530-99bdd11df2ea?w=400",
            category = "T-Shirts", gender = Gender.KIDS,
            sizes = listOf("2T", "3T", "4T", "5T", "6T"),
            colors = listOf("#FF69B4", "#00BFFF", "#FFD700"),
            rating = 4.4f, reviewCount = 12, brand = "Dazy"
        ),
        Product(
            id = 9, name = "Classic White Shirt",
            description = "A timeless classic white shirt that never goes out of style. Office and casual wear.",
            price = 280.0, originalPrice = 350.0, discountPercent = 20,
            imageUrl = "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=400",
            category = "Shirts", gender = Gender.MEN,
            sizes = listOf("S", "M", "L", "XL", "XXL"),
            colors = listOf("#FFFFFF"),
            rating = 4.7f, reviewCount = 55, brand = "Dazy"
        ),
        Product(
            id = 10, name = "Denim Jacket",
            description = "Trendy denim jacket that pairs well with any outfit. A wardrobe essential.",
            price = 550.0, originalPrice = 700.0, discountPercent = 20,
            imageUrl = "https://images.unsplash.com/photo-1576871337622-98d48d1cf531?w=400",
            category = "Jacket", gender = Gender.WOMEN,
            sizes = listOf("XS", "S", "M", "L", "XL"),
            colors = listOf("#4169E1", "#000080"),
            rating = 4.5f, reviewCount = 28, brand = "Dazy"
        )
    )

    val offers = listOf(
        Offer(
            id = 1, title = "50% OFF",
            subtitle = "Lorem Ipsum is simply dummy text of the printi. Lorem Ipsum has been.",
            discountPercent = 50,
            imageUrl = "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=400",
            backgroundColor = 0xFF4DD9AC
        ),
        Offer(
            id = 2, title = "Black Friday Offers",
            subtitle = "Get the best deals this season. Limited time only!",
            discountPercent = 70,
            imageUrl = "https://images.unsplash.com/photo-1607082348824-0a96f2a4b9da?w=400",
            backgroundColor = 0xFF2C3E50
        ),
        Offer(
            id = 3, title = "1 + 1 Off",
            subtitle = "Buy one get one free on selected items.",
            discountPercent = 50,
            imageUrl = "https://images.unsplash.com/photo-1556821840-3a63f15732ce?w=400",
            backgroundColor = 0xFF8E44AD
        )
    )

    val currentUser = User(
        id = 1,
        fullName = "Esraa Ahmed",
        email = "esraamaher@gmail.com",
        phone = "+20128267894345",
        addresses = listOf(
            Address(1, "Home", "Mansora, els-adat street", isDefault = true),
            Address(2, "Work", "Cairo, Tahrir Square")
        )
    )

    val reviews = listOf(
        Review(1, "Mohammed Ezz",   5f, "Great product! Highly recommend.",             "2024-01-15"),
        Review(2, "Sara Ali",       4f, "Good quality, fits well.",                     "2024-01-10"),
        Review(3, "Ahmed Hassan",   5f, "Exactly as described, fast delivery.",         "2024-01-05"),
        Review(4, "Nour Khalil",    3f, "Decent quality for the price.",                "2023-12-28"),
        Review(5, "Rania Mohamed",  5f, "Love it! Will buy again.",                     "2023-12-20")
    )

    val sampleOrders = listOf(
        Order(
            id = "ORD-001",
            items = listOf(
                CartItem(products[0], 1, "L",  "#000000"),
                CartItem(products[2], 2, "M",  "#FFFFFF")
            ),
            totalPrice = 800.0,
            status = OrderStatus.SHIPPED,
            deliveryAddress = "Mansora, els-adat street",
            serialNumber = "AC2345678",
            paymentMethod = PaymentMethod(1, PaymentType.CASH)
        ),
        Order(
            id = "ORD-002",
            items = listOf(CartItem(products[3], 1, "XL", "#1C1C1C")),
            totalPrice = 1200.0,
            status = OrderStatus.DELIVERED,
            deliveryAddress = "Cairo, Tahrir Square",
            serialNumber = "AC2345679",
            paymentMethod = PaymentMethod(2, PaymentType.CREDIT_CARD, "1234", "01/26")
        )
    )
}
