package com.app.dailydiamondguide

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun CalculatorScreen(navController: NavController) {
    val context = LocalContext.current
    var amount by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("0.00") }
    val scrollState = rememberScrollState()

    Scaffold(
        backgroundColor = Color(0xFF020B13),
        bottomBar = { DetailBottomAdBanner() }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(scrollState)
                .clickable(
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                    indication = null
                ) {
                    openCustomTab(context, AppConfig.calculatorUrl)
                },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { 
                    openCustomTab(context, AppConfig.calculatorUrl)
                    navController.popBackStack() 
                }) {
                    // Curved back arrow simulation
                    Text("↩", color = Color.White, fontSize = 32.sp)
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    "Calculator",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1f))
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

            Spacer(modifier = Modifier.height(20.dp))

            // Main Calculator Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                backgroundColor = Color(0xFF0D1927),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, Color(0xFF0099FF).copy(alpha = 0.8f))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Dark Input Field
                    TextField(
                        value = amount,
                        onValueChange = { amount = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Black, RoundedCornerShape(12.dp))
                            .border(1.dp, Color.DarkGray, RoundedCornerShape(12.dp)),
                        colors = TextFieldDefaults.textFieldColors(
                            backgroundColor = Color.Black,
                            textColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Glow Count Button
                    Button(
                        onClick = {
                            openCustomTab(context, AppConfig.calculatorUrl)
                            val input = amount.toDoubleOrNull() ?: 0.0
                            // Example logic: 1 Dollar = 71.5 Diamonds
                            result = String.format("%.2f", input / 71.5)
                        },
                        modifier = Modifier
                            .width(200.dp)
                            .height(50.dp)
                            .border(2.dp, Color(0xFF0099FF), RoundedCornerShape(12.dp)),
                        colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0D1927)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Count Now", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                "Buying this much diamond will cost :",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start).padding(start = 24.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Blue Result Pill
            Surface(
                color = Color(0xFF33B5FF), // Bright blue from your image
                shape = RoundedCornerShape(15.dp),
                modifier = Modifier.width(260.dp)
            ) {
                Text(
                    text = "$result Dollars",
                    modifier = Modifier.padding(vertical = 16.dp),
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            DetailNativeAd()

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
