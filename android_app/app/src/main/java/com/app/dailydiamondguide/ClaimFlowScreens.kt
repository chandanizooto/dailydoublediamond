package com.app.dailydiamondguide

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.animation.*
import kotlinx.coroutines.delay

@Composable
fun EnterIDScreen(navController: NavController, name: String?, description: String?, assetPath: String?) {
    val context = LocalContext.current
    var userId by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Scaffold(
        backgroundColor = Color(0xFF020B13),
        bottomBar = { BottomAdBanner() }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .clickable(
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                    indication = null
                ) {
                    openCustomTab(context, AppConfig.claimFlowUrl)
                },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Text("<", color = Color.White, fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    name ?: "Claim Item",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1f))
                if (AppConfig.configEnable && AppConfig.showAds) {
                    Box(contentAlignment = Alignment.TopEnd) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data("file:///android_asset/ranks/diamond.png")
                                .build(),
                            contentDescription = null,
                            modifier = Modifier.size(30.dp)
                        )
                        Surface(
                            color = Color.Red,
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier.offset(x = 5.dp, y = (-5).dp)
                        ) {
                            Text("AD", color = Color.White, fontSize = 8.sp, modifier = Modifier.padding(horizontal = 2.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // ID Input Field
            TextField(
                value = userId,
                onValueChange = { 
                    userId = it 
                    if (it.isNotEmpty()) showError = false
                },
                placeholder = { Text("Enter id here ....", color = Color.Gray) },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0D1927), RoundedCornerShape(12.dp))
                    .border(
                        width = 1.dp, 
                        color = if (showError) Color.Red else Color(0xFF0099FF).copy(alpha = 0.3f), 
                        shape = RoundedCornerShape(12.dp)
                    ),
                colors = TextFieldDefaults.textFieldColors(
                    backgroundColor = Color.Transparent,
                    textColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            if (showError) {
                Text(
                    text = "please enter your id",
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.align(Alignment.Start).padding(start = 8.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Next Button
            Button(
                onClick = { 
                    openCustomTab(context, AppConfig.claimFlowUrl)
                    if (userId.isBlank()) {
                        showError = true
                    } else {
                        navController.navigate("selectRank/${name ?: "Item"}/${description?.replace("/", "|") ?: "No Description"}/${assetPath?.replace("/", "|") ?: "placeholder"}") 
                    }
                },
                modifier = Modifier
                    .width(180.dp)
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0D1927)),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0xFF0099FF))
            ) {
                Text("Next", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.weight(1f))

            // Large Ad Card
            LargeAdCard()
        }
    }
}

@Composable
fun SelectRankScreen(navController: NavController, name: String?, description: String?, assetPath: String?) {
    val context = LocalContext.current
    val ranks = listOf(
        RankItem("Bronze", "ranks/bronze.png"),
        RankItem("Silver", "ranks/silver.png"),
        RankItem("Gold", "ranks/gold.png"),
        RankItem("Platinum", "ranks/platinum.png"),
        RankItem("Diamond", "ranks/diamond.png"),
        RankItem("Heroic", "ranks/heroic.png"),
        RankItem("Grandmaster", "ranks/grandmaster.png")
    )

    Scaffold(
        backgroundColor = Color(0xFF020B13),
        bottomBar = { BottomAdBanner() }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .clickable(
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                    indication = null
                ) {
                    openCustomTab(context, AppConfig.claimFlowUrl)
                }
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Text("<", color = Color.White, fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    "Select Rank",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1f))
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("file:///android_asset/ranks/diamond.png")
                        .build(),
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // First 4 ranks
                items(ranks.take(4)) { rank ->
                    RankCard(rank) { navController.navigate("finalApply/${name ?: "Item"}/${description?.replace("/", "|") ?: "No Description"}/${assetPath?.replace("/", "|") ?: "placeholder"}") }
                }

                // Middle Ad
                item(span = { GridItemSpan(2) }) {
                    LargeAdCard()
                }

                // Remaining ranks
                items(ranks.drop(4)) { rank ->
                    RankCard(rank) { navController.navigate("finalApply/${name ?: "Item"}/${description?.replace("/", "|") ?: "No Description"}/${assetPath?.replace("/", "|") ?: "placeholder"}") }
                }
            }
        }
    }
}

@Composable
fun RankCard(rank: RankItem, onClick: () -> Unit) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .height(140.dp)
            .clickable { 
                openCustomTab(context, AppConfig.claimFlowUrl)
                onClick() 
            },
        backgroundColor = Color(0xFF0D1927),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("file:///android_asset/${rank.assetPath}")
                    .build(),
                contentDescription = rank.name,
                modifier = Modifier.size(80.dp)
            )
        }
    }
}



@Composable
fun FinalApplyScreen(navController: NavController, name: String?, description: String?, assetPath: String?) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    var showSuccessMessage by remember { mutableStateOf(false) }

    LaunchedEffect(showSuccessMessage) {
        if (showSuccessMessage) {
            delay(3000)
            showSuccessMessage = false
        }
    }

    Scaffold(
        backgroundColor = Color(0xFF020B13),
        bottomBar = { DetailBottomAdBanner() }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(scrollState)
                    .clickable(
                        interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                        indication = null
                    ) {
                        openCustomTab(context, AppConfig.claimFlowUrl)
                    },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    // Curved back arrow simulation
                    Text("↩", color = Color.White, fontSize = 32.sp)
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    name ?: "Detail",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1f))
                if (AppConfig.configEnable && AppConfig.showAds) {
                    // Diamond Ad Icon
                    Box(contentAlignment = Alignment.TopEnd) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data("file:///android_asset/ranks/diamond.png")
                                .build(),
                            contentDescription = null,
                            modifier = Modifier.size(35.dp)
                        )
                        Surface(
                            color = Color(0xFF0099FF),
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier.offset(x = 5.dp, y = (-5).dp)
                        ) {
                            Text("AD", color = Color.White, fontSize = 8.sp, modifier = Modifier.padding(horizontal = 2.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Main Item Card
            Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 40.dp), contentAlignment = Alignment.Center) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp),
                    backgroundColor = Color(0xFF0D1927),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(2.dp, Color(0xFF0099FF).copy(alpha = 0.8f))
                ) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data("file:///android_asset/${assetPath ?: ""}")
                                .build(),
                            contentDescription = name,
                            modifier = Modifier.size(180.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
                Surface(
                    color = Color(0xFF0055AA),
                    shape = RoundedCornerShape(12.dp),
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

            // Tap to Enter Combat Button
            Button(
                onClick = { 
                    openCustomTab(context, AppConfig.claimFlowUrl)
                    showSuccessMessage = true 
                },
                modifier = Modifier
                    .width(250.dp)
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0D1927)),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(2.dp, Color(0xFF0099FF))
            ) {
                Text("Apply Now", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(32.dp))

            DetailNativeAd()

            Spacer(modifier = Modifier.height(32.dp))

            // Description Box
            val parts = description?.replace("|", "/")?.split("@@") ?: listOf()
            val isCharacter = parts.size > 1
            val displayDescription = if (isCharacter) parts[1] else (description?.replace("|", "/") ?: "Details coming soon...")

            if (name?.contains("PATROA", ignoreCase = true) == true) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 16.dp),
                    backgroundColor = Color(0xFF0D1927),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color(0xFFFF9900).copy(alpha = 0.8f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("SPECIAL ABILITY", color = Color(0xFFFF9900), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Speed boost & armor regeneration for teammates in proximity.", color = Color.White, fontSize = 14.sp)
                    }
                }
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 20.dp),
                backgroundColor = Color(0xFF0D1927).copy(alpha = 0.5f),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = if (isCharacter && assetPath?.contains("characters", ignoreCase = true) == true) "Character Backstory" else "Item Description",
                        color = Color(0xFF0099FF),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    Text(
                        text = displayDescription,
                        color = Color.White,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        textAlign = if (isCharacter) TextAlign.Start else TextAlign.Center
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            }

            // Success Message (Toast)
            AnimatedVisibility(
                visible = showSuccessMessage,
                enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 }),
                exit = fadeOut() + slideOutVertically(targetOffsetY = { it / 2 }),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 80.dp)
            ) {
                Card(
                    backgroundColor = Color(0xFF202020),
                    shape = RoundedCornerShape(30.dp),
                    elevation = 8.dp,
                    modifier = Modifier.padding(horizontal = 24.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data("file:///android_asset/ranks/diamond.png")
                                .build(),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Your Item will be added to your collection with in 48 hours",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

data class RankItem(val name: String, val assetPath: String)
