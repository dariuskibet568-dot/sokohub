package com.ojiambo.sokohub.ui.screens.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ojiambo.sokohub.navigation.ROUTE_HOME
import com.ojiambo.sokohub.navigation.ROUTE_INTENT
import com.ojiambo.sokohub.navigation.ROUTE_LOGIN

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {

    val darkPurple = Color(0xFF1A0033)
    val accentPink = Color(0xFFE040FB)
    val white = Color.White
    val lightPurple = Color(0xFFCE93D8)

    var selectedIndex: Int by remember { mutableStateOf(0) }

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "About",
                        color = white,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = white
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = darkPurple,
                    titleContentColor = white,
                    navigationIconContentColor = white
                )
            )
        },

        bottomBar = {
            NavigationBar(containerColor = darkPurple) {
                NavigationBarItem(
                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Home",
                            tint = if (selectedIndex == 0) accentPink else lightPurple
                        )
                    },
                    label = {
                        Text("Home", color = if (selectedIndex == 0) accentPink else lightPurple)
                    },
                    selected = selectedIndex == 0,
                    onClick = {
                        selectedIndex = 0
                        navController.navigate(ROUTE_HOME)
                    }
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            Icons.Default.Favorite,
                            contentDescription = "Intent",
                            tint = if (selectedIndex == 1) accentPink else lightPurple
                        )
                    },
                    label = {
                        Text("Intent", color = if (selectedIndex == 1) accentPink else lightPurple)
                    },
                    selected = selectedIndex == 1,
                    onClick = {
                        selectedIndex = 1
                        navController.navigate(ROUTE_INTENT)
                    }
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "Login",
                            tint = if (selectedIndex == 2) accentPink else lightPurple
                        )
                    },
                    label = {
                        Text("Login", color = if (selectedIndex == 2) accentPink else lightPurple)
                    },
                    selected = selectedIndex == 2,
                    onClick = {
                        selectedIndex = 2
                        navController.navigate(ROUTE_LOGIN)
                    }
                )
            }
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = accentPink
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add", tint = white)
            }
        },

        containerColor = Color(0xFFF5F5F5),

        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // ---- CARD 1: Blue ----
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1565C0)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {

                        Text(
                            text = "SokoHub Store",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = white
                        )
                        Text(
                            text = "Online Marketplace",
                            fontSize = 14.sp,
                            color = Color(0xFFBBDEFB)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Phone,
                                contentDescription = "Phone",
                                tint = white,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "  +254 720 245 837",
                                color = white,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "✉  sokohub@gmail.com",
                                color = white,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        TextButton(onClick = { navController.navigate(ROUTE_HOME) }) {
                            Text(text = "Visit Store →", color = white, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // ---- CARD 2: Red ----
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFC62828)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {

                        Text(
                            text = "Customer Support",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = white
                        )
                        Text(
                            text = "Help & Assistance",
                            fontSize = 14.sp,
                            color = Color(0xFFFFCDD2)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Phone,
                                contentDescription = "Phone",
                                tint = white,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "  +254 700 000 001",
                                color = white,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "✉  support@sokohub.com",
                                color = white,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        TextButton(onClick = { navController.navigate(ROUTE_INTENT) }) {
                            Text(text = "Contact Us →", color = white, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // ---- CARD 3: Orange ----
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF57F17)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {

                        Text(
                            text = "My Account",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = white
                        )
                        Text(
                            text = "Manage your profile",
                            fontSize = 14.sp,
                            color = Color(0xFFFFF9C4)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Phone,
                                contentDescription = "Phone",
                                tint = white,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "  +254 720 245 837",
                                color = white,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "✉  myaccount@sokohub.com",
                                color = white,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        TextButton(onClick = { navController.navigate(ROUTE_LOGIN) }) {
                            Text(text = "Login →", color = white, fontWeight = FontWeight.Bold)
                        }
                    }
                }

            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun AboutScreenPreview() {
    AboutScreen(navController = rememberNavController())
}