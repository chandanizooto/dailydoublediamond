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

data class ParachuteItem(
    val name: String, 
    val assetPath: String, 
    val beforeSelectRank: String,
    val afterSelectRank: String
)

@Composable
fun ParachuteScreen(navController: NavController) {
    val context = LocalContext.current
    val parachuteList = listOf(
        ParachuteItem(
            "WINGS OF VICTORY", 
            "parachutes/p1.jpg", 
            "The Wings of Victory parachute represents power, dominance, and a champion’s mindset in Free Fire. Its wide wing design and golden accents create a strong visual presence during your descent.",
            "The Wings of Victory parachute is crafted for players who carry the mindset of a true champion in Free Fire. Its wide wing structure and golden detailing create a powerful and commanding presence in the sky. As you descend, it gives the feeling of control, confidence, and dominance over the battlefield. This parachute is ideal for players who want to make a strong first impression and lead their squad from the front. It reflects a high level of skill, ambition, and a constant drive to win every match."
        ),
        ParachuteItem(
            "DRAGON'S BREATH", 
            "parachutes/p2.jpg", 
            "Dragon’s Breath is a fiery and aggressive parachute in Free Fire that represents strength and destruction. Its intense flame design reflects a fearless and dominant playstyle that intimidates opponents.",
            "Dragon’s Breath parachute delivers a fiery and intense experience for aggressive players in Free Fire. Covered in blazing red and orange flame patterns, it symbolizes destruction, power, and fearless combat. This parachute suits players who prefer rushing into fights and dominating enemies without hesitation. Its bold appearance creates a strong psychological impact even before landing. It represents a relentless desire to conquer every battle with strength and aggression."
        ),
        ParachuteItem(
            "STEALTH NAVY", 
            "parachutes/p3.png", 
            "The Stealth Navy parachute combines tactical design with a cool, modern aesthetic, making it a top choice for players. Its dark navy blue color with sleek silver accents gives it a premium and sophisticated look.",
            "The Stealth Navy parachute in Free Fire is designed for tactical players who value precision, control, and a low-profile approach. Its dark navy blue and silver design gives it a modern and sophisticated look, allowing you to blend in while descending. This parachute ensures a smooth and controlled landing, helping you gather information about the battlefield before engaging in combat. It’s perfect for strategic thinkers who want to outsmart their opponents from the very first moment."
        ),
        ParachuteItem(
            "WOLF STRIKE", 
            "parachutes/p4.jpeg", 
            "The Wolf Strike parachute is designed for players who possess the instincts of a predator and enjoy tactical combat. Its sleek, dark design with a wolf emblem gives it a fierce and mysterious look.",
            "The Wolf Strike parachute in Free Fire is for players who play with the instincts of a predator. Its sleek, dark design featuring a wolf emblem gives it a fierce and mysterious look, perfect for those who enjoy hunting down opponents. This parachute creates a sense of speed and agility during descent, making you feel like a wolf gliding through the air. It’s ideal for players who like to strike with precision and take control of the battlefield from the very first moment."
        ),
        ParachuteItem(
            "ZEBRA PINK", 
            "parachutes/p5.png", 
            "The Zebra Pink parachute is a vibrant and eye-catching cosmetic that combines style with a playful design. Its striking pink and black zebra stripes make a bold statement, ensuring you stand out.",
            "The Zebra Pink parachute in Free Fire is for players who aren’t afraid of being the center of attention. With its bold, colorful design and eye-catching pink and black zebra stripes, it makes a strong style statement on every drop. This parachute is perfect for those who enjoy standing out and expressing their personality. It adds a fun and unique touch to your Free Fire look, ensuring you always make an impression as you descend onto the battlefield."
        ),
        ParachuteItem(
            "SPIDER SEASON", 
            "parachutes/p6.jpeg", 
            "The Spider Season parachute in Free Fire is a stylish and exclusive cosmetic that adds a unique touch. It features a sharp, metallic spider emblem on a sleek background for a modern look.",
            "The Spider Season parachute in Free Fire is for players who value patience and precision. Its sharp, metallic spider emblem on a dark background gives it a sophisticated and mysterious look, perfect for those who like to plan their moves carefully. This parachute helps you blend into urban environments while maintaining a stylish edge. It’s ideal for strategic players who want to make a statement with a design that reflects their tactical mindset."
        ),
        ParachuteItem(
            "DIGITAL CAMO", 
            "parachutes/p7.webp", 
            "The Digital Camo parachute is designed for tactical players who value concealment and modern aesthetics. Its pixelated camouflage pattern provides excellent blending capabilities in various urban environments.",
            "The Digital Camo parachute in Free Fire is perfect for tactical players who want to modernize their drop. Its pixelated camouflage pattern is specifically designed for urban environments, helping you blend in while descending. This parachute ensures a stealthy approach to objectives, giving you a strategic advantage. It combines a modern aesthetic with tactical functionality, making it an excellent choice for players who value both style and strategy."
        ),
        ParachuteItem(
            "GLOBAL CHAMP", 
            "parachutes/p8.jpeg", 
            "The Global Championship parachute is a prestigious cosmetic awarded to elite players in the competitive scene. Its red and black spiral design represents victory, honor, and the pinnacle of achievement.",
            "The Global Championship parachute in Free Fire is the ultimate symbol of competitive excellence. Worn by the best players in the world, its iconic red and black spiral design represents victory and prestige. This parachute is for those who have reached the top of the ranks and want to showcase their dedication to the game. It creates a powerful and inspiring presence as you descend, making a statement before the battle even begins."
        ),
        ParachuteItem(
            "BLUE TOON", 
            "parachutes/p9.webp", 
            "The Blue Toon parachute is a cheerful and charming cosmetic that brings a touch of fun to your gameplay. Its friendly and vibrant design makes every jump feel like a lighthearted adventure.",
            "Bring some fun to your drop with the Blue Toon parachute! Its friendly and vibrant design adds a lighthearted touch to every jump, making it perfect for players who like to keep things playful while still enjoying intense matches."
        ),
        ParachuteItem(
            "NEON SPEEDSTER", 
            "parachutes/p10.webp", 
            "The Neon Speedster parachute is a futuristic and eye-catching cosmetic designed for players who want to stand out. Its glowing neon patterns create a stunning visual effect as you descend toward the arena.",
            "The Neon Speedster parachute in Free Fire is all about high-energy style. Its glowing neon lines on a dark background create a stunning visual effect that’s perfect for players who love to make a statement and embrace a futuristic aesthetic."
        ),
        ParachuteItem(
            "ARMY CAMO", 
            "parachutes/p11.webp", 
            "The Army Camo parachute is a classic and practical cosmetic that combines traditional military design with modern aesthetics. It's the perfect choice for players who prefer a rugged and tactical look for their drops.",
            "The Army Camo parachute in Free Fire is a reliable choice for any operation. Its classic camouflage pattern provides a timeless and tactical look, perfect for players who prefer a rugged style and strategic drops in any environment."
        ),
        ParachuteItem(
            "GOLDEN GLIDE", 
            "parachutes/p12.webp", 
            "The Golden Glide parachute is a symbol of luxury and prestige for elite players in the arena. Its shimmering golden surface reflects your success and ensures a grand entrance into every match.",
            "The Golden Glide parachute in Free Fire represents success and luxury for top players. Its shimmering gold surface reflects light beautifully, creating a stunning visual effect as you descend and ensuring you make a memorable entrance every time."
        ),
        ParachuteItem(
            "CYBER DRIFT", 
            "parachutes/p13.webp", 
            "The Cyber Drift parachute features futuristic glowing circuits and a high-tech digital aesthetic. It's designed for those who embrace the future of warfare and want a parachute that reflects their tech superiority.",
            "Dominate the digital battlefield with Cyber Drift. Its intricate glowing patterns and high-tech design make it the perfect choice for players who embrace the future of warfare and want a parachute that reflects their technological superiority."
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
                openCustomTab(context, AppConfig.parachuteUrl)
            }
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) { Text("<", color = Color.White, fontSize = 24.sp) }
            Spacer(modifier = Modifier.weight(1f))
            Text("Parachute", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.weight(1.3f))
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(parachuteList) { item ->
                ParachuteGridCard(item) {
                    openCustomTab(context, AppConfig.parachuteUrl)
                    val combinedDescription = "${item.beforeSelectRank}@@${item.afterSelectRank}"
                    navController.navigate("parachuteDetail/${item.name}/${combinedDescription.replace("/", "|")}/${item.assetPath.replace("/", "|")}")
                }
            }
        }
    }
}

@Composable
fun ParachuteGridCard(item: ParachuteItem, onClick: () -> Unit) {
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
                        .data("file:///android_asset/${item.assetPath}")
                        .build(),
                    contentDescription = item.name,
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
            Text(item.name, color = Color.White, modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}
