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

data class Weapon(
    val name: String, 
    val assetPath: String, 
    val beforeSelectRank: String,
    val afterSelectRank: String
)

@Composable
fun WeaponsScreen(navController: NavController) {
    val context = LocalContext.current
    val weaponList = listOf(
        Weapon(
            "AUG", 
            "weapons/aug.jpeg", 
            "The AUG is a powerful assault rifle with a pre-installed 2x scope. It's highly effective for mid-range engagements with its steady fire rate.",
            "Known for its high rate of fire and accuracy in mid-range combat, the AUG is a favorite for tactical players. Its integrated scope allows for quick target acquisition and precise fire."
        ),
        Weapon(
            "AN94", 
            "weapons/an94.jpeg", 
            "The AN94 is a reliable assault rifle offering great damage and range. It is particularly known for its stability and precision during long-range gunfights.",
            "Particularly effective for long-range engagements, the AN94 provides consistent performance. Its unique firing mechanism ensures that the first two rounds land with extreme precision."
        ),
        Weapon(
            "AK", 
            "weapons/gun_ak.png", 
            "The AK is a legendary weapon with high damage and significant recoil. It rewards players who can master its kick with unmatched stopping power.",
            "Skilled players can dominate the battlefield with the AK's raw power. While its recoil is challenging to master, its stopping power is unmatched among standard assault rifles."
        ),
        Weapon(
            "GROZA", 
            "weapons/groja.jpeg", 
            "The Groza is one of the strongest assault rifles, usually found in airdrops. It combines high damage with incredible fire rate for a devastating combat experience.",
            "Combining high damage with a fast rate of fire, the Groza is a game-changer. Its compact bullpup design makes it versatile for both close and mid-range combat."
        ),
        Weapon(
            "FAMAS", 
            "weapons/famas.jpeg", 
            "The FAMAS fires in 3-round bursts, making it very accurate at mid-to-long ranges. It's a great choice for players who prefer precision and ammo efficiency.",
            "When handled correctly, the FAMAS's burst fire provides incredible control. It's an excellent choice for players who value ammunition efficiency and precision over spray fire."
        ),
        Weapon(
            "M14", 
            "weapons/m14.jpeg", 
            "The M14 is a long-range rifle with the highest damage among assault rifles. It acts almost like a marksman rifle, allowing you to pick off targets from afar.",
            "Acting almost like a marksman rifle, the M14 is perfect for picking off targets from a distance. Its semi-automatic fire allows for steady, high-impact shots."
        ),
        Weapon(
            "M4A1", 
            "weapons/m4a1.jpeg", 
            "The M4A1 is a versatile and balanced assault rifle suitable for all combat situations. Its low recoil and steady performance make it a favorite for many players.",
            "Known for its low recoil and stable performance, the M4A1 is the gold standard for reliability. It can be customized with various attachments to fit any playstyle."
        ),
        Weapon(
            "SCAR", 
            "weapons/scar.jpeg", 
            "The SCAR is a favorite for beginners and pros alike, offering stability and decent damage. It's a highly dependable weapon that can be customized for any encounter.",
            "With various attachment options, the SCAR can be tailored for any encounter. Its balanced stats make it one of the most dependable weapons in the arena."
        ),
        Weapon(
            "MAG-7", 
            "weapons/mag7.jpeg", 
            "The MAG-7 is a tactical shotgun with a higher rate of fire than most shotguns. It's a deadly choice for close-quarters combat and rapid follow-up shots.",
            "Deadly in close-quarters urban combat, the MAG-7 allows for quick follow-up shots. Its compact size and large magazine make it a nightmare for enemies in tight spaces."
        ),
        Weapon(
            "P90", 
            "weapons/gun_p90.png", 
            "The P90 is a high-capacity submachine gun perfect for close-range combat. Its massive magazine and fast fire rate allow you to overwhelm opponents easily.",
            "With its large magazine and incredibly fast fire rate, the P90 excels in aggressive rushes. It allows players to stay in the fight longer without needing to reload."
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
                openCustomTab(context, AppConfig.weaponsUrl)
            }
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) { Text("<", color = Color.White, fontSize = 24.sp) }
            Spacer(modifier = Modifier.weight(1f))
            Text("Weapons", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.weight(1.3f))
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(weaponList) { weapon ->
                WeaponGridCard(weapon) {
                    openCustomTab(context, AppConfig.weaponsUrl)
                    val combinedDescription = "${weapon.beforeSelectRank}@@${weapon.afterSelectRank}"
                    navController.navigate("weaponDetail/${weapon.name}/${combinedDescription.replace("/", "|")}/${weapon.assetPath.replace("/", "|")}")
                }
            }
        }
    }
}

@Composable
fun WeaponGridCard(weapon: Weapon, onClick: () -> Unit) {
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
                        .data("file:///android_asset/${weapon.assetPath}")
                        .build(),
                    contentDescription = weapon.name,
                    modifier = Modifier
                        .size(110.dp)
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
            Text(weapon.name, color = Color.White, modifier = Modifier.padding(horizontal = 30.dp, vertical = 6.dp), fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
    }
}
