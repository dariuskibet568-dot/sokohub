package com.ojiambo.sokohub.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ojiambo.sokohub.R
import kotlinx.coroutines.launch

// --- Data Models ---

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val originalPrice: Double? = null,
    val rating: Float,
    val reviewCount: Int,
    val imageRes: Int,
    val reviews: List<Review> = emptyList()
)

data class Review(
    val reviewer: String,
    val rating: Float,
    val comment: String
)

// --- Sample Data ---

val sampleProducts = listOf(
    Product(
        id = 1,
        name = "Fresh Groceries Bundle",
        category = "Groceries",
        price = 850.0,
        originalPrice = 1200.0,
        rating = 4.5f,
        reviewCount = 128,
        imageRes = R.drawable.grosery,
        reviews = listOf(
            Review("Alice M.", 5f, "Super fresh, delivered on time!"),
            Review("Brian O.", 4f, "Good value for the price."),
            Review("Carol N.", 5f, "Will definitely order again.")
        )
    ),
    Product(
        id = 2,
        name = "Electronics Starter Pack",
        category = "Electronics",
        price = 4500.0,
        originalPrice = 5200.0,
        rating = 4.2f,
        reviewCount = 64,
        imageRes = R.drawable.grosery,
        reviews = listOf(
            Review("David K.", 4f, "Works great out of the box."),
            Review("Eve W.", 5f, "Excellent quality!")
        )
    ),
    Product(
        id = 3,
        name = "Fashion Essentials",
        category = "Fashion",
        price = 1200.0,
        rating = 4.7f,
        reviewCount = 200,
        imageRes = R.drawable.grosery,
        reviews = listOf(
            Review("Frank J.", 5f, "Looks exactly like the photo."),
            Review("Grace L.", 4f, "Good stitching and material.")
        )
    ),
    Product(
        id = 4,
        name = "Home Decor Set",
        category = "Home",
        price = 2300.0,
        originalPrice = 2800.0,
        rating = 4.0f,
        reviewCount = 45,
        imageRes = R.drawable.grosery,
        reviews = listOf(
            Review("Henry P.", 4f, "Looks great in my living room."),
            Review("Irene S.", 3f, "Decent but delivery took long.")
        )
    ),
    Product(
        id = 5,
        name = "Sports & Fitness Kit",
        category = "Sports",
        price = 3100.0,
        rating = 4.8f,
        reviewCount = 310,
        imageRes = R.drawable.grosery,
        reviews = listOf(
            Review("James T.", 5f, "Amazing quality, love it!"),
            Review("Karen U.", 5f, "Best purchase this month.")
        )
    ),
    Product(
        id = 6,
        name = "Beauty & Skincare Pack",
        category = "Beauty",
        price = 1750.0,
        originalPrice = 2100.0,
        rating = 4.6f,
        reviewCount = 178,
        imageRes = R.drawable.grosery,
        reviews = listOf(
            Review("Linda V.", 5f, "Skin feels amazing!"),
            Review("Mike X.", 4f, "Good product, smells great.")
        )
    )
)

val categories = listOf("All", "Groceries", "Electronics", "Fashion", "Home", "Sports", "Beauty")

// --- Main Screen ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    val Purple = Color(0xFF6200EE)
    val LightPurple = Color(0xFFEDE7F6)
    val Gold = Color(0xFFFFC107)

    var search by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    var selectedProduct by remember { mutableStateOf<Product?>(null) }
    val cartItems = remember { mutableStateListOf<Product>() }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val filteredProducts = sampleProducts.filter { product ->
        val matchesCategory = selectedCategory == "All" || product.category == selectedCategory
        val matchesSearch = product.name.contains(search, ignoreCase = true) ||
                product.category.contains(search, ignoreCase = true)
        matchesCategory && matchesSearch
    }

    // Product Detail View
    if (selectedProduct != null) {
        val product = selectedProduct!!
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Box {
                Image(
                    painter = painterResource(id = product.imageRes),
                    contentDescription = product.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp),
                    contentScale = ContentScale.Crop
                )
                // Back button
                Box(
                    modifier = Modifier
                        .padding(16.dp)
                        .size(40.dp)
                        .background(Color.White, CircleShape)
                        .clickable { selectedProduct = null },
                    contentAlignment = Alignment.Center
                ) {
                    Text("←", fontSize = 20.sp, color = Purple)
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text(product.name, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(5) { i ->
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (i < product.rating.toInt()) Gold else Color.LightGray,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("${product.rating} (${product.reviewCount} reviews)", fontSize = 13.sp, color = Color.Gray)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("KSh ${"%,.0f".format(product.price)}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Purple)
                    if (product.originalPrice != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "KSh ${"%,.0f".format(product.originalPrice)}",
                            fontSize = 15.sp,
                            color = Color.Gray,
                            textDecoration = TextDecoration.LineThrough
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        cartItems.add(product)
                        scope.launch { snackbarHostState.showSnackbar("${product.name} added to cart!") }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Purple),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Add to Cart")
                }

                Spacer(modifier = Modifier.height(24.dp))
                Text("Customer Reviews", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))

                product.reviews.forEach { review ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = LightPurple),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(review.reviewer, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                                Spacer(modifier = Modifier.width(8.dp))
                                repeat(5) { i ->
                                    Icon(
                                        Icons.Default.Star,
                                        contentDescription = null,
                                        tint = if (i < review.rating.toInt()) Gold else Color.LightGray,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(review.comment, fontSize = 13.sp, color = Color.DarkGray)
                        }
                    }
                }
            }
        }
        // Snackbar
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            SnackbarHost(hostState = snackbarHostState)
        }
        return
    }

    // --- Main Home View ---
    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // TopAppBar
            TopAppBar(
                title = {
                    Text(
                        text = "Soko Hub",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                    }
                },
                actions = {
                    BadgedBox(
                        badge = {
                            if (cartItems.isNotEmpty()) {
                                Badge { Text("${cartItems.size}") }
                            }
                        }
                    ) {
                        IconButton(onClick = {
                            scope.launch {
                                snackbarHostState.showSnackbar("Cart: ${cartItems.size} item(s)")
                            }
                        }) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", tint = Color.White)
                        }
                    }
                    IconButton(onClick = {
                        scope.launch { snackbarHostState.showSnackbar("No new notifications") }
                    }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Purple)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(12.dp))

                // Search bar
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text("Search products...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(110.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xFF6200EE), Color(0xFFAB47BC))
                            )
                        ),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Flash Sale 🔥", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Up to 40% off on selected items", color = Color.White.copy(alpha = 0.85f), fontSize = 13.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .background(Color.White, RoundedCornerShape(6.dp))
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text("Shop Now", color = Purple, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Categories
                Text(
                    text = "Categories",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categories) { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            label = { Text(category) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Purple,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Products
                Text(
                    text = if (selectedCategory == "All") "Featured Products" else selectedCategory,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))

                if (filteredProducts.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No products found.", color = Color.Gray)
                    }
                } else {
                    // Grid: 2 columns using chunked rows
                    filteredProducts.chunked(2).forEach { rowItems ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowItems.forEach { product ->
                                Card(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { selectedProduct = product },
                                    shape = RoundedCornerShape(14.dp),
                                    elevation = CardDefaults.cardElevation(4.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White)
                                ) {
                                    Column {
                                        Image(
                                            painter = painterResource(id = product.imageRes),
                                            contentDescription = product.name,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(120.dp),
                                            contentScale = ContentScale.Crop
                                        )
                                        Column(modifier = Modifier.padding(8.dp)) {
                                            Text(
                                                product.name,
                                                fontWeight = FontWeight.SemiBold,
                                                fontSize = 13.sp,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.height(2.dp))
                                            // Stars
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                repeat(5) { i ->
                                                    Icon(
                                                        Icons.Default.Star,
                                                        contentDescription = null,
                                                        tint = if (i < product.rating.toInt()) Gold else Color.LightGray,
                                                        modifier = Modifier.size(12.dp)
                                                    )
                                                }
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text("(${product.reviewCount})", fontSize = 11.sp, color = Color.Gray)
                                            }
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    "KSh ${"%,.0f".format(product.price)}",
                                                    fontWeight = FontWeight.Bold,
                                                    color = Purple,
                                                    fontSize = 13.sp
                                                )
                                                if (product.originalPrice != null) {
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text(
                                                        "KSh ${"%,.0f".format(product.originalPrice)}",
                                                        fontSize = 11.sp,
                                                        color = Color.Gray,
                                                        textDecoration = TextDecoration.LineThrough
                                                    )
                                                }
                                            }
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Button(
                                                onClick = {
                                                    cartItems.add(product)
                                                    scope.launch {
                                                        snackbarHostState.showSnackbar("${product.name} added to cart!")
                                                    }
                                                },
                                                colors = ButtonDefaults.buttonColors(containerColor = Purple),
                                                modifier = Modifier.fillMaxWidth(),
                                                shape = RoundedCornerShape(8.dp),
                                                contentPadding = PaddingValues(vertical = 6.dp)
                                            ) {
                                                Text("Add to Cart", fontSize = 12.sp)
                                            }
                                        }
                                    }
                                }
                            }
                            // Fill empty slot if odd number of items
                            if (rowItems.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        // Snackbar
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(navController = rememberNavController())
}