package com.example.myapplication

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import kotlinx.coroutines.launch

// --- Category Tabs Section (IMPROVED) ---
@Composable
fun CategoryTabs(
    categories: List<String>,
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(categories) { category ->
            Text(
                text = category,
                // Use theme colors instead of hardcoded Color.Gray
                color = if (category == selectedCategory) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (category == selectedCategory) FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier
                    .clickable { onCategorySelected(category) }
                    .padding(vertical = 8.dp)
            )
        }
    }
}

// --- Section Header (IMPROVED) ---
@Composable
fun SectionHeader(title: String, onViewAllClicked: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontWeight = FontWeight.Bold, color = colorResource(id = R.color.Text), fontSize = 16.sp)
        Text(
            "View all",
            // Use theme colors
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 12.sp,
            modifier = Modifier.clickable { onViewAllClicked() }
        )
    }
}

// --- Product Item for Horizontal Rows ---
@SuppressLint("DefaultLocale")
@Composable
fun HorizontalProductItem(product: Product, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .width(150.dp) // Fixed width for items in a row
            .padding(horizontal = 8.dp)
    ) {
        Image(
            painter = painterResource(id = product.imageRes),
            contentDescription = product.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .aspectRatio(1f)
                .clip(RoundedCornerShape(16.dp))
        )
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(product.brand, color = colorResource(id = R.color.Text), fontSize = 12.sp)
                Text(product.name, color = colorResource(id = R.color.Text), fontSize = 12.sp, maxLines = 1)
                Text(product.size, color = colorResource(id = R.color.Text), fontSize = 12.sp)
            }
            Text(
                String.format("$%.2f", product.price),
                color = colorResource(id = R.color.Text),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


// --- Main HomeScreen Composable (REFACTORED) ---
@Composable
fun HomeScreen(
    navController: NavController,
    onLogOut: () -> Unit,
    // Inject the ViewModel
    viewModel: HomeScreenViewModel = viewModel()
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    // Collect the UI state from the ViewModel
    val uiState by viewModel.uiState.collectAsState()

    NavigationDrawer(
        drawerState = drawerState,
        navController = navController,
        onLogOutClick = onLogOut
    ) {
        Scaffold(
            containerColor = colorResource(id = R.color.Primary),
            topBar = {
                AppBar(
                    onNavigationIconClick = {
                        scope.launch {
                            drawerState.apply { if (isClosed) open() else close() }
                        }
                    },
                    onSearchClick = { navController.navigate("Search") },
                    onCartClick = { navController.navigate("Cart") }
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                // --- Category Tabs ---
                item {
                    CategoryTabs(
                        categories = uiState.categories,
                        selectedCategory = uiState.selectedCategory,
                        // Call the ViewModel function on interaction
                        onCategorySelected = viewModel::onCategorySelected
                    )
                    Spacer(Modifier.height(16.dp))
                }

                // --- Promotions Section ---
                item {
                    SectionHeader(title = "Promotions", onViewAllClicked = { /* TODO */ })
                    Image(
                        painter = painterResource(id = R.drawable.promotion),
                        contentDescription = "Promotions",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .padding(horizontal = 16.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Spacer(Modifier.height(16.dp))
                }

                // --- Popular Section (IMPROVED with key) ---
                item {
                    SectionHeader(title = "Popular", onViewAllClicked = { navController.navigate("AllOffer") })
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(
                            items = uiState.popularProducts,
                            // Add a stable key for performance
                            key = { product -> product.id }
                        ) { product ->
                            HorizontalProductItem(product = product)
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }

                // --- New Arrivals Section (IMPROVED with key) ---
                item {
                    SectionHeader(title = "New Arrivals", onViewAllClicked = { navController.navigate("AllOffer") })
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(
                            items = uiState.newArrivals,
                            key = { product -> product.id }
                        ) { product ->
                            HorizontalProductItem(product = product)
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }

                // --- All Section (IMPROVED with key) ---
                item {
                    SectionHeader(title = "All", onViewAllClicked = { navController.navigate("AllOffer") })
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(
                            items = uiState.allProducts,
                            key = { product -> product.id }
                        ) { product ->
                            HorizontalProductItem(product = product)
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }
            }
        }
    }
}
