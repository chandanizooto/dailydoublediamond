package com.app.dailydiamondguide

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Share
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun HomeScreen(navController: NavController) {
    val categoryRows = listOf(
        CategoryItem("Diamond Characters", "Discover Unique Diamond Heroes with Epic Powers.", "others/ic_characters.png"),
        CategoryItem("Pets", "Pets With Powers: Win Battles Faster!", "others/pets_detective panda.jpg"),
        CategoryItem("Play Game", "Let's Play Game", "others/play game.png"),
        CategoryItem("Bundles", "Get Stylish Outfits & Gear in One Bundle!", "others/ic_bundles.png"),
        CategoryItem("Weapons", "Arm Yourself with Power and Style to Defeat Enemies.", "others/weapon.png"),
        CategoryItem("Vehicles", "Vehicles boost your speed and help you outrun enemies.", "others/vehicle.jpeg"),
        CategoryItem("Diamond Tips & Tricks", "Quick Tips to Earn More Diamonds Fast.", "others/diamond_tips_trick.avif") // Note: check if this is in assets
    )

    val gridItems = listOf(
        CategoryItem("Emotes", "", "others/e9.png"),
        CategoryItem("Calculator", "", "others/calculator.avif"),
        CategoryItem("Parachute", "", "parachutes/p13.webp"),
        CategoryItem("Share App", "", "others/ic_share.png"), 
        CategoryItem("Privacy Policy", "", "others/privcy policy.jpg"),
        CategoryItem("Play Game", "", "others/play game.png")
    )

    val context = LocalContext.current

    Scaffold(
        backgroundColor = Color(0xFF020B13),
        bottomBar = { BottomAdBanner() }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .clickable(
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                    indication = null
                ) {
                    openCustomTab(context, AppConfig.homeUrl)
                },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Hero Banner
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Daily Diamond Guide for FF",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clickable { openCustomTab(context, AppConfig.homeUrl) }
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            // First 3 Rows
            items(categoryRows.take(3)) { item ->
                CategoryCard(item) {
                    openCustomTab(context, AppConfig.homeUrl)
                    navigate(navController, item.title, context)
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // First Native Ad
            item {
                LargeAdCard("Enter the Warzone")
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Next 4 Rows
            items(categoryRows.drop(3)) { item ->
                CategoryCard(item) {
                    openCustomTab(context, AppConfig.homeUrl)
                    navigate(navController, item.title, context)
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Second Native Ad
            item {
                LargeAdCard("Team Up Now")
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Grid Items
            item {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    gridItems.chunked(2).forEach { rowItems ->
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            rowItems.forEach { item ->
                                SmallGridCard(item.title, item.assetPath, Modifier.weight(1f)) {
                                    openCustomTab(context, AppConfig.homeUrl)
                                    if (item.title == "Share App") {
                                        val sendIntent = Intent().apply {
                                            action = Intent.ACTION_SEND
                                            putExtra(Intent.EXTRA_TEXT, "Check out the Daily Diamond Guide for FF app! Get it on the Play Store.")
                                            type = "text/plain"
                                        }
                                        val shareIntent = Intent.createChooser(sendIntent, null)
                                        context.startActivity(shareIntent)
                                      } else {
                                          navigate(navController, item.title, context)
                                      }
                                }
                            }
                            if (rowItems.size == 1) Spacer(Modifier.weight(1f))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

fun navigate(navController: NavController, title: String, context: android.content.Context) {
    when (title) {
        "Calculator" -> navController.navigate("calculator")
        "Diamond Characters" -> navController.navigate("characters")
        "Pets" -> navController.navigate("pets")
        "Bundles" -> navController.navigate("bundles")
        "Weapons" -> navController.navigate("weapons")
        "Vehicles" -> navController.navigate("vehicles")
        "Diamond Tips & Tricks" -> navController.navigate("tips")
        "Parachute" -> navController.navigate("parachute")
        "Emotes" -> navController.navigate("emotes")
        "Play Game" -> {
            openCustomTab(context, AppConfig.homeUrl)
        }
        "Privacy Policy" -> {
            openCustomTab(context, "https://yieldmonk.com/app-privacy-policy/")
        }
    }
}



@Composable
fun HeaderTitle() {
    // Kept for reference or if used elsewhere, but removed from HomeScreen main layout
}

@Composable
fun CategoryCard(item: CategoryItem, onClick: () -> Unit) {
    Box(modifier = Modifier.padding(top = 12.dp)) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .clickable { onClick() },
            backgroundColor = Color(0xFF0D1927),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.5f))
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Icon
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data("file:///android_asset/${item.assetPath}")
                            .build(),
                        contentDescription = item.title,
                        modifier = Modifier.size(70.dp)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.description,
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            lineHeight = 18.sp
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(40.dp)) // Space for the arrow button
                }

                // Arrow Button at bottom right
                Surface(
                    color = Color(0xFF0099FF),
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp)
                        .size(24.dp)
                ) {
                    Icon(
                        Icons.Default.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.padding(4.dp)
                    )
                }
                
                // AD badge for Play Game
                if (item.title == "Play Game" && AppConfig.configEnable && AppConfig.showAds) {
                    Surface(
                        color = Color.LightGray,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 10.dp, y = (-10).dp)
                    ) {
                        Text(
                            "AD",
                            color = Color.Black,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }

        Surface(
            color = Color(0xFF0066AA),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(y = (-12).dp, x = (-16).dp)
        ) {
            Text(
                text = item.title,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun SmallGridCard(title: String, assetPath: String, modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    Card(
        modifier = modifier
            .height(120.dp)
            .clickable { onClick() },
        backgroundColor = Color(0xFF0D1927),
        shape = RoundedCornerShape(15.dp),
        border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            if (title == "Share App") {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            } else {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("file:///android_asset/${assetPath}")
                        .build(),
                    contentDescription = title,
                    modifier = Modifier.size(50.dp)
                )
            }
        }
    }
}


data class CategoryItem(val title: String, val description: String, val assetPath: String)

