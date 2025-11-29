package com.example.myapplication

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

// --- Data class for Payment Methods ---
data class PaymentMethod(
    val name: String,
    @DrawableRes val iconRes: Int
)

// --- 1. Top App Bar ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmOrderAppBar(onBackClicked: () -> Unit) {
    TopAppBar(
        title = { Text("Confirm Order", fontWeight = FontWeight.Bold) },
        navigationIcon = {
            IconButton(onClick = onBackClicked) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = colorResource(id = R.color.Primary), // Color from image
            titleContentColor = colorResource(id = R.color.Text),
            navigationIconContentColor = Color.White
        )
    )
}

// --- 2. Location Section ---
@Composable
fun LocationSection(
    // 1. Add a parameter to handle the click event
    onLocationIconClicked: () -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
        Text(
            "Location",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(id = R.color.Text)
        )
        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.Top) {
            // 2. Make the Icon clickable
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Change Location",
                tint = Color.LightGray,
                modifier = Modifier
                    .padding(top = 4.dp)
                    .clickable { onLocationIconClicked() }
            )
            Spacer(Modifier.width(16.dp))
            Text(
                text = "Cambodia, Phnom Penh, Tuol Tumpoung\nMengchu, 012 3456789",
                color = colorResource(id = R.color.Text),
                lineHeight = 22.sp
            )
        }
    }
}

// --- 3. Payment Method Section ---
@Composable
fun PaymentMethodSection(
    paymentMethods: List<PaymentMethod>,
    selectedMethod: PaymentMethod,
    onMethodSelected: (PaymentMethod) -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
        Text(
            "Payment method",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(id = R.color.Text)
        )
        Spacer(Modifier.height(16.dp))
        paymentMethods.forEach { method ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onMethodSelected(method) }
                    .padding(vertical = 8.dp)
            ) {
                Image(
                    painter = painterResource(id = method.iconRes),
                    contentDescription = method.name,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(4.dp))
                )
                Spacer(Modifier.width(16.dp))
                Text(
                    text = method.name,
                    color = colorResource(id = R.color.Text),
                    modifier = Modifier.weight(1f)
                )
                RadioButton(
                    selected = (method == selectedMethod),
                    onClick = { onMethodSelected(method) },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = colorResource(id = R.color.Text),
                        unselectedColor = colorResource(id = R.color.White)
                    )
                )
            }
        }
    }
}

// --- 4. Order Summary Section ---
@Composable
fun FinalOrderSummary() {
    // Add top padding to create space from the section above
    Column(modifier = Modifier.padding(16.dp).padding(top = 16.dp)) {
        Text(
            "Order Summary",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(id = R.color.Text)
        )
        Spacer(Modifier.height(8.dp))
        HorizontalDivider(color = Color.Gray.copy(alpha = 0.5f))
        Spacer(Modifier.height(12.dp))

        // Subtotal
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Subtotal", color = colorResource(id = R.color.Text))
            Text("$99.99", color = colorResource(id = R.color.Text), fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(8.dp))

        // Delivery fee
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Delivery fee", color = colorResource(id = R.color.Text))
            Text("$99.99", color = colorResource(id = R.color.Text), fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(24.dp))

        // Discount
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Discount", color = colorResource(id = R.color.Text))
            Text("$99.99", color = colorResource(id = R.color.Text), fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(8.dp))
        HorizontalDivider(color = Color.Gray.copy(alpha = 0.5f))
        Spacer(Modifier.height(8.dp))

        // Total
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Total", color = colorResource(id = R.color.Text), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text("$99.99", color = colorResource(id = R.color.Text), fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }

        Spacer(Modifier.height(24.dp))

        // Pay now Button
        Button(
            onClick = { /* TODO: Final payment processing */ },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.LightGray,
                contentColor = colorResource(id = R.color.Primary)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Pay now", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}


// --- 5. Main Screen Composable ---
@Composable
fun ConfirmOrderScreen(
    onBackClicked: () -> Unit = {},
    // 3. Add the navigation parameter here
    onLocationIconClicked: () -> Unit = {}
) {
    // Sample Data
    val paymentMethods = remember {
        listOf(
            // NOTE: Replace R.drawable.a1 with your actual payment icons when you have them
            PaymentMethod("Cash", R.drawable.a1),
            PaymentMethod("Credit or Debit Card", R.drawable.a1),
            PaymentMethod("ABA Pay", R.drawable.a1),
            PaymentMethod("ACLEDA Pay", R.drawable.a1),
        )
    }
    var selectedMethod by remember { mutableStateOf(paymentMethods.first()) }

    Scaffold(
        topBar = { ConfirmOrderAppBar(onBackClicked = onBackClicked) },
        containerColor = colorResource(id = R.color.Primary)
    ) { innerPadding ->
        LazyColumn(Modifier.padding(innerPadding)) {
            // 4. Pass the click event down to the LocationSection
            item { LocationSection(onLocationIconClicked = onLocationIconClicked) }
            item {
                PaymentMethodSection(
                    paymentMethods = paymentMethods,
                    selectedMethod = selectedMethod,
                    onMethodSelected = { selectedMethod = it }
                )
            }
            // Move FinalOrderSummary inside the LazyColumn
            item {
                FinalOrderSummary()
            }
        }
    }
}

// --- Preview ---
@Preview(showBackground = true)
@Composable
fun ConfirmOrderScreenPreview() {
    MyApplicationTheme {
        // Update the preview to prevent build errors
        ConfirmOrderScreen(onLocationIconClicked = {})
    }
}
