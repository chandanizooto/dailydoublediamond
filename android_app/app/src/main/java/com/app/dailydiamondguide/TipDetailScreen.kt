package com.app.dailydiamondguide

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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

@Composable
fun TipDetailScreen(navController: NavController, title: String?) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val tipData = getTipDetail(title)

    Scaffold(
        backgroundColor = Color(0xFF020B13),
        bottomBar = { BottomAdBanner() }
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
                    openCustomTab(context, AppConfig.tipsUrl)
                }
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Text("<", color = Color.White, fontSize = 24.sp)
                }
                Text(
                    "Diamond Tips & Tricks",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 12.dp)
                )
                Spacer(modifier = Modifier.weight(1f))
                // Diamond Icon with AD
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

            Spacer(modifier = Modifier.height(8.dp))

            // Main Ad Card (Banner style)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(200.dp),
                backgroundColor = Color(0xFF0D1927),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0xFF0099FF))
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Surface(
                        color = Color(0xFF0099FF),
                        shape = RoundedCornerShape(bottomEnd = 12.dp),
                        modifier = Modifier.align(Alignment.TopStart)
                    ) {
                        Text("Ad", color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), fontSize = 12.sp)
                    }

                    Column(
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data("file:///android_asset/others/diamond_tips_trick.avif")
                                .build(),
                            contentDescription = null,
                            modifier = Modifier.fillMaxWidth().height(100.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(
                                model = ImageRequest.Builder(LocalContext.current)
                                    .data("file:///android_asset/characters/char_patroa.png")
                                    .build(),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp).background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(4.dp))
                            )
                            Spacer(Modifier.width(8.dp))
                            Column {
                                Text("Achieve F Fire Glory!", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Text("★★★★★", color = Color.Yellow, fontSize = 10.sp)
                            }
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }

            // Big Blue Action Button
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { 
                    openCustomTab(context, AppConfig.tipsUrl)
                    if (title == "Choose the correct landing point") {
                        navController.navigate("tipsDetail/Daily Login Reward")
                    }
                },
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0099FF)),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(50.dp)
            ) {
                Text(tipData.buttonText, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Content Text
            Text(
                text = tipData.contentTitle,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = tipData.contentText,
                color = Color.White,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

data class TipDetailData(
    val contentTitle: String,
    val contentText: String,
    val buttonText: String
)

fun getTipDetail(title: String?): TipDetailData {
    return when (title) {
        "Choose the correct landing point" -> TipDetailData(
            "Watch Ads to Earn Free FFF Diamonds",
            "Many trusted apps and reward platforms let you earn free FFF Diamonds simply by watching short video advertisements. These ads usually last between 15 to 30 seconds and reward you with a small number of Diamonds for each view. Though this method can be time-consuming, it's completely free and requires no purchases. Check these platforms daily to maximize your rewards, and only use reliable sources to avoid scams.",
            "Begin Your Battle"
        )
        "Daily Login Reward" -> TipDetailData(
            "Complete Daily Missions to Get Free Diamonds",
            "Daily missions in FFF are an easy and consistent way to earn Diamonds by completing simple in-game challenges. Tasks might include winning matches, eliminating enemies, or using specific weapons or characters. By finishing these daily objectives, you not only earn Diamonds but also sharpen your gameplay skills. Make it a habit to check the mission board every day to collect all available rewards.",
            "F Fire Showdown!"
        )
        "Complete in game achievements" -> TipDetailData(
            "Level Up Your Account to Unlock Diamond Rewards",
            "As you level up your FFF account, you can unlock exclusive rewards, including free Diamonds. Certain level milestones grant valuable in-game currency and items to help you progress further. To speed up your level growth, actively participate in events, complete missions, and play ranked matches regularly. This method is perfect for dedicated players looking to earn Diamonds through skill and consistency.",
            "Tap to Start"
        )
        "Explore military sites" -> TipDetailData(
            "Use Reward Apps to Collect FFF Diamonds",
            "Several legit reward-based apps offer users points for completing quick tasks like surveys, app downloads, or playing mini-games. These points can be converted into Google Play credits, which can be used to purchase FFF Diamonds. To stay safe, stick to well-reviewed apps with high ratings. With consistent effort, you can gradually accumulate enough credits to buy Diamonds without spending real cash.",
            "Apply Now"
        )
        "Participate in game events" -> TipDetailData(
            "Invite Friends and Earn Bonus Diamonds",
            "FFF features a referral system that rewards you with Diamonds for inviting your friends. When someone registers using your referral code and hits certain milestones, both you and your friend can earn free Diamonds and other in-game bonuses. It's a win-win situation—grow your in-game squad while earning extra Diamonds. Promote your referral code through social media, messages, or groups to increase your chances of getting more rewards.",
            "Team Up Now"
        )
        else -> TipDetailData(
            title ?: "Tips Detail",
            "Learn more about how to master the game and earn exclusive rewards by following our expert guides. Stay updated with the latest events and missions to maximize your diamond collection.",
            "Explore More"
        )
    }
}
