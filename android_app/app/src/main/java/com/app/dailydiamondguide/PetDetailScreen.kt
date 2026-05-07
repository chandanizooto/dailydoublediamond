package com.app.dailydiamondguide

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext

@Composable
fun PetDetailScreen(navController: NavController, name: String?, description: String?, assetPath: String?) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF000000))
            .verticalScroll(rememberScrollState())
            .clickable(
                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                indication = null
            ) {
                openCustomTab(context, AppConfig.petsUrl)
            }
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = name?.lowercase()?.replaceFirstChar { it.uppercase() } ?: "Pet Detail",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.weight(1.3f))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Main Card with Image
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                backgroundColor = Color(0xFF121212),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, Color(0xFF0099FF).copy(alpha = 0.6f))
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Spacer(modifier = Modifier.height(20.dp))
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data("file:///android_asset/${assetPath ?: ""}")
                            .build(),
                        contentDescription = name,
                        modifier = Modifier
                            .size(150.dp)
                            .background(Color(0xFF0099FF).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        colorFilter = ColorFilter.tint(Color(0xFFB3E5FC), BlendMode.Darken),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            // Sub-header (Pet Name)
            Surface(
                color = Color(0xFF005588),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .offset(y = (-15).dp)
                    .width(180.dp)
            ) {
                Text(
                    text = name ?: "",
                    color = Color.White,
                    modifier = Modifier.padding(vertical = 8.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Claim Now Button
        Button(
            onClick = { 
                openCustomTab(context, AppConfig.petsUrl)
                navController.navigate("enterID/${name ?: "Pet"}/${description ?: "No Description"}/${assetPath?.replace("/", "|") ?: "placeholder"}") 
            },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .width(180.dp)
                .height(50.dp)
                .border(2.dp, Color(0xFF0099FF), RoundedCornerShape(10.dp)),
            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0D1927)),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                "Claim Now",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(30.dp))
        
        DetailNativeAd()

        Spacer(modifier = Modifier.height(30.dp))

        // Description Box
        val displayDescription = description?.replace("|", "/")?.split("@@")?.firstOrNull() ?: "No description available."
        
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            backgroundColor = Color(0xFF0D1927),
            shape = RoundedCornerShape(15.dp),
            border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.5f))
        ) {
            Text(
                text = displayDescription,
                color = Color.White,
                modifier = Modifier.padding(16.dp),
                fontSize = 14.sp,
                lineHeight = 20.sp,
                textAlign = TextAlign.Center
            )
        }
        
        Spacer(modifier = Modifier.height(40.dp))
        DetailBottomAdBanner()
    }
}
