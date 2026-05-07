package com.app.dailydiamondguide

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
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
fun CharacterDetailScreen(navController: NavController, name: String?, description: String?, assetPath: String?) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF020B13))
            .verticalScroll(rememberScrollState())
            .clickable(
                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                indication = null
            ) {
                openCustomTab(context, AppConfig.charactersUrl)
            }
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Text("<", color = Color.White, fontSize = 24.sp)
            }
            Spacer(modifier = Modifier.weight(1f))
            Text(
                name ?: "Character",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.weight(1.3f))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Character Card
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp), contentAlignment = Alignment.Center) {
            Card(
                modifier = Modifier.fillMaxWidth().height(250.dp),
                backgroundColor = Color(0xFF0D1927),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.5f))
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data("file:///android_asset/${assetPath ?: ""}")
                            .build(),
                        contentDescription = name,
                        modifier = Modifier
                            .size(180.dp)
                            .background(Color(0xFF0099FF).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        colorFilter = ColorFilter.tint(Color(0xFFB3E5FC), BlendMode.Darken),
                        contentScale = ContentScale.Fit
                    )
                }
            }
            Surface(
                color = Color(0xFF1A5A8E),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.align(Alignment.TopCenter).offset(y = (-15).dp)
            ) {
                Text(
                    name ?: "",
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 40.dp, vertical = 8.dp),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Claim Now Button
        Button(
            onClick = { 
                openCustomTab(context, AppConfig.charactersUrl)
                navController.navigate("enterID/${name ?: "Character"}/${description ?: "No Description"}/${assetPath?.replace("/", "|") ?: "placeholder"}") 
            },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .width(200.dp)
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0D1927)),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0xFF0099FF))
        ) {
            Text("Claim Now", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(32.dp))
        
        DetailNativeAd()

        Spacer(modifier = Modifier.height(32.dp))

        // Description Box
        val displayDescription = description?.replace("|", "/")?.split("@@")?.firstOrNull() ?: "Details coming soon..."
        
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 40.dp),
            backgroundColor = Color(0xFF0D1927).copy(alpha = 0.5f),
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.6f))
        ) {
            Text(
                text = displayDescription,
                color = Color.White,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
        DetailBottomAdBanner()
    }
}
