package com.app.dailydiamondguide

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import android.content.Intent
import android.net.Uri
import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest

fun openCustomTab(context: android.content.Context, url: String) {
    if (!url.contains("app-privacy-policy") && (!AppConfig.configEnable || !AppConfig.showAds)) return
    try {
        val customTabsIntent = CustomTabsIntent.Builder()
            .setShowTitle(true)
            .build()
        customTabsIntent.launchUrl(context, Uri.parse(url))
    } catch (e: Exception) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    }
}

@Composable
fun DetailNativeAd() {
    if (!AppConfig.configEnable || !AppConfig.showAds) return
    val context = LocalContext.current
    val adUrl = AppConfig.homeUrl
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clickable { openCustomTab(context, adUrl) },
        backgroundColor = Color(0xFF0D1927),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFF0099FF))
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(120.dp)) {
                // Background image placeholder
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("file:///android_asset/others/calculator.avif")
                        .build(),
                    contentDescription = "Ad Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                
                // Ad Badge
                Surface(
                    color = Color(0xFF0099FF),
                    shape = RoundedCornerShape(bottomEnd = 8.dp, topStart = 12.dp),
                    modifier = Modifier.align(Alignment.TopStart)
                ) {
                    Text("Ad", color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            
            Row(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icon
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("file:///android_asset/characters/char_homer.png")
                        .build(),
                    contentDescription = "Ad Icon",
                    modifier = Modifier.size(50.dp).background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column {
                    Text("★★★★★", color = Color(0xFFFFD700), fontSize = 14.sp)
                    Text("Achieve F Fire Glory!", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Don't miss exclusive-time deals and perks in F Fire!", color = Color.LightGray, fontSize = 10.sp, lineHeight = 14.sp)
                }
            }
            
            Button(
                onClick = { openCustomTab(context, adUrl) },
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0099FF)),
                shape = RoundedCornerShape(50),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp).padding(bottom = 12.dp).height(45.dp)
            ) {
                Text("Apply Now", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun LargeAdCard(buttonText: String = "Begin Your Battle") {
    if (!AppConfig.configEnable || !AppConfig.showAds) return
    val context = LocalContext.current
    val adUrl = AppConfig.homeUrl
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable { openCustomTab(context, adUrl) },
        backgroundColor = Color(0xFF0D1927),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFF0099FF))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Surface(
                color = Color(0xFF0099FF),
                shape = RoundedCornerShape(bottomEnd = 12.dp),
                modifier = Modifier.align(Alignment.TopStart)
            ) {
                Text("Ad", color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), fontSize = 12.sp)
            }
            
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("file:///android_asset/others/calculator.avif")
                        .build(),
                    contentDescription = "Ad Banner",
                    modifier = Modifier.weight(1f).fillMaxWidth().padding(bottom = 8.dp),
                    contentScale = ContentScale.Crop
                )
                Button(
                    onClick = { openCustomTab(context, adUrl) },
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0099FF)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(45.dp)
                ) {
                    Text(buttonText, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun DetailBottomAdBanner() {
    if (!AppConfig.configEnable || !AppConfig.showAds) return
    val context = LocalContext.current
    val adUrl = AppConfig.homeUrl

    Surface(
        color = Color(0xFF020B13),
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .clickable { openCustomTab(context, adUrl) }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("file:///android_asset/others/diamond_tips_trick.avif")
                        .build(),
                    contentDescription = "Ad Icon",
                    modifier = Modifier.size(45.dp).background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Surface(
                    color = Color(0xFF0099FF),
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.align(Alignment.TopStart).offset(x = (-6).dp, y = (-6).dp)
                ) {
                    Text("AD", color = Color.White, fontSize = 8.sp, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp), fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Become the F Fire Hero!", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Immerse yourself in F Fire's thrilling expe...", color = Color.LightGray, fontSize = 12.sp, maxLines = 1)
            }
            Button(
                onClick = { openCustomTab(context, adUrl) },
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0099FF)),
                shape = RoundedCornerShape(50)
            ) {
                Text("Install", color = Color.White)
            }
        }
    }
}

@Composable
fun BottomAdBanner() {
    if (!AppConfig.configEnable || !AppConfig.showAds) return
    val context = LocalContext.current
    val adUrl = AppConfig.homeUrl
    
    Surface(
        color = Color(0xFF004488),
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .clickable { openCustomTab(context, adUrl) }
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Ascend to Victory in F Fire!", color = Color.White, fontSize = 12.sp)
            Button(
                onClick = { openCustomTab(context, adUrl) },
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0099FF))
            ) {
                Text("Play Now", color = Color.White)
            }
        }
    }
}

