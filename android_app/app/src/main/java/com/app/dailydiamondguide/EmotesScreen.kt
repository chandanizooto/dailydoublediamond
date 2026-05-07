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

data class EmoteItem(
    val name: String, 
    val assetPath: String, 
    val beforeSelectRank: String,
    val afterSelectRank: String
)

@Composable
fun EmotesScreen(navController: NavController) {
    val context = LocalContext.current
    val emoteList = listOf(
        EmoteItem(
            "HANDS UP", 
            "emotes/e1.webp", 
            "The Hands Up emote is a classic celebration of victory and joy. It's a great way to show your excitement after a successful match.",
            "Perfect for those post-match celebrations, the Hands Up emote is a universal sign of triumph. It's simple, iconic, and lets everyone know you've reached the top of the leaderboard with style and confidence."
        ),
        EmoteItem(
            "YOGA POSE", 
            "emotes/e2.png", 
            "Show your inner peace with the Yoga Pose emote, even in the heat of battle. It helps you stay calm and focused while others are in chaos.",
            "Balance and tranquility are key to victory. The Yoga Pose emote allows you to find your center and show your opponents that you remain calm and focused even under the most intense pressure."
        ),
        EmoteItem(
            "HELLO WAVE", 
            "emotes/e3.png", 
            "A friendly greeting to teammates and opponents alike on the battlefield. It's the perfect way to acknowledge others during a match.",
            "Whether you're making new allies or saying goodbye to a defeated foe, the Hello Wave is the ultimate social tool. It's a friendly yet assertive way to acknowledge everyone around you."
        ),
        EmoteItem(
            "FACEPALM", 
            "emotes/e4.png", 
            "The perfect response to a teammate's questionable move or a funny mistake. It perfectly captures those moments of disbelief during intense gameplay.",
            "Sometimes words aren't enough to express your disbelief. The Facepalm emote captures that perfect moment of humor and frustration when things don't go exactly as planned in your squad play."
        ),
        EmoteItem(
            "PHONE CALL", 
            "emotes/e5.png", 
            "Call for backup or just show off your latest gadget with the Phone Call emote. It adds a realistic touch to your character's personality.",
            "Stay connected with the Phone Call emote. It adds a touch of modern realism to your character, showing that even in the heat of battle, you're always just one call away from your next big victory."
        ),
        EmoteItem(
            "FLEX MUSCLE", 
            "emotes/e6.png", 
            "Show off your strength and dominance on the battlefield with this powerful emote. It's a bold way to intimidate your enemies before a fight.",
            "The Flex Muscle emote is for those who want to intimidate their opponents with raw power. It's a bold statement of physical superiority and confidence that leaves no doubt about who's in charge."
        ),
        EmoteItem(
            "STAR JUMP", 
            "emotes/e7.png", 
            "A high-energy jump to celebrate a successful play or a narrow escape. It brings a burst of positivity to your character's movements.",
            "Bring some explosive energy to your celebrations with the Star Jump. It's dynamic, fun, and perfectly captures the pure excitement and adrenaline of a high-stakes victory in the arena."
        ),
        EmoteItem(
            "ZOMBIE WALK", 
            "emotes/e8.png", 
            "Strike fear into your enemies with the spooky and mysterious Zombie Walk. It's a unique animation that sets you apart from the crowd.",
            "Unleash your dark side with the Zombie Walk. This eerie animation is perfect for themed matches or just creeping out your opponents during close encounters in the shadows of the battlefield."
        ),
        EmoteItem(
            "JUGGLING", 
            "emotes/e9.png", 
            "Impress everyone with your multi-tasking skills and focus with the Juggling emote. It shows that you can stay composed under pressure.",
            "Show off your incredible dexterity and focus. Juggling proves that you can handle multiple threats at once while maintaining perfect composure, rhythm, and style during the most chaotic moments."
        ),
        EmoteItem(
            "VICTORY KNEEL", 
            "emotes/e10.png", 
            "A respectful and powerful way to mark your triumph and honor your team. It's a dignified gesture for any serious player.",
            "The Victory Kneel is a sign of both immense power and deep respect. It's a serious way to acknowledge a hard-won battle and honor the collective effort and sacrifice of your entire squad."
        ),
        EmoteItem(
            "DANCE MOVES", 
            "emotes/e11.png", 
            "Show off your best dance moves to everyone and turn the battlefield into a party. It's the ultimate way to celebrate with your squad.",
            "Turn the battlefield into your personal dance floor. This emote features a series of smooth, rhythmic moves that let you celebrate in style and keep the team's energy high after every win."
        ),
        EmoteItem(
            "LAUGH", 
            "emote/e12.webp", 
            "A hearty laugh at the opponent's expense to show your ultimate confidence. It's a classic way to enjoy the competitive spirit of the game.",
            "Nothing says 'I won' like a well-timed laugh. The Laugh emote is the ultimate way to show your absolute confidence and enjoy the lighter, more humorous side of intense and competitive combat."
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
                openCustomTab(context, AppConfig.emotesUrl)
            }
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) { Text("<", color = Color.White, fontSize = 24.sp) }
            Spacer(modifier = Modifier.weight(1f))
            Text("Emotes", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.weight(1.3f))
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(emoteList) { emote ->
                EmoteGridCard(emote) {
                    openCustomTab(context, AppConfig.emotesUrl)
                    val combinedDescription = "${emote.beforeSelectRank}@@${emote.afterSelectRank}"
                    navController.navigate("emoteDetail/${emote.name}/${combinedDescription.replace("/", "|")}/${emote.assetPath.replace("/", "|")}")
                }
            }
        }
    }
}

@Composable
fun EmoteGridCard(emote: EmoteItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(160.dp).clickable { onClick() },
        backgroundColor = Color(0xFF0D1927),
        shape = RoundedCornerShape(15.dp),
        border = BorderStroke(1.dp, Color(0xFF0099FF).copy(alpha = 0.5f))
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("file:///android_asset/${emote.assetPath}")
                    .build(),
                contentDescription = emote.name,
                modifier = Modifier
                    .size(110.dp)
                    .background(Color(0xFF0099FF).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                    .padding(8.dp)
            )
            
            // Overlaying the name at the bottom
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 8.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Text(
                    text = emote.name,
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
