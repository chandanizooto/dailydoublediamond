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

data class Pet(
    val name: String, 
    val assetPath: String, 
    val beforeSelectRank: String,
    val afterSelectRank: String
)

@Composable
fun PetsScreen(navController: NavController) {
    val context = LocalContext.current
    val petList = listOf(
        Pet(
            "AGENT HOP", 
            "pets/pet_agent hop.png", 
            "Agent Hop delivers a survival-focused experience in Free Fire. Its ability provides extra EP whenever the Safe Zone shrinks, ensuring you stay energized.",
            "Agent Hop is a survival-focused companion in Free Fire that helps players maintain energy during intense matches. Its ability provides extra EP whenever the Safe Zone contracts, making it extremely useful in late-game situations. This ensures you always have enough energy for healing and sustained fights."
        ),
        Pet(
            "BEASTON", 
            "pets/pets_beaston.png", 
            "Beaston delivers a tactical and aggressive experience in Free Fire. Its ability increases the throw range of grenades and utility items for a strong positional advantage.",
            "Beaston is a tactical and aggressive pet in Free Fire designed for players who enjoy controlling fights from a distance. Its ability increases the throw range of grenades and Gloo Walls, giving a strong positional advantage. This allows players to engage enemies safely while maintaining pressure."
        ),
        Pet(
            "DETECTIVE PANDA", 
            "pets/pets_detective panda.jpg", 
            "Detective Panda is a popular support pet in Free Fire known for its healing capabilities. Its ability restores HP every time you get a kill, keeping you strong in sustained fights.",
            "Detective Panda is a must-have for aggressive Free Fire players who want extra healing support. Its ability, Panda's Blessing, restores HP every time you get a kill, ensuring you stay strong during sustained fights. This makes it ideal for Clash Squad and fast-paced modes."
        ),
        Pet(
            "DR. BEANIE", 
            "pets/pets Dr._Beanie.webp", 
            "Dr. Beanie increases the movement speed of the owner while they are in a crouching position. This allows for faster flanking and silent approaches during tactical maneuvers.",  
            "Enhance your stealth tactics with Dr. Beanie. By increasing your movement speed while crouching, it allows for faster flanking and silent approaches, giving you the edge in tactical positioning and surprise attacks."
        ),
        Pet(
            "DREKI", 
            "pets/pets_dreki.png", 
            "Dreki can detect and mark enemies within a certain range who are using medkits. This intelligence-based ability helps you track and finish off weakened opponents easily.", 
            "Dreki is an intelligence-based pet in Free Fire that helps track vulnerable enemies. Its ability reveals opponents who are using medkits nearby, giving a strong advantage in finishing fights. This makes it easier to hunt down weakened enemies."
        ),
        Pet(
            "FALCO", 
            "pets/pets_falco.png", 
            "Falco increases the gliding and diving speed of the entire squad during the landing phase. This provides a critical early-game advantage for securing the best loot first.",
            "Falco provides a critical early-game advantage by allowing your team to land faster and secure loot before your opponents. This speed boost is essential for aggressive squads who want to control key landing zones and start the match with a positional lead."
        ),
        Pet(
            "FANG", 
            "pets/pets fang.png", 
            "Fang restores HP or EP whenever a teammate is knocked down in battle. This unique support ability ensures you stay stable and ready during intense team fights.",
            "Fang is a balanced support pet in Free Fire that helps maintain stability during team fights. Its ability restores HP or EP when a teammate is knocked. This ensures you stay active even during intense situations and strengthens teamwork."
        ),
        Pet(
            "FINN", 
            "pets/pets finn.png", 
            "Finn boosts movement speed and HP recovery for the owner and teammates after a kill. It's an aggressive combat pet that helps maintain momentum on the battlefield.",
            "Finn is an aggressive combat pet in Free Fire that strengthens your team during fights. Its ability increases firing rate and movement speed when an ally is knocked down, helping you quickly eliminate nearby enemies and maintain momentum on the battlefield."
        ),
        Pet(
            "FLASH", 
            "pets/pets flash.png", 
            "Flash reduces the damage taken from behind by a significant percentage. This defensive support ability protects you from unexpected attacks during rotations.",
            "Flash is a defensive support pet in Free Fire designed to protect you from rear attacks. Its ability reduces damage taken from behind, giving you a crucial advantage when facing enemies approaching from the rear or during rotations."
        ),
        Pet(
            "HOOT", 
            "pets/pets hoot.png", 
            "Hoot increases the range and duration of scanning items and skills. It enhances your team's strategic awareness by detecting enemies from a greater distance.",
            "Hoot is an information-focused pet in Free Fire that enhances your team's strategic awareness. Its ability increases the range and duration of scanning skills, allowing you to detect enemies from a distance and plan your next move with superior intel."
        ),
        Pet(
            "MOONY", 
            "pets/pets monny.png", 
            "Moony reduces the damage taken by the owner while they are using interaction items. This ensures safer healing and recovery during intense combat situations.",
            "Moony is a defensive support pet in Free Fire that protects players during recovery. Its ability reduces damage while using healing items like medkits or repair kits. This ensures safer healing in combat situations and improves your survivability."
        ),
        Pet(
            "MR.WAGGOR", 
            "pets/pets mr warggor.png", 
            "Mr. Waggor can produce a Gloo Wall grenade when the player has none. This survival-focused ability ensures you always have a defensive resource available.",
            "Mr. Waggor is a survival-focused pet in Free Fire that supports players by providing defensive resources. This ensures you always have protection available, especially during late-game fights where cover is essential for survival and victory."
        ),
        Pet(
            "NIGHT PANTHER", 
            "pets/pets night panther.png", 
            "Night Panther significantly increases your inventory space for more resources. This additional capacity is vital for long matches and final zone preparations.",
            "Night Panther is a resource-based pet in Free Fire that increases carrying capacity. Its ability allows players to store more items and utilities, helping in prolonged battles and better preparation for final zone encounters."
        ),
        Pet(
            "OTTERO", 
            "pets/pets ottero.png", 
            "Ottero restores EP while you are using a Treatment Gun or Medkit. This conversion helps you maintain a secondary resource for constant health regeneration.",
            "Maximize your healing efficiency with Ottero. By converting a portion of your healing into energy, it ensures you have a secondary resource to keep you standing."
        ),
        Pet(
            "ROBO", 
            "pets/pets robo.png", 
            "Robo adds a protective shield to your Gloo Walls, making them much more durable. This extra layer of defense gives you more time to react during shootouts.",
            "Fortify your defenses with Robo. Its additional shield layer makes it harder for enemies to break through your cover, giving you more time to react and counter-attack during intense shootouts."
        ),
        Pet(
            "ROCKIE", 
            "pets/pets rockie.png", 
            "Rockie reduces the cooldown time of your character's active skills. This allow you to use game-changing abilities more frequently throughout the match.",
            "Unleash your powers more often with Rockie. By shortening cooldowns, it allows you to use game-changing abilities more frequently, keeping the pressure on your opponents throughout the match."
        ),
        Pet(
            "SENSAI TIG", 
            "pets/pets sensai tag.jpeg", 
            "Sensai Tig reduces the duration of enemies' marking and tracking skills. It helps you break enemy reconnaissance faster and reposition without being detected.",
            "Remain a ghost on the battlefield. Sensai Tig helps you break enemy tracking faster, ensuring you stay hidden and can reposition without being followed by rival reconnaissance."
        ),
        Pet(
            "SHIBA", 
            "pets/pets shiba.png", 
            "Shiba helps you find nearby mushrooms on the map by marking their locations. This foraging instinct ensures you can easily maintain your EP during the match.",
            "Keep your energy levels high with Shiba. Its foraging instincts reveal nearby mushrooms, allowing you to easily maintain your EP throughout the match without wasting time searching."
        ),
        Pet(
            "SPIRIT FOX", 
            "pets/pets spirit fox .png", 
            "Spirit Fox restores extra HP every time you use a medkit for faster recovery. This boost to healing efficiency helps you get back into the action quickly.",
            "Boost your survivability with Spirit Fox. The additional healing provided with each medkit ensures you get back into the action faster and with more health than before."
        ),
        Pet(
            "YETI", 
            "pets/pets yeti.png", 
            "Yeti reduces damage taken from explosives like grenades and launchers. Its defensive fur coat makes you much harder to take down with standard utility items.",
            "Become an immovable force with Yeti. Its defensive fur coat mitigates explosive damage, making you much harder to take down with standard utility items and grenades."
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
                openCustomTab(context, AppConfig.petsUrl)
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
                "Pets",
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
            items(petList) { pet ->
                PetGridCard(pet) {
                    openCustomTab(context, AppConfig.petsUrl)
                    val combinedDescription = "${pet.beforeSelectRank}@@${pet.afterSelectRank}"
                    navController.navigate("petDetail/${pet.name}/${combinedDescription.replace("/", "|")}/${pet.assetPath.replace("/", "|")}")
                }
            }
        }
    }
}

@Composable
fun PetGridCard(pet: Pet, onClick: () -> Unit) {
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
                        .data("file:///android_asset/${pet.assetPath}")
                        .build(),
                    contentDescription = pet.name,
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
                text = pet.name.uppercase(),
                color = Color.White,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}
