package com.app.dailydiamondguide

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext

data class BundleItem(
    val name: String, 
    val assetPath: String, 
    val beforeSelectRank: String,
    val afterSelectRank: String
)

@Composable
fun BundlesScreen(navController: NavController) {
    val context = LocalContext.current
    val bundleList: List<BundleItem> = listOf(
        BundleItem(
            "BREAKDANCER BUNDLE", 
            "bundles/breakdancer.png", 
            "The Breakdancer Bundle is a legendary outfit that brings high energy and street style. It's the perfect choice for players who want to express their unique personality on the battlefield.",
            "Designed for those who want to dominate with flair, the Breakdancer Bundle features a unique neon aesthetic and rhythmic animations. It's a symbol of top-tier performance and style that makes you stand out on the battlefield."
        ),
        BundleItem(
            "NIGHT CLOWN BUNDLE", 
            "bundles/bundle_clown.jpg", 
            "The Night Clown Bundle is a terrifying premium outfit featuring a sinister jester aesthetic. It's designed to strike fear into the hearts of your opponents during intense matches.",
            "With its vibrant pink and blue hair and intricate jester garb, it is perfect for players who want to strike fear into their enemies. This bundle is associated with the most skilled and unpredictable players in the arena."
        ),
        BundleItem(
            "CYBERNETIC RABBIT ELITE", 
            "bundles/bunny.jpeg", 
            "The Cybernetic Rabbit Elite is a high-tech powerhouse with energy shields and enhancements. This advanced armor provides a futuristic look while maintaining peak performance in combat.",
            "Built for peak performance, this rabbit warrior uses its 'Cybernetic Overdrive' to dominate. Its advanced armor and futuristic design make it one of the most technologically advanced bundles available for elite combat."
        ),
        BundleItem(
            "GREEN CRIMINAL BUNDLE", 
            "bundles/green.jpeg", 
            "The Green Criminal Bundle is one of the most elusive and coveted outfits in the game. It represents a player's long-standing dedication and is highly sought after by collectors.",
            "Claimed by very few during limited releases, this outfit has become a symbol of rarity and prestige. It represents a player's long-standing dedication and is highly sought after by collectors and veterans worldwide."
        ),
        BundleItem(
            "HIP-HOP BUNDLE", 
            "bundles/bundle_hiphop.png", 
            "The Hip-Hop Bundle brings fresh street style and vibrant colors to the battlefield. It combines trendy accessories with a bold design that captures everyone's attention.",
            "A favorite for players who want to show off their unique flair, this bundle combines trendy accessories with a bold design. It's the perfect choice for making a statement while securing your hard-earned victory."
        ),
        BundleItem(
            "KING'S SWARD BUNDLE", 
            "bundles/king.jpg", 
            "The King's Sword Bundle is inspired by ancient legends and majestic royal armor. It provides a powerful and authoritative look that reflects the true spirit of a warrior king.",
            "Providing a powerful and authoritative look, this bundle is perfect for leaders who guide their squad. Its detailed engravings and golden accents reflect the true spirit of a warrior king and a master of the arena."
        ),
        BundleItem(
            "RED CRIMINAL BUNDLE", 
            "bundles/Red_Criminal_Bundle.webp", 
            "The Red Criminal Bundle is a legendary outfit known for its striking color and menacing design. It remains one of the most iconic skins for aggressive players in the arena.",
            "Often associated with the most skilled aggressive players, this skin remains one of the most iconic in the game. Its presence on the battlefield sends a clear message of absolute power and dominance to all opponents."
        ),
        BundleItem(
            "SAKURA BUNDLE", 
            "bundles/sakura.png", 
            "The Sakura Bundle captures the elegance and beauty of cherry blossoms in a combat-ready design. It offers a perfect blend of traditional aesthetics and modern utility for enthusiasts.",
            "A timeless classic, the Sakura Bundle offers a blend of traditional aesthetics and modern utility. It is highly respected for its clean lines and cultural significance, representing grace and lethal precision in combat."
        ),
        BundleItem(
            "SAMURAI BUNDLE", 
            "bundles/samurai.png", 
            "The Samurai Bundle embodies the spirit of the ancient warrior with traditional armor and style. It is designed for those who value discipline and honor on the battlefield.",
            "Designed for those who follow the way of the sword, this bundle offers both protection and style. Its sleek finish and honorable design make it a favorite for players who value discipline, honor, and tactical precision."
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
                openCustomTab(context, AppConfig.bundlesUrl)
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
                Text("<", color = Color.White, fontSize = 24.sp)
            }
            Spacer(modifier = Modifier.weight(1f))
            Text(
                "Bundel",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.weight(1.3f))
        }

        // Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(bundleList) { bundle: BundleItem ->
                BundleGridCard(bundle) {
                    openCustomTab(context, AppConfig.bundlesUrl)
                    val combinedDescription = "${bundle.beforeSelectRank}@@${bundle.afterSelectRank}"
                    navController.navigate("bundleDetail/${bundle.name}/${combinedDescription.replace("/", "|")}/${bundle.assetPath.replace("/", "|")}")
                }
            }
        }
    }
}

@Composable
fun BundleGridCard(bundle: BundleItem, onClick: () -> Unit) {
    Box(modifier = Modifier.padding(top = 16.dp).clickable { onClick() }) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            backgroundColor = Color(0xFF0D1927),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.5f))
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("file:///android_asset/${bundle.assetPath}")
                        .build(),
                    contentDescription = bundle.name,
                    modifier = Modifier
                        .size(120.dp)
                        .background(Color(0xFF0099FF).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                        .padding(8.dp),
                    colorFilter = ColorFilter.tint(Color(0xFFB3E5FC), BlendMode.Darken)
                )
            }
        }

        // Top Label
        Surface(
            color = Color(0xFF005588),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-14).dp)
                .padding(horizontal = 8.dp)
        ) {
            Text(
                text = bundle.name,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}
