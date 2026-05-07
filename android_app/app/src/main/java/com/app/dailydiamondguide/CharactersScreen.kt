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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext

data class Character(
    val name: String,
    val assetPath: String,
    val beforeSelectRank: String,
    val afterSelectRank: String
)

@Composable
fun CharactersScreen(navController: NavController) {
    val context = LocalContext.current
    val characterList = listOf(
        Character(
            "A- PATROA",
            "characters/char_a-patroa.png",
            "Patroa is a calm, strategic, and highly disciplined character in Free Fire, known for his exceptional leadership and tactical mindset in high-pressure combat situations. With a sharp analytical approach, Patroa carefully studies every scenario before taking action, ensuring that every move is precise, calculated, and effective.",
            "A-Patroa wasn't born into privilege or peace—she was forged in the chaos of the city's darkest corners. Growing up in a neglected district where the law served only the powerful, she witnessed injustice at a young age. Her parents were factory workers who disappeared during a workers' protest, and that loss lit a fire inside her. Left to fend for herself, she survived by tagging messages of rebellion across walls, alleyways, and train cars. Her spray can became her first weapon, and her art—bold, raw, and unapologetic—became the voice of an entire generation tired of being silenced.\n\nAs her reputation grew, so did her enemies. The authorities labeled her a public threat, but the people called her a symbol of hope. She formed a grassroots movement known as \"La Llama\" (The Flame) a squad of activists, hackers, street fighters, and misfits. They didn't have high-tech weapons or fancy armor, they had conviction, grit, and the will to take back what was stolen from them.\n\nAt the front of every protest and clash stood A-Patroa, face uncovered, unafraid. The city became her canvas, and her battlefield. But A-Patroa didn't stop at resistance she evolved into a strategist. She studied enemy tactics, trained in hand-to-hand combat, and forged alliances with rogue tech groups. Soon, she wasn't just tagging walls—she was breaking into security systems, liberating captives, and planning urban ambushes that embarrassed even elite military units.\n\nHer leadership was magnetic. She didn't command with fear, but with fierce loyalty. Her people would follow her into any fire, because they knew she'd walk through it first.\n\nOn the battlefield, A-Patroa is unmatched in close-range combat. Her special ability gives her and nearby teammates a speed boost and partial armor regeneration when enemies are within proximity. This makes her perfect for rush tactics, flanking enemies, and initiating team fights. She thrives in chaos—turning tight corners and alleys into her personal domain. With a combination of raw power and tactical finesse, she controls the pace of every fight she enters.\n\nDespite her hardened exterior, A-Patroa has a deep sense of compassion. She's been known to risk her own life to evacuate civilians during raids. In the moments between missions, she visits orphanages and shelters anonymously, offering supplies and inspiration to those with no voice. She believes in the power of people and never forgets where she came from. Her mission isn't just to win battles—it's to build a future where no child has to become a warrior to survive."
        ),
        Character(
            "DIMITRI",
            "characters/char_dimitri.png",
            "Dimitri is a world-renowned sound engineer and DJ with a powerful aura. His rhythmic healing helps allies recover while staying in the fight.",
            "Dimitri spent years mastering the art of sound and its effect on the human psyche. His technology allows him to create a \"Healing Heartbeat\" zone that not only heals his teammates but also allows them to self-recover if downed. He believes that music is the ultimate medicine and uses his talents to protect his friends in the most intense battles."
        ),
        Character(
            "HOMER",
            "characters/char_homer.png",
            "Homer is a blind assassin with a sharp sense of hearing and a lethal drone. He specializes in tracking and neutralizing targets with mechanical precision.",
            "Despite losing his sight, Homer's other senses reached superhuman levels. He controls a sophisticated Senses Shock Drone that seeks out enemies and delivers a debilitating pulse, slowing their movement and fire rate. His life is dedicated to perfection and efficiency, making him one of the most feared combatants in the arena."
        ),
        Character(
            "IRIS",
            "characters/iris.png",
            "Iris is a tactical expert who uses futuristic Wall-Penetrating technology to hunt down enemies hiding behind cover.",
            "Iris was raised in a high-tech environment where information was the most valuable currency. She developed the \"Wall Brawl\" ability, allowing her to mark and shoot through Gloo Walls to catch opponents off guard. Her strategic mind and technological edge make her a master of urban warfare and surprise tactics."
        ),
        Character(
            "J. BIEBS",
            "characters/char_biebs.png",
            "J. Biebs is a global superstar who uses his fame and energy to reduce damage taken by his allies.",
            "As a world-class performer, J. Biebs knows the power of a supportive crowd. His \"Silent Sentinel\" ability allows him and his teammates to block damage using EP, turning their inner energy into a protective shield. He brings a message of unity and resilience to the battlefield, ensuring his squad stays standing until the final curtain call."
        ),
        Character(
            "KENTA",
            "characters/char_kenta.png",
            "Kenta is a disciplined samurai who protects his teammates with a kinetic shield that moves with him.",
            "Kenta's life is defined by the code of the samurai. After his master's betrayal, he dedicated himself to the art of defense. His \"Swordsman's Wrath\" ability creates a frontal shield that negates damage, allowing him to lead the charge. He is a steadfast guardian who values honor above all, standing as a bulwark against any threat."
        ),
        Character(
            "LUNA",
            "characters/char_luna.png",
            "Luna is a high-speed combatant who increases the fire rate and movement speed of her entire squad.",
            "Luna grew up in the fast lane, always pushing herself to be the quickest and most efficient. Her \"Fight or Flight\" ability grants a significant boost to attack speed, which converts into movement speed after hitting an enemy. She thrives in the heat of battle, using her agility to outmaneuver and outgun anyone who stands in her way."
        ),
        Character(
            "NAIRI",
            "characters/char_nairi.png",
            "Nairi is a Gloo Wall specialist who can restore the durability of shields and deal massive damage to enemy barriers.",
            "Nairi's background in environmental science led him to develop advanced synthetic materials. His \"Ice Iron\" ability allows his Gloo Walls to heal themselves over time, while his expertise with ARs makes him a nightmare for those trying to hide behind cover. He is a master of fortification and a critical asset for any defensive strategy."
        ),
        Character(
            "THIVA",
            "characters/char_thiva.png",
            "Thiva is a fast-paced medic who can revive teammates in record time, getting them back into action instantly.",
            "Thiva is a rising star in the world of music and rescue operations. His \"Vital Vibes\" ability drastically reduces the time needed to help up downed allies, giving them a quick HP boost upon revival. He believes in second chances and never lets a teammate stay down for long, bringing hope and energy to the toughest situations."
        ),
        Character(
            "TATSUYA",
            "characters/char_tatsuya.png",
            "Tatsuya is a reckless speedster who can dash forward multiple times to evade attacks or surprise enemies.",
            "Tatsuya grew up in the shadow of his older brother, always trying to prove his own strength. His \"Rebel Rush\" ability allows him to burst forward at extreme speeds, making him nearly impossible to track. He is a master of hit-and-run tactics, using his momentum to disrupt enemy lines and escape before they can react."
        ),
        Character(
            "LEON",
            "characters/char_leon.png",
            "Leon is a professional basketball player who recovers health automatically after surviving a combat encounter.",
            "Leon's athletic training gave him incredible stamina and recovery capabilities. His \"Buzzer Beater\" ability allows him to regain HP slowly after escaping a fight, ensuring he's always ready for the next round. He brings a competitive spirit and an unbreakable will to the battlefield, playing every match as if it were the championship finals."
        ),
        Character(
            "OTHO",
            "characters/char_otho.png",
            "Otho is a brilliant memory researcher who can reveal the locations of all enemies near a fallen foe.",
            "Otho dedicated his life to studying the brain and memory. His \"Memory Mist\" ability triggers whenever an enemy is eliminated, creating a wave that marks nearby opponents for his entire team. By understanding the connections between people, he provides his squad with invaluable intelligence, turning the tide of battle through superior awareness."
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
                openCustomTab(context, AppConfig.charactersUrl)
            }
    ) {
        // Header with Back Button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Text("<", color = Color.White, fontSize = 24.sp) // Back Arrow
            }
            Spacer(modifier = Modifier.weight(1f))
            Text(
                "Character",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.weight(1.3f))
        }

        // 2-Column Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(characterList) { char ->
                CharacterGridCard(char) {
                    openCustomTab(context, AppConfig.charactersUrl)
                    val combinedDescription = "${char.beforeSelectRank}@@${char.afterSelectRank}"
                    navController.navigate("characterDetail/${char.name}/${combinedDescription.replace("/", "|")}/${char.assetPath.replace("/", "|")}")
                }
            }
        }
    }
}

@Composable
fun CharacterGridCard(char: Character, onClick: () -> Unit) {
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
                        .data("file:///android_asset/${char.assetPath}")
                        .build(),
                    contentDescription = char.name,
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
                text = char.name,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
