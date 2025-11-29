package com.example.myapplication

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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
import com.example.myapplication.ui.theme.Secondary
import com.example.myapplication.ui.theme.Third

// --- 1. Data Class to represent a cart item ---
data class CartItem(
    val id: Int,
    val name: String,
    val brand: String,
    val size: String,
    val price: Double,
    var quantity: Int,
    val imageRes: Int
)

// --- 2. Top App Bar for the Cart Screen ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartAppBar(
    onBackClicked: () -> Unit,
    onSearchClicked: () -> Unit
) {
    TopAppBar(
        title = { Text("My Bag") },
        navigationIcon = {
            IconButton(onClick = onBackClicked) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        actions = {
            IconButton(onClick = onSearchClicked) {
                Icon(Icons.Default.Search, contentDescription = "Search")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF483C32), // Matching image background
            titleContentColor = colorResource(id = R.color.Text),
            actionIconContentColor = Color.White,
            navigationIconContentColor = Color.White
        )
    )
}

// --- 3. Composable for a single item in the list ---
@SuppressLint("DefaultLocale")
@Composable
fun CartListItem(
    item: CartItem,
    onQuantityChange: (newQuantity: Int) -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Image
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Details and quantity
            Column(modifier = Modifier.weight(1f)) {
                Text(item.brand, fontSize = 16.sp, fontWeight = FontWeight.Bold, color =(Third))
                Text(item.name, fontSize = 14.sp, color =(Third))
                Text(item.size, fontSize = 14.sp, color =(Third))

                Spacer(modifier = Modifier.height(8.dp))

                // Quantity Stepper
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { if (item.quantity > 1) onQuantityChange(item.quantity - 1) },
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = colorResource(id = R.color.White))
                    }
                    Text(
                        text = "${item.quantity}",
                        color = (Secondary),
                        modifier = Modifier
                            .background(colorResource(id = R.color.White).copy(alpha = 0.3f), RoundedCornerShape(4.dp))
                            .padding(horizontal = 12.dp, vertical = 2.dp)
                    )
                    IconButton(
                        onClick = { onQuantityChange(item.quantity + 1) },
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Increase", tint = colorResource(id = R.color.White))
                    }
                }
            }

            // Price and Delete Icon
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.height(100.dp) // Match image height
            ) {
                Text(
                    text = String.format("$%.2f", item.price),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = (Third)
                )
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = colorResource(id = R.color.White))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = (Secondary))
    }
}

// --- 4. Summary and Checkout section at the bottom ---
@Composable
// --- START OF EDIT ---
// 1. Add onCheckoutClicked parameter to the signature
fun CartSummary(
    onCheckoutClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
// --- END OF EDIT ---
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Discount", color = (Third), fontSize = 16.sp)
            Text("$99.99", color = (Third), fontSize = 16.sp )
        }

        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(color = (Secondary))
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Total", color = (Third), fontSize = 18.sp)
            Text("$99.99", color = (Third), fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            // --- START OF EDIT ---
            // 2. Use the new onCheckoutClicked parameter
            onClick = { onCheckoutClicked() },
            // --- END OF EDIT ---
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.White),
                contentColor = colorResource(id = R.color.Primary)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Checkout", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}


// --- 5. Main Screen Composable that brings everything together ---
@Composable
fun CartScreen(
    onBackClicked: () -> Unit = {},
    onSearchClicked: () -> Unit = {},
    // --- START OF EDIT ---
    // 3. Add onCheckoutClicked to the function signature
    onCheckoutClicked: () -> Unit = {}
    // --- END OF EDIT ---
){
    // ... (sampleCartItems list remains the same)
    val sampleCartItems = remember {
        mutableStateListOf(
            CartItem(1, "Eros", "Versace", "100 ml", 99.99, 1, R.drawable.a1),
            CartItem(2, "Stronger With You", "Giorgio Armani", "100 ml", 99.99, 1, R.drawable.a2),
            CartItem(3, "Born in Roma", "Valentino", "100 ml", 99.99, 1, R.drawable.a3),
            CartItem(4, "Bleu de Chanel", "Chanel", "100 ml", 99.99, 1, R.drawable.a4),
            CartItem(5, "Sauvage", "Dior", "100 ml", 99.99, 1, R.drawable.a5),
            CartItem(6, "Acqua di Giò", "Giorgio Armani", "100 ml", 99.99, 1, R.drawable.a1),
            CartItem(7, "La Nuit De L'Homme", "YSL", "100 ml", 99.99, 1, R.drawable.a2),
            CartItem(8, "Aventus", "Creed", "100 ml", 99.99, 1, R.drawable.a3)
        )
    }

    Scaffold(
        topBar = {
            CartAppBar(
                onBackClicked = onBackClicked,
                onSearchClicked = onSearchClicked
            )
        },
        containerColor = Color(0xFF483C32) // Matching image background
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(
                    items = sampleCartItems,
                    key = { it.id } // Use a stable key for better performance
                ) { item ->
                    CartListItem(
                        item = item,
                        onQuantityChange = { newQuantity ->
                            val index = sampleCartItems.indexOf(item)
                            if (index != -1) {
                                sampleCartItems[index] = item.copy(quantity = newQuantity)
                            }
                        },
                        onDelete = {
                            sampleCartItems.remove(item)
                        }
                    )
                }
            }

            // The summary and checkout button are placed at the bottom
            // --- START OF EDIT ---
            // 4. Pass the onCheckoutClicked action down to CartSummary
            CartSummary(onCheckoutClicked = onCheckoutClicked)
            // --- END OF EDIT ---
        }
    }
}

// --- Preview Function ---
@Preview(showBackground = true)
@Composable
fun CartScreenPreview() {
    MyApplicationTheme {
        CartScreen(onSearchClicked = { /* Preview click action */ })
    }
}
