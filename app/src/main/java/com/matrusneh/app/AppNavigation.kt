package com.matrusneh.app

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.matrusneh.app.ui.checkup.CheckupScreen
import com.matrusneh.app.ui.contraction.ContractionScreen
import com.matrusneh.app.ui.danger.DangerSignScreen
import com.matrusneh.app.ui.growth.BabyGrowthScreen
import com.matrusneh.app.ui.health.HealthTrackingScreen
import com.matrusneh.app.ui.home.HomeScreen
import com.matrusneh.app.ui.kick.KickCounterScreen
import com.matrusneh.app.ui.kick.KickHistoryScreen
import com.matrusneh.app.ui.mood.MoodJournalScreen
import com.matrusneh.app.ui.nutrition.NutritionScreen
import com.matrusneh.app.ui.onboarding.OnboardingScreen
import com.matrusneh.app.ui.profile.ProfileScreen
import com.matrusneh.app.ui.splash.SplashScreen
import com.matrusneh.app.ui.tips.TipsScreen
import com.matrusneh.app.ui.water.WaterIntakeScreen
import com.matrusneh.app.ui.theme.*

data class BottomNavItem(
    val route: String,
    val label: String,
    val emoji: String
)

val bottomNavItems = listOf(
    BottomNavItem("home", "ಮನೆ", "🏠"),
    BottomNavItem("kick", "ಒದೆತ", "👶"),
    BottomNavItem("nutrition", "ಆಹಾರ", "🥗"),
    BottomNavItem("checkup", "ತಪಾಸಣೆ", "📅"),
    BottomNavItem("profile", "ಪ್ರೊಫೈಲ್", "👤")
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    val showBottomBar = currentRoute in bottomNavItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 4.dp
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                if (currentRoute != item.route) {
                                    navController.navigate(item.route) {
                                        popUpTo("home") { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = {
                                Text(
                                    text = item.emoji,
                                    fontSize = if (selected) 22.sp else 20.sp
                                )
                            },
                            label = {
                                Text(
                                    text = item.label,
                                    fontSize = 10.sp,
                                    fontWeight = if (selected) FontWeight.Bold
                                    else FontWeight.Normal
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PinkPrimary,
                                selectedTextColor = PinkPrimary,
                                indicatorColor = PinkLight,
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary
                            )
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("splash") {
                SplashScreen(
                    onSplashComplete = {
                        navController.navigate("onboarding") {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                )
            }
            composable("onboarding") {
                OnboardingScreen(
                    onComplete = {
                        navController.navigate("home") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                )
            }
            composable("home") {
                HomeScreen(
                    onKickCounter = { navController.navigate("kick") },
                    onNutrition = { navController.navigate("nutrition") },
                    onDangerSigns = { navController.navigate("danger") },
                    onCheckup = { navController.navigate("checkup") },
                    onBabyGrowth = { navController.navigate("growth") },
                    onHealthTracking = { navController.navigate("health") },
                    onContraction = { navController.navigate("contraction") },
                    onWater = { navController.navigate("water") },
                    onMood = { navController.navigate("mood") },
                    onTips = { navController.navigate("tips") }
                )
            }
            composable("kick") {
                KickCounterScreen(
                    onBack = { navController.popBackStack() },
                    onHistory = { navController.navigate("kickhistory") }
                )
            }
            composable("nutrition") {
                NutritionScreen(onBack = { navController.popBackStack() })
            }
            composable("danger") {
                DangerSignScreen(onBack = { navController.popBackStack() })
            }
            composable("checkup") {
                CheckupScreen(onBack = { navController.popBackStack() })
            }
            composable("growth") {
                BabyGrowthScreen(
                    currentWeek = 28,
                    onBack = { navController.popBackStack() }
                )
            }
            composable("kickhistory") {
                KickHistoryScreen(onBack = { navController.popBackStack() })
            }
            composable("health") {
                HealthTrackingScreen(onBack = { navController.popBackStack() })
            }
            composable("contraction") {
                ContractionScreen(onBack = { navController.popBackStack() })
            }
            composable("water") {
                WaterIntakeScreen(onBack = { navController.popBackStack() })
            }
            composable("mood") {
                MoodJournalScreen(onBack = { navController.popBackStack() })
            }
            composable("tips") {
                TipsScreen(onBack = { navController.popBackStack() })
            }
            composable("profile") {
                ProfileScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}