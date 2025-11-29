package com.example.myapplication

import androidx.compose.foundation.layout.*import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

// 1. Data class to represent an address
data class Address(
    val id: Int,
    val fullAddress: String,
    val phoneNumber: String
)

// 2. Top App Bar for the Address Screen
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddressAppBar(onBackClicked: () -> Unit) {
    TopAppBar(
        title = { Text("Location", fontWeight = FontWeight.Bold) },
        navigationIcon = {
            IconButton(onClick = onBackClicked) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = colorResource(id = R.color.Primary), // Matching background color
            titleContentColor = colorResource(id = R.color.Text),
            navigationIconContentColor = Color.White
        )
    )
}

// 3. Composable for a single address item in the list
@Composable
fun AddressListItem(address: Address, onEditClicked: () -> Unit) {
    // --- START OF EDIT ---
    // This is now a simple, repeatable item for all addresses
    Column(Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
        Row(
            verticalAlignment = Alignment.Top,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Use LocationOn icon for all address details
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Address Location",
                tint = colorResource(id = R.color.White),
                modifier = Modifier.padding(top = 4.dp)
            )
            Spacer(Modifier.width(16.dp))

            // Address details
            Text(
                text = "${address.fullAddress}\n${address.phoneNumber}",
                color = colorResource(id = R.color.Text),
                lineHeight = 22.sp,
                modifier = Modifier.weight(1f)
            )

            // Edit icon
            IconButton(onClick = onEditClicked, modifier = Modifier.size(24.dp)) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit Address",
                    tint = colorResource(id = R.color.White)
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        HorizontalDivider(color = Color.Gray.copy(alpha = 0.5f))
    }
    // --- END OF EDIT ---
}

// --- START OF EDIT ---
// 4. New Composable for the static "My Address" title
@Composable
fun MyAddressTitle() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "My Address",
            tint = colorResource(id = R.color.White)
        )
        Spacer(Modifier.width(16.dp))
        Text(
            text = "My Address",
            fontWeight = FontWeight.Bold,
            color = colorResource(id = R.color.Text),
            fontSize = 18.sp
        )
    }
}
// --- END OF EDIT ---

// 5. Main Screen Composable
@Composable
fun AddressScreen(
    onBackClicked: () -> Unit,
    onAddNewAddressClicked: () -> Unit,
    onEditAddressClicked: (addressId: Int) -> Unit
) {
    // Sample data - in a real app, this would come from a ViewModel
    val userAddresses = remember {
        listOf(
            Address(
                id = 1,
                fullAddress = "Cambodia, Phnom Penh, Tuol Tumpoung\nMengchu",
                phoneNumber = "012 3456789"
            ),
            Address(
                id = 2,
                fullAddress = "Street 2002, Sen Sok, Phnom Penh, Cambodia\nLeap",
                phoneNumber = "088 7788999"
            )
        )
    }

    Scaffold(
        containerColor = colorResource(id = R.color.Primary),
        topBar = { AddressAppBar(onBackClicked = onBackClicked) },
        bottomBar = {
            // Button is fixed at the bottom
            Button(
                onClick = { onAddNewAddressClicked() },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.White),
                    contentColor = colorResource(id = R.color.Primary)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(50.dp)
            ) {
                Text("Add new address", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    ) { innerPadding ->
        // --- START OF EDIT ---
        // Use a Column to place the title above the scrollable list
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            // Static title that does not scroll
            MyAddressTitle()

            // Scrollable list of addresses
            LazyColumn {
                items(userAddresses, key = { it.id }) { address ->
                    AddressListItem(
                        address = address,
                        onEditClicked = { onEditAddressClicked(address.id) }
                    )
                }
            }
        }
        // --- END OF EDIT ---
    }
}

// --- Preview Function ---
@Preview(showBackground = true, backgroundColor = 0xFF4A4039)
@Composable
fun AddressScreenPreview() {
    MyApplicationTheme {
        AddressScreen(
            onBackClicked = {},
            onAddNewAddressClicked = {},
            onEditAddressClicked = {}
        )
    }
}
