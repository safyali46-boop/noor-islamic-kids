package com.noor.islamicforkids.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noor.islamicforkids.data.AdhkarData
import com.noor.islamicforkids.data.AgeTier
import com.noor.islamicforkids.data.LettersAkhlaqData
import com.noor.islamicforkids.data.ProgressState
import com.noor.islamicforkids.data.QuizData
import com.noor.islamicforkids.data.StoriesData
import com.noor.islamicforkids.data.SurahsData
import com.noor.islamicforkids.data.WorshipData
import com.noor.islamicforkids.ui.components.AgeTierSelector
import com.noor.islamicforkids.ui.components.IslamicGeometricPattern
import com.noor.islamicforkids.ui.components.ModuleCard
import com.noor.islamicforkids.ui.components.SectionTitleRow
import com.noor.islamicforkids.ui.theme.AmberBright
import com.noor.islamicforkids.ui.theme.AmberGold
import com.noor.islamicforkids.ui.theme.AmberSoft
import com.noor.islamicforkids.ui.theme.EmeraldDark
import com.noor.islamicforkids.ui.theme.EmeraldPrimary
import com.noor.islamicforkids.ui.theme.EmeraldSoft
import com.noor.islamicforkids.ui.theme.IvoryBg
import com.noor.islamicforkids.ui.theme.MintGreen
import com.noor.islamicforkids.ui.theme.MintSoft
import com.noor.islamicforkids.ui.theme.OrangeSoft
import com.noor.islamicforkids.ui.theme.OrangeWarm
import com.noor.islamicforkids.ui.theme.PlumPurple
import com.noor.islamicforkids.ui.theme.PlumSoft
import com.noor.islamicforkids.ui.theme.RoseCoral
import com.noor.islamicforkids.ui.theme.RoseSoft
import com.noor.islamicforkids.ui.theme.SkyBlue
import com.noor.islamicforkids.ui.theme.SkySoft

@Composable
fun HomeScreen(
    state: ProgressState,
    dailyBonusAvailable: Boolean,
    onSelectTier: (AgeTier) -> Unit,
    onClaimDailyBonus: () -> Unit,
    onOpenAdhkar: () -> Unit,
    onOpenWorship: () -> Unit,
    onOpenStories: () -> Unit,
    onOpenSurahs: () -> Unit,
    onOpenLetters: () -> Unit,
    onOpenGames: () -> Unit,
    onOpenBadges: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val unlockedBadgesCount = QuizData.badges.count { it.isUnlocked(state) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(IvoryBg),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Greeting Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
                    .background(Brush.linearGradient(listOf(EmeraldPrimary, EmeraldDark)))
            ) {
                IslamicGeometricPattern(
                    color = Color.White.copy(alpha = 0.08f),
                    modifier = Modifier.matchParentSize()
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "السلام عليكم يا بطل! 🌙",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White
                            )
                            Text(
                                text = "رحلتك اليومية في نور الصغير",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                        IconButton(
                            onClick = onOpenSettings,
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.16f))
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = "الإعدادات",
                                tint = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Level & Stars Card
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.15f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(AmberBright),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Star,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = "المستوى ${state.level}: ${state.levelTitle}",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "${state.stars} نجمة • $unlockedBadgesCount أوسمة",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = Color.White.copy(alpha = 0.88f)
                                        )
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = AmberSoft
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.LocalFireDepartment,
                                            contentDescription = null,
                                            tint = OrangeWarm,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "${state.streakDays} يوم",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = Color(0xFF9A3412)
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            LinearProgressIndicator(
                                progress = { state.starsInCurrentLevel / 50f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = AmberBright,
                                trackColor = Color.White.copy(alpha = 0.25f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "باقي ${50 - state.starsInCurrentLevel} نجمة للمستوى التالي ✨",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White.copy(alpha = 0.88f)
                            )
                        }
                    }
                }
            }
        }

        // Age Tier Selector (3-15 years)
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                SectionTitleRow(
                    title = "اختر الفئة العمرية",
                    icon = Icons.Rounded.AutoAwesome
                )
                Spacer(modifier = Modifier.height(8.dp))
                AgeTierSelector(
                    selected = state.ageTier,
                    onSelect = onSelectTier
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = state.ageTier.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = EmeraldDark
                )
            }
        }

        // Daily Gift Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (dailyBonusAvailable) AmberSoft else MintSoft
                ),
                border = BorderStroke(
                    1.dp,
                    if (dailyBonusAvailable) AmberBright.copy(alpha = 0.5f) else MintGreen.copy(alpha = 0.4f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = if (dailyBonusAvailable) "🎁" else "✅",
                            fontSize = 30.sp
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = if (dailyBonusAvailable) "هدية اليوم جاهزة!" else "أحسنت! أخذت هدية اليوم",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (dailyBonusAvailable) Color(0xFF92400E) else Color(0xFF166534)
                            )
                            Text(
                                text = if (dailyBonusAvailable) "اضغط لتحصل على +10 نجوم جديدة" else "عد غدًا لتواصل سلسلتك الجميلة",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF4B5563),
                                fontSize = 12.sp
                            )
                        }
                    }
                    if (dailyBonusAvailable) {
                        Button(
                            onClick = onClaimDailyBonus,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AmberGold)
                        ) {
                            Text("استلم", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // All 6 Sections Grid
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SectionTitleRow(title = "أقسام التعلم والمرح")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ModuleCard(
                        title = "الأذكار والتسبيح",
                        subtitle = "أدعية يومية ومسبحة",
                        emoji = "📿",
                        progressText = "${state.completedAdhkar.size}/${AdhkarData.adhkarList.size} ذكر",
                        bgColor = EmeraldSoft,
                        accentColor = EmeraldPrimary,
                        recommended = state.ageTier == AgeTier.LITTLE,
                        onClick = onOpenAdhkar,
                        modifier = Modifier.weight(1f)
                    )
                    ModuleCard(
                        title = "الوضوء والصلاة",
                        subtitle = "تعليم خطوة بخطوة",
                        emoji = "🕌",
                        progressText = "${state.completedWuduSteps.size + state.completedPrayerSteps.size}/${WorshipData.wuduSteps.size + WorshipData.prayerSteps.size} خطوة",
                        bgColor = SkySoft,
                        accentColor = SkyBlue,
                        recommended = state.ageTier == AgeTier.HERO,
                        onClick = onOpenWorship,
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ModuleCard(
                        title = "قصص الأنبياء",
                        subtitle = "والسيرة بأسلوب مبسط",
                        emoji = "📚",
                        progressText = "${state.readStories.size}/${StoriesData.stories.size} قصص",
                        bgColor = PlumSoft,
                        accentColor = PlumPurple,
                        recommended = state.ageTier == AgeTier.HERO,
                        onClick = onOpenStories,
                        modifier = Modifier.weight(1f)
                    )
                    ModuleCard(
                        title = "جزء عمّ",
                        subtitle = "سور قصيرة وتفسير سهل",
                        emoji = "📖",
                        progressText = "${state.masteredSurahs.size}/${SurahsData.surahs.size} سور",
                        bgColor = MintSoft,
                        accentColor = MintGreen,
                        recommended = state.ageTier == AgeTier.YOUTH,
                        onClick = onOpenSurahs,
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ModuleCard(
                        title = "الحروف والأخلاق",
                        subtitle = "28 حرفًا و12 خلقًا",
                        emoji = "🔤",
                        progressText = "${state.learnedLetters.size}/28 حرف",
                        bgColor = RoseSoft,
                        accentColor = RoseCoral,
                        recommended = state.ageTier == AgeTier.LITTLE,
                        onClick = onOpenLetters,
                        modifier = Modifier.weight(1f)
                    )
                    ModuleCard(
                        title = "ألعاب ومسابقات",
                        subtitle = "أسئلة وتطابق البطاقات",
                        emoji = "🎮",
                        progressText = "الأفضل: ${state.quizBestScore}",
                        bgColor = OrangeSoft,
                        accentColor = OrangeWarm,
                        recommended = state.ageTier == AgeTier.YOUTH,
                        onClick = onOpenGames,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Badges Preview Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clickable(onClick = onOpenBadges),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE7DFCF)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(AmberSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.EmojiEvents,
                                contentDescription = null,
                                tint = AmberGold,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "غرفة الأوسمة والمكافآت",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "حصلت على $unlockedBadgesCount من أصل ${QuizData.badges.size} أوسمة",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                    Text(
                        text = "عرض الكل",
                        style = MaterialTheme.typography.labelLarge,
                        color = EmeraldPrimary
                    )
                }
            }
        }
    }
}
