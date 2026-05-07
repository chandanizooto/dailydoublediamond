package com.app.dailydiamondguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.app.dailydiamondguide.ui.theme.DiamondGuideTheme
import com.izooto.iZooto
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import android.os.Build
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { _ -> 
        // Permission result handled
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // iZooto prompt removed to use standard Android system dialog
        // iZooto.promptForPushNotifications()

        setContent {
            DiamondGuideTheme {
                LaunchedEffect(Unit) {
                    RemoteConfig.fetchConfig()
                }
                MainNavigation()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Check every time app comes to foreground until granted
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != 
                PackageManager.PERMISSION_GRANTED) {
                checkAndRequestNotificationPermission()
            }
        }
    }

    private fun checkAndRequestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED -> {
                    // Permission already granted
                }
                else -> {
                    // Request permission
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        }
    }
}

@Composable
fun MainNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "diamond_landing") {
        composable("diamond_landing") { DiamondLandingScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("calculator") { CalculatorScreen(navController) }
        composable("characters") { CharactersScreen(navController) }
        composable("pets") { PetsScreen(navController) }
        composable("bundles") { BundlesScreen(navController) }
        composable("bundleDetail/{name}/{description}/{assetPath}") { backStackEntry: NavBackStackEntry ->
            BundleDetailScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("petDetail/{name}/{description}/{assetPath}") { backStackEntry: NavBackStackEntry ->
            PetDetailScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("weaponDetail/{name}/{description}/{assetPath}") { backStackEntry: NavBackStackEntry ->
            WeaponDetailScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("vehicleDetail/{name}/{description}/{assetPath}") { backStackEntry: NavBackStackEntry ->
            VehicleDetailScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("emoteDetail/{name}/{description}/{assetPath}") { backStackEntry: NavBackStackEntry ->
            EmoteDetailScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("parachuteDetail/{name}/{description}/{assetPath}") { backStackEntry: NavBackStackEntry ->
            ParachuteDetailScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("weapons") { WeaponsScreen(navController) }
        composable("vehicles") { VehiclesScreen(navController) }
        composable("tips") { TipsScreen(navController) }
        composable("emotes") { EmotesScreen(navController) }
        composable("parachute") { ParachuteScreen(navController) }
        composable("enterID/{name}/{description}/{assetPath}") { backStackEntry ->
            EnterIDScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("selectRank/{name}/{description}/{assetPath}") { backStackEntry ->
            SelectRankScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("finalApply/{name}/{description}/{assetPath}") { backStackEntry ->
            FinalApplyScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("characterDetail/{name}/{description}/{assetPath}") { backStackEntry: NavBackStackEntry ->
            CharacterDetailScreen(
                navController,
                backStackEntry.arguments?.getString("name"),
                backStackEntry.arguments?.getString("description"),
                backStackEntry.arguments?.getString("assetPath")?.replace("|", "/")
            )
        }
        composable("tipsDetail/{title}") { backStackEntry ->
            TipDetailScreen(
                navController,
                backStackEntry.arguments?.getString("title")
            )
        }
    }
}
