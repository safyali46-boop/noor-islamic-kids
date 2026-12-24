package com.noor.islamicforkids.ui

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.noor.islamicforkids.data.ProgressStore
import com.noor.islamicforkids.ui.screens.AdhkarScreen
import com.noor.islamicforkids.ui.screens.BadgesScreen
import com.noor.islamicforkids.ui.screens.GamesScreen
import com.noor.islamicforkids.ui.screens.HomeScreen
import com.noor.islamicforkids.ui.screens.LettersAkhlaqScreen
import com.noor.islamicforkids.ui.screens.SettingsScreen
import com.noor.islamicforkids.ui.screens.StoriesScreen
import com.noor.islamicforkids.ui.screens.SurahsScreen
import com.noor.islamicforkids.ui.screens.WorshipScreen
import com.noor.islamicforkids.ui.theme.EmeraldPrimary
import com.noor.islamicforkids.ui.theme.EmeraldSoft
import com.noor.islamicforkids.ui.theme.IvoryBg

private object Routes {
    const val HOME = "home"
    const val ADHKAR = "adhkar"
    const val WORSHIP = "worship"
    const val STORIES = "stories"
    const val SURAHS = "surahs"
    const val LETTERS = "letters"
    const val GAMES = "games"
    const val BADGES = "badges"
    const val SETTINGS = "settings"
}

private data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

@Composable
fun NoorApp(store: ProgressStore) {
    val navController = rememberNavController()
    val state by store.state.collectAsState()
    val context = LocalContext.current
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Routes.HOME

    val bottomItems = listOf(
        BottomNavItem(Routes.HOME, "الرئيسية", Icons.Rounded.Home),
        BottomNavItem(Routes.ADHKAR, "الأذكار", Icons.Rounded.Favorite),
        BottomNavItem(Routes.SURAHS, "القرآن", Icons.Rounded.AutoStories),
        BottomNavItem(Routes.GAMES, "الألعاب", Icons.Rounded.SportsEsports),
        BottomNavItem(Routes.BADGES, "الأوسمة", Icons.Rounded.EmojiEvents)
    )

    val showBottomBar = bottomItems.any { it.route == currentRoute }

    Scaffold(
        containerColor = IvoryBg,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    bottomItems.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.label
                                )
                            },
                            label = {
                                Text(
                                    text = item.label,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = EmeraldPrimary,
                                selectedTextColor = EmeraldPrimary,
                                indicatorColor = EmeraldSoft,
                                unselectedIconColor = Color(0xFF6B7280),
                                unselectedTextColor = Color(0xFF6B7280)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    state = state,
                    dailyBonusAvailable = store.isDailyBonusAvailable(),
                    onSelectTier = { store.setAgeTier(it) },
                    onClaimDailyBonus = {
                        if (store.claimDailyBonus()) {
                            Toast.makeText(
                                context,
                                "مبروك! حصلت على هدية اليوم +10 نجوم 🎁",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },
                    onOpenAdhkar = { navController.navigate(Routes.ADHKAR) },
                    onOpenWorship = { navController.navigate(Routes.WORSHIP) },
                    onOpenStories = { navController.navigate(Routes.STORIES) },
                    onOpenSurahs = { navController.navigate(Routes.SURAHS) },
                    onOpenLetters = { navController.navigate(Routes.LETTERS) },
                    onOpenGames = { navController.navigate(Routes.GAMES) },
                    onOpenBadges = { navController.navigate(Routes.BADGES) },
                    onOpenSettings = { navController.navigate(Routes.SETTINGS) }
                )
            }

            composable(Routes.ADHKAR) {
                AdhkarScreen(
                    state = state,
                    onMarkDhikrDone = { id, stars -> store.markDhikrDone(id, stars) },
                    onIncrementTasbih = { store.incrementTasbih() }
                )
            }

            composable(Routes.WORSHIP) {
                WorshipScreen(
                    state = state,
                    onToggleWuduStep = { store.toggleWuduStep(it) },
                    onResetWudu = { store.resetWuduSteps() },
                    onTogglePrayerStep = { store.togglePrayerStep(it) },
                    onResetPrayer = { store.resetPrayerSteps() },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Routes.STORIES) {
                StoriesScreen(
                    state = state,
                    onMarkStoryRead = { id, stars -> store.markStoryRead(id, stars) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Routes.SURAHS) {
                SurahsScreen(
                    state = state,
                    onMarkSurahMastered = { id, stars -> store.markSurahMastered(id, stars) }
                )
            }

            composable(Routes.LETTERS) {
                LettersAkhlaqScreen(
                    state = state,
                    onMarkLetterLearned = { store.markLetterLearned(it) },
                    onToggleAkhlaq = { id, stars -> store.toggleAkhlaq(id, stars) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Routes.GAMES) {
                GamesScreen(
                    state = state,
                    onQuizFinished = { score, earned -> store.recordQuizResult(score, earned) },
                    onMemoryGameWon = { store.recordMemoryGameWin() }
                )
            }

            composable(Routes.BADGES) {
                BadgesScreen(state = state)
            }

            composable(Routes.SETTINGS) {
                SettingsScreen(
                    state = state,
                    onSelectTier = { store.setAgeTier(it) },
                    onResetProgress = {
                        store.resetAllProgress()
                        Toast.makeText(context, "تمت إعادة الضبط بنجاح", Toast.LENGTH_SHORT).show()
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
