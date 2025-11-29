package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

// --- 1. Top App Bar ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllOfferAppBar(
    onBackClicked: () -> Unit,
    onNotificationsClicked: () -> Unit,
    onCartClicked: () -> Unit
) {
    TopAppBar(
        title = { Text("All Offer", fontWeight = FontWeight.Bold) },
        navigationIcon = {
            IconButton(onClick = onBackClicked) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        actions = {
            IconButton(onClick = onNotificationsClicked) {
                Icon(Icons.Default.NotificationsNone, contentDescription = "Notifications")
            }
            IconButton(onClick = onCartClicked) {
                Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = colorResource(id = R.color.Primary),
            titleContentColor = colorResource(id = R.color.Text),
            navigationIconContentColor = colorResource(id = R.color.White),
            actionIconContentColor = colorResource(id = R.color.White)
        )
    )
}

// --- 2. Sort and Filter Section ---
@Composable
fun SortFilterSection(
    onSortClicked: () -> Unit,
    onFilterClicked: () -> Unit
) {
    Column {
        HorizontalDivider(color = Color.White.copy(alpha = 0.2f))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 2.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            TextButton(onClick = onSortClicked) {
                Text(
                    "Sort",
                    color = colorResource(id = R.color.Text),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            TextButton(onClick = onFilterClicked) {
                Text(
                    "Filter",
                    color = colorResource(id = R.color.Text),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
        HorizontalDivider(color = Color.White.copy(alpha = 0.2f))
    }
}


// --- 3. Product Grid Item ---
@Composable
fun ProductGridItem(product: Product) {
    Column(
        modifier = Modifier.padding(8.dp)
    ) {
        Image(
            painter = painterResource(id = product.imageRes),
            contentDescription = product.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .aspectRatio(1f) // Makes the image a square
                .clip(RoundedCornerShape(16.dp))
        )
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = product.brand,
                    color = colorResource(id = R.color.Text),
                    fontSize = 12.sp
                )
                Text(
                    text = product.name,
                    color = colorResource(id = R.color.Text),
                    fontSize = 12.sp
                )
                Text(
                    text = product.size,
                    color = colorResource(id = R.color.Text),
                    fontSize = 12.sp
                )
            }
            Text(
                text = String.format("$%.2f", product.price),
                color = colorResource(id = R.color.Text),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// --- 4. Main Screen Composable ---
@Composable
fun AllOfferScreen(
    onBackClicked: () -> Unit,
    onNotificationsClicked: () -> Unit,
    onCartClicked: () -> Unit
) {
    // Sample Data
    val products = remember {
        listOf(
            Product(1, "Giorgio Armani", "Stronger With You", "100 ml", 99.99, R.drawable.stronger),
            Product(2, "Valentino", "Born in Roma", "100 ml", 99.99, R.drawable.valentino),
            Product(3, "Dior", "Sauvage", "100 ml", 99.99, R.drawable.dior),
            Product(4, "Chanel", "Bleu de Chanel", "100 ml", 99.99, R.drawable.chanel),
            Product(5, "Versace", "Eros", "100 ml", 99.99, R.drawable.versache),
            Product(6, "Yves Saint Laurent", "Libre's", "100 ml", 99.99, R.drawable.yves)
        )
    }

    Scaffold(
        containerColor = colorResource(id = R.color.Primary),
        topBar = {
            AllOfferAppBar(
                onBackClicked = onBackClicked,
                onNotificationsClicked = onNotificationsClicked,
                onCartClicked = onCartClicked
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            SortFilterSection(
                onSortClicked = { /* TODO: Implement sort logic */ },
                onFilterClicked = { /* TODO: Implement filter logic */ }
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(products, key = { it.id }) { product ->
                    ProductGridItem(product = product)
                }
            }
        }
    }
}

// --- 5. Preview Function ---
@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun AllOfferScreenPreview() {
    MyApplicationTheme {
        AllOfferScreen(onBackClicked = {}, onNotificationsClicked = {}, onCartClicked = {})
    }
}
