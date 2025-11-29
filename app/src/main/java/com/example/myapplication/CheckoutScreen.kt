package com.example.myapplication

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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

// --- 1. Top App Bar for the Checkout Screen ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutAppBar(
    onBackClicked: () -> Unit,
    onSearchClicked: () -> Unit
) {
    TopAppBar(
        title = { Text("My Checkout", fontWeight = FontWeight.Bold) },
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
            containerColor = colorResource(id = R.color.Primary), // Color from image
            titleContentColor = colorResource(id = R.color.Text),
            actionIconContentColor = colorResource(id = R.color.White),
            navigationIconContentColor = colorResource(id = R.color.White)
        )
    )
}

// --- 2. Composable for a single item in the checkout list ---
@SuppressLint("DefaultLocale")
@Composable
fun CheckoutListItem(
    item: CartItem,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Quantity on the left
            Text(
                text = "${item.quantity}PC",
                color = colorResource(id = R.color.Text),
                fontSize = 14.sp,
                modifier = Modifier.width(40.dp)
            )

            // Image
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Details
            Column(modifier = Modifier.weight(1f)) {
                Text(item.brand, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = colorResource(id = R.color.Text))
                Text(item.name, fontSize = 14.sp, color = colorResource(id = R.color.Text))
                Text(item.size, fontSize = 14.sp, color = colorResource(id = R.color.Text))
            }

            // Price
            Text(
                text = String.format("$%.2f", item.price),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(id = R.color.Text)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = Color.Gray.copy(alpha = 0.5f))
    }
}

// --- 3. Summary and "Pay now" section at the bottom ---
@Composable
fun CheckoutSummary(
    // 1. Add the onPayNowClicked parameter
    onPayNowClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Discount", color = colorResource(id = R.color.Text), fontSize = 16.sp)
            Text("$99.99", color = colorResource(id = R.color.Text), fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(color = Color.Gray.copy(alpha = 0.5f))
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Total", color = colorResource(id = R.color.Text), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("$99.99", color = colorResource(id = R.color.Text), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            // 2. Use the new parameter here
            onClick = { onPayNowClicked() },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.LightGray,
                contentColor = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Pay now", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}


// --- 4. Main Screen Composable that brings everything together ---
@Composable
fun CheckoutScreen(
    onBackClicked: () -> Unit = {},
    onSearchClicked: () -> Unit = {},
    // 3. Add the onPayNowClicked parameter to the screen's signature
    onPayNowClicked: () -> Unit = {}
) {
    // Sample data - In a real app, this would come from the cart or a ViewModel
    val checkoutItems = remember {
        listOf(
            CartItem(1, "Eros", "Versace", "100 ml", 99.99, 1, R.drawable.a1),
            CartItem(2, "Stronger With You", "Giorgio Armani", "100 ml", 99.99, 1, R.drawable.a2),
            CartItem(3, "Born in Roma", "Valentino", "100 ml", 99.99, 1, R.drawable.a3),
            CartItem(4, "Bleu de Chanel", "Chanel", "100 ml", 99.99, 1, R.drawable.a4),
            CartItem(5, "Sauvage", "Dior", "100 ml", 99.99, 1, R.drawable.a5)
        )
    }

    Scaffold(
        topBar = {
            CheckoutAppBar(
                onBackClicked = onBackClicked,
                onSearchClicked = onSearchClicked
            )
        },
        containerColor = colorResource(id = R.color.Primary) // Main background color from image
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(items = checkoutItems, key = { it.id }) { item ->
                    CheckoutListItem(item = item)
                }
            }

            // The summary and pay button are placed at the bottom
            // 4. Pass the event up from the CheckoutSummary
            CheckoutSummary(onPayNowClicked = onPayNowClicked)
        }
    }
}

// --- Preview Function ---
@Preview(showBackground = true, backgroundColor = 0xFF4A4039)
@Composable
fun CheckoutScreenPreview() {
    MyApplicationTheme {
        CheckoutScreen()
    }
}
