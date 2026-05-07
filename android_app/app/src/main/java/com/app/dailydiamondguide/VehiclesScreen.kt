package com.app.dailydiamondguide

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext

data class Vehicle(
    val name: String, 
    val assetPath: String, 
    val beforeSelectRank: String,
    val afterSelectRank: String
)

@Composable
fun VehiclesScreen(navController: NavController) {
    val context = LocalContext.current
    val vehicleList = listOf(
        Vehicle(
            "MOTOR CYCLE", 
            "vehicles/bike.jpeg", 
            "The Motor Cycle is the fastest land vehicle, perfect for quick escapes and solo rotations. Its high speed and maneuverability make it ideal for crossing the map in record time.",
            "Zip through the battlefield with unparalleled speed. The Motor Cycle's slim profile and high acceleration make it the ultimate tool for outrunning the zone or performing rapid hit-and-run maneuvers."
        ),
        Vehicle(
            "AMPHIBIAN", 
            "vehicles/amphibian.jpeg", 
            "The Amphibian can travel both on land and water, offering incredible tactical versatility. This dual-purpose vehicle ensures that your squad is never restricted by terrain or water obstacles.",
            "Cross rivers and lakes without skipping a beat. The Amphibian's dual-mode capability ensures that your squad is never trapped by water, allowing for creative and unexpected flanking routes."
        ),
        Vehicle(
            "MONSTER CAR", 
            "vehicles/monster.jpeg", 
            "The Monster Car is a massive vehicle that can climb almost any terrain and provides great protection. Its oversized wheels and powerful engine allow you to dominate off-road environments easily.",
            "Dominate off-road environments with the Monster Car. Its giant wheels can overcome any obstacle, and its reinforced chassis provides a mobile fortress for your entire squad during intense rotations."
        ),
        Vehicle(
            "TUK-TUK", 
            "vehicles/tuktuk.jpeg", 
            "The Tuk-Tuk is a classic three-wheeled vehicle that offers a unique and fun driving experience. It's a iconic transport method that brings a touch of local flair to your matches.",
            "Navigate tight city streets and narrow alleys with ease in the Tuk-Tuk. While it may not be the fastest, its maneuverability and iconic look make it a fan favorite for urban exploration."
        ),
        Vehicle(
            "MILITARY JEEP", 
            "vehicles/jeep.jpeg", 
            "The Military Jeep is a sturdy 4-seater that provides reliable transportation for the entire squad. It is built to withstand tough conditions and provide a steady platform for tactical movement.",
            "A staple of any military operation, the Jeep is built for durability and steady performance. It's the dependable choice for moving your squad across large distances with consistent speed."
        ),
        Vehicle(
            "VAN", 
            "vehicles/van.jpeg", 
            "The Van offers decent protection and space, making it a common choice for squads in urban areas. Its large capacity and solid build make it a reliable choice for squad-based rotations.",
            "Keep your team together and covered with the Van. Its large interior and solid construction provide a safe way to traverse high-risk zones, acting as a mobile shield when needed."
        ),
        Vehicle(
            "SPORT CAR", 
            "vehicles/sports.jpeg", 
            "The Sport Car is built for extreme speed on the roads, allowing for rapid movement between cities. Its aerodynamic design and high-performance engine ensure you arrive at your destination ahead of others.",
            "Feel the thrill of the road in the Sport Car. Its aerodynamic design and powerful engine allow you to cross the map in record time, making it the perfect vehicle for aggressive playstyles."
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF020B13))
            .clickable(
                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                indication = null
            ) {
                openCustomTab(context, AppConfig.vehiclesUrl)
            }
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) { Text("<", color = Color.White, fontSize = 24.sp) }
            Spacer(modifier = Modifier.weight(1f))
            Text("Vehicles", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.weight(1.3f))
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(vehicleList) { vehicle ->
                VehicleGridCard(vehicle) {
                    openCustomTab(context, AppConfig.vehiclesUrl)
                    val combinedDescription = "${vehicle.beforeSelectRank}@@${vehicle.afterSelectRank}"
                    navController.navigate("vehicleDetail/${vehicle.name}/${combinedDescription.replace("/", "|")}/${vehicle.assetPath.replace("/", "|")}")
                }
            }
        }
    }
}

@Composable
fun VehicleGridCard(vehicle: Vehicle, onClick: () -> Unit) {
    Box(modifier = Modifier.padding(top = 10.dp).clickable { onClick() }) {
        Card(
            modifier = Modifier.fillMaxWidth().height(160.dp),
            backgroundColor = Color(0xFF0D1927),
            shape = RoundedCornerShape(15.dp),
            border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.5f))
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("file:///android_asset/${vehicle.assetPath}")
                        .build(),
                    contentDescription = vehicle.name,
                    modifier = Modifier
                        .size(120.dp)
                        .background(Color(0xFF0099FF).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                        .padding(8.dp)
                )
            }
        }
        Surface(
            color = Color(0xFF1A5A8E),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.align(Alignment.TopCenter).offset(y = (-10).dp)
        ) {
            Text(vehicle.name, color = Color.White, modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}
