package com.ojiambo.sokohub.ui.screens.onboarding

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ojiambo.sokohub.R
import com.ojiambo.sokohub.navigation.ROUTE_REGISTER

@Composable
fun OnboardingScreen(navController: NavController) {

    val Purple = Color(0xFF6200EE)
    val DeepPurple = Color(0xFF4A00E0)
    val Pink = Color(0xFFE040FB)
    val Cyan = Color(0xFF00BCD4)
    val Yellow = Color(0xFFFFD600)
    val White = Color.White

    // Animations
    val logoScale = remember { Animatable(0.6f) }
    val logoAlpha = remember { Animatable(0f) }
    val contentAlpha = remember { Animatable(0f) }
    val buttonAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        logoScale.animateTo(1f, tween(700, easing = FastOutSlowInEasing))
        logoAlpha.animateTo(1f, tween(700))
        contentAlpha.animateTo(1f, tween(600))
        buttonAlpha.animateTo(1f, tween(500))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(DeepPurple, Purple, Color(0xFF9C27B0))
                )
            )
    ) {

        // Decorative blurred blobs
        Box(
            modifier = Modifier
                .size(220.dp)
                .offset(x = (-60).dp, y = (-40).dp)
                .blur(60.dp)
                .background(Pink.copy(alpha = 0.45f), CircleShape)
        )
        Box(
            modifier = Modifier
                .size(180.dp)
                .align(Alignment.TopEnd)
                .offset(x = 50.dp, y = 80.dp)
                .blur(50.dp)
                .background(Cyan.copy(alpha = 0.35f), CircleShape)
        )
        Box(
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.BottomStart)
                .offset(x = (-40).dp, y = 60.dp)
                .blur(55.dp)
                .background(Yellow.copy(alpha = 0.25f), CircleShape)
        )
        Box(
            modifier = Modifier
                .size(160.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 40.dp, y = 30.dp)
                .blur(50.dp)
                .background(Pink.copy(alpha = 0.3f), CircleShape)
        )

        // Main content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // Top badge
            Box(
                modifier = Modifier
                    .background(
                        Brush.horizontalGradient(listOf(Pink, Cyan)),
                        RoundedCornerShape(50.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .alpha(contentAlpha.value)
            ) {
                Text(
                    text = "🛍️ Kenya's #1 Shopping App",
                    color = White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }

            // Logo image with glowing ring
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .scale(logoScale.value)
                    .alpha(logoAlpha.value)
            ) {
                // Outer glow ring
                Box(
                    modifier = Modifier
                        .size(220.dp)
                        .background(
                            Brush.radialGradient(
                                listOf(Pink.copy(alpha = 0.4f), Color.Transparent)
                            ),
                            CircleShape
                        )
                )
                // Inner white circle
                Box(
                    modifier = Modifier
                        .size(170.dp)
                        .background(White.copy(alpha = 0.15f), CircleShape)
                )
                // Logo
                Image(
                    painter = painterResource(id = R.drawable.iconicon),
                    contentDescription = "SokoHub Logo",
                    modifier = Modifier
                        .size(130.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Fit
                )
            }

            // Text content
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.alpha(contentAlpha.value)
            ) {
                Text(
                    text = "Welcome to",
                    fontSize = 18.sp,
                    color = White.copy(alpha = 0.8f),
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Soko Hub",
                    fontSize = 44.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = White,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                // Colored underline accent
                Box(
                    modifier = Modifier
                        .size(width = 80.dp, height = 4.dp)
                        .background(
                            Brush.horizontalGradient(listOf(Yellow, Pink)),
                            RoundedCornerShape(2.dp)
                        )
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Discover thousands of products from\ntrusted sellers across Kenya.\nShop smarter. Save more. Live better.",
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    color = White.copy(alpha = 0.85f),
                    lineHeight = 24.sp
                )
            }

            // Feature pills
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.alpha(contentAlpha.value)
            ) {
                FeaturePill("⚡ Fast Delivery", Brush.horizontalGradient(listOf(Cyan, Purple)))
                FeaturePill("🔒 Secure M-Pesa Payments", Brush.horizontalGradient(listOf(Purple, Pink)))
                FeaturePill("🏷️ Best Deals Every Day", Brush.horizontalGradient(listOf(Pink, Yellow)))
            }

            // CTA Button
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.alpha(buttonAlpha.value)
            ) {
                Button(
                    onClick = { navController.navigate(ROUTE_REGISTER) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(listOf(Pink, Yellow)),
                                RoundedCornerShape(16.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Get Started 🚀",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Already have an account? Sign in",
                    color = White.copy(alpha = 0.7f),
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
fun FeaturePill(text: String, brush: Brush) {
    Box(
        modifier = Modifier
            .background(brush.let {
                // Use a semi-transparent white backing
                Brush.horizontalGradient(listOf(Color.White.copy(alpha = 0.15f), Color.White.copy(alpha = 0.1f)))
            }, RoundedCornerShape(50.dp))
            .background(Color.Transparent)
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Text(text = text, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
    }
}


@Preview(showBackground = true)
@Composable
fun OnboardingScreenPreview() {
    OnboardingScreen(navController = rememberNavController())
}