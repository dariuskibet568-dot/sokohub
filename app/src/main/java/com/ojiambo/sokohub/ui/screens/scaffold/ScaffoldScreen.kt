package com.ojiambo.sokohub.ui.screens.scaffold

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun ScaffoldScreen(navController: NavController) {

    val darkPurple = Color(0xFF1A0033)
    val mediumPurple = Color(0xFF4A0080)
    val accentPink = Color(0xFFE040FB)
    val white = Color.White
    val lightPurple = Color(0xFFCE93D8)

    var selectedIndex: Int by remember { mutableStateOf(0) }

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Soko Hub",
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
                            contentDescription = "Favorites",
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

        containerColor = Color.White,

        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Welcome to Soko Hub",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = mediumPurple
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "This is where the main content goes.",
                    fontSize = 15.sp,
                    color = darkPurple
                )
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun ScaffoldScreenPreview() {
    ScaffoldScreen(navController = rememberNavController())
}