package com.ojiambo.sokohub.ui.screens.intent

// Layout imports - used to arrange and size UI elements
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

// Icons imports - used for the back arrow icon in the top bar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack

// Material3 UI component imports
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults

// Compose core imports
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// ✅ FIX 1: Import Android Intent - fixes all "Unresolved reference 'Intent'" errors
import android.content.Intent

// ✅ FIX 2: Import MediaStore - fixes "Unresolved reference 'MediaStore'" error
import android.provider.MediaStore

// ✅ FIX 3: Import toUri() extension - fixes "Unresolved reference 'toUri'" error
import androidx.core.net.toUri

// Navigation imports
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ojiambo.sokohub.navigation.ROUTE_HOME

object IntentRoutes {
    const val INTENT_SCREEN = "intent_screen"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntentScreens(navController: NavController) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Intent") },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigate(ROUTE_HOME)
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF6200EE),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            val mContext = LocalContext.current

            Spacer(modifier = Modifier.height(24.dp))

            // ---- BUTTON 1: Opens Mpesa via SIM Toolkit ----
            OutlinedButton(
                onClick = {
                    val simToolKitLaunchIntent =
                        mContext.packageManager.getLaunchIntentForPackage("com.android.stk")
                    simToolKitLaunchIntent?.let { mContext.startActivity(it) }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Text(text = "Pay With Mpesa")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ---- BUTTON 2: Opens email app with pre-filled fields ----
            OutlinedButton(
                onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND)
                    shareIntent.type = "text/plain"
                    shareIntent.putExtra(Intent.EXTRA_EMAIL, arrayOf("akinyiglory2@gmail.com"))
                    shareIntent.putExtra(Intent.EXTRA_SUBJECT, "subject")
                    shareIntent.putExtra(Intent.EXTRA_TEXT, "Hello, this is the email body")
                    mContext.startActivity(shareIntent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Text(text = "Email")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ---- BUTTON 3: Opens SMS app with pre-filled number and message ----
            OutlinedButton(
                onClick = {
                    val smsIntent = Intent(Intent.ACTION_SENDTO)
                    smsIntent.data = "smsto:0720245837".toUri()  // ✅ toUri() now resolves correctly
                    smsIntent.putExtra("sms_body", "Hello Glory, how was your day?")
                    mContext.startActivity(smsIntent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Text(text = "Send message")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ---- BUTTON 4: Opens phone dialer with pre-filled number ----
            OutlinedButton(
                onClick = {
                    val callIntent = Intent(Intent.ACTION_DIAL)
                    callIntent.data = "tel:0720245837".toUri()  // ✅ toUri() now resolves correctly
                    mContext.startActivity(callIntent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Text(text = "Call")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ---- BUTTON 5: Save (placeholder) ----
            OutlinedButton(
                onClick = { /* TODO: implement save logic */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Text(text = "Save")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ---- BUTTON 6: Opens camera app ----
            OutlinedButton(
                onClick = {
                    val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE) // ✅ MediaStore now resolves
                    if (cameraIntent.resolveActivity(mContext.packageManager) != null) {
                        mContext.startActivity(cameraIntent)
                    } else {
                        println("Camera app is not available")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Text(text = "Camera")
            }

        } // End of Column
    } // End of Scaffold content lambda
} // End of IntentScreens


@Preview(showBackground = true)
@Composable
fun IntentScreensPreview() {
    IntentScreens(navController = rememberNavController())
}