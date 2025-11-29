package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    onNavigationIconClick: () -> Unit,
    onSearchClick: () -> Unit,
    onCartClick: () -> Unit
) {
    TopAppBar(
        title = {
            Text("ScentHub")
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = colorResource(id = R.color.Primary),
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
        ),
        navigationIcon = {
            IconButton(onClick = { onNavigationIconClick() }) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        },
        actions = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.clickable(onClick = onSearchClick)
                )
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notification",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.clickable(onClick = {})
                )
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Cart",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.clickable(onClick = onCartClick),
                )
            }
            Spacer(Modifier.width(10.dp))
        },
    )
}

@Composable
fun NavigationDrawer(
    drawerState: DrawerState,
    navController: NavController,
    onLogOutClick: () -> Unit,
    content: @Composable () -> Unit
) {
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(300.dp),
                drawerContainerColor = colorResource(id = R.color.Text),
                drawerContentColor = colorResource(id = R.color.Primary),
                drawerShape = RoundedCornerShape(topEnd = 0.dp, bottomEnd = 0.dp)
            ) {
                // Profile Section
                Row(
                    modifier = Modifier
                        .padding(start = 20.dp, top = 50.dp, bottom = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.a5),
                        contentDescription = "Profile",
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape),
                    )
                    Spacer(Modifier.width(20.dp))
                    Text(
                        "Meng Chu",
                        style = TextStyle(
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                            ,color = colorResource(id = R.color.Primary)
                        )
                    )
                }

                HorizontalDivider(thickness = 1.dp)

                // Links Section
                ListOfLink(
                    navController = navController,
                    onExitClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    onLogOutClick = onLogOutClick
                )
            }
        }
    ) {
        content()
    }
}

@Composable
fun ListOfLink(
    navController: NavController,
    onExitClick: () -> Unit,
    onLogOutClick: () -> Unit
) {
    val lists = listOf(
        "My Account",
        "Security",
        "Payment",
        "Language",
        "Log Out",
        "Exit"
    )

    LazyColumn(Modifier.padding(top = 20.dp)) {
        items(lists) { list ->
            Text(
                text = list,
                style = TextStyle(fontSize = 16.sp),
                color = colorResource(id = R.color.Primary),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        onClick = {
                            // This when statement handles all the navigation logic
                            when (list) {
                                "My Account" -> navController.navigate("MyAccount")
                                "Log Out" -> onLogOutClick()
                                "Exit" -> onExitClick()
                            }
                        },
                    )
                    .padding(horizontal = 20.dp, vertical = 12.dp),
            )
        }
    }
}
