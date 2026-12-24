package com.noor.islamicforkids.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noor.islamicforkids.data.AgeTier
import com.noor.islamicforkids.data.ProgressState
import com.noor.islamicforkids.data.QuizData
import com.noor.islamicforkids.ui.components.AgeTierSelector
import com.noor.islamicforkids.ui.components.InfoChip
import com.noor.islamicforkids.ui.components.NoorScreenHeader
import com.noor.islamicforkids.ui.components.StarPill
import com.noor.islamicforkids.ui.theme.AmberBright
import com.noor.islamicforkids.ui.theme.AmberGold
import com.noor.islamicforkids.ui.theme.AmberSoft
import com.noor.islamicforkids.ui.theme.EmeraldDark
import com.noor.islamicforkids.ui.theme.EmeraldPrimary
import com.noor.islamicforkids.ui.theme.IvoryBg
import com.noor.islamicforkids.ui.theme.MintGreen
import com.noor.islamicforkids.ui.theme.MintSoft
import com.noor.islamicforkids.ui.theme.RoseCoral
import com.noor.islamicforkids.ui.theme.WarmBorder

@Composable
fun BadgesScreen(
    state: ProgressState,
    onBack: (() -> Unit)? = null
) {
    val unlockedCount = QuizData.badges.count { it.isUnlocked(state) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IvoryBg)
    ) {
        NoorScreenHeader(
            title = "الأوسمة والمكافآت",
            subtitle = "فتحت $unlockedCount من ${QuizData.badges.size} أوسمة رائعة",
            emoji = "🏆",
            gradientColors = listOf(AmberGold, Color(0xFFB45309)),
            onBack = onBack,
            trailing = { StarPill(stars = state.stars) }
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(QuizData.badges, key = { it.id }) { badge ->
                val unlocked = badge.isUnlocked(state)
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (unlocked) AmberSoft.copy(alpha = 0.7f) else Color.White
                    ),
                    border = BorderStroke(
                        width = if (unlocked) 2.dp else 1.dp,
                        color = if (unlocked) AmberBright else WarmBorder
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (unlocked) 3.dp else 1.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp)
                            .alpha(if (unlocked) 1f else 0.65f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .clip(CircleShape)
                                .background(if (unlocked) Color.White else Color(0xFFF3EDE0)),
                            contentAlignment = Alignment.Center
                        ) {
                            if (unlocked) {
                                Text(text = badge.emoji, fontSize = 30.sp)
                            } else {
                                Icon(
                                    imageVector = Icons.Rounded.Lock,
                                    contentDescription = "مقفل",
                                    tint = Color(0xFF9CA3AF),
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = badge.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = if (unlocked) Color(0xFF78350F) else Color(0xFF374151),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = badge.description,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        InfoChip(
                            text = if (unlocked) "مفتوح ✅" else badge.requiredText,
                            backgroundColor = if (unlocked) MintSoft else Color(0xFFF3EDE0),
                            contentColor = if (unlocked) Color(0xFF166534) else Color(0xFF6B7280)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    state: ProgressState,
    onSelectTier: (AgeTier) -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit
) {
    var showConfirmReset by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IvoryBg)
    ) {
        NoorScreenHeader(
            title = "الإعدادات",
            subtitle = "تخصيص تجربة الطفل والعائلة",
            emoji = "⚙️",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "الفئة العمرية الافتراضية",
                            style = MaterialTheme.typography.titleMedium,
                            color = EmeraldDark
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        AgeTierSelector(
                            selected = state.ageTier,
                            onSelect = onSelectTier
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "ملخص الإنجاز",
                            style = MaterialTheme.typography.titleMedium,
                            color = EmeraldDark
                        )
                        SummaryRow("إجمالي النجوم", "${state.stars} ⭐")
                        SummaryRow("الأذكار المكتملة", "${state.completedAdhkar.size}")
                        SummaryRow("مجموع التسبيحات", "${state.totalTasbihCount}")
                        SummaryRow("قصص الأنبياء المقروءة", "${state.readStories.size}")
                        SummaryRow("السور المتقنة", "${state.masteredSurahs.size}")
                        SummaryRow("الحروف المتعلّمة", "${state.learnedLetters.size} / 28")
                        SummaryRow("الأخلاق المطبّقة", "${state.practicedAkhlaq.size} / 12")
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "عن تطبيق نور الصغير",
                            style = MaterialTheme.typography.titleMedium,
                            color = EmeraldDark
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "تطبيق تعليمي إسلامي شامل للأطفال والفتيان من 3 إلى 15 سنة. يعمل بالكامل بدون إنترنت ويحفظ التقدم محليًا على الجهاز بأمان دون إعلانات أو تتبع.",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        InfoChip(text = "الإصدار 1.0.0 • بدون إعلانات")
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = { showConfirmReset = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, RoseCoral.copy(alpha = 0.6f))
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteForever,
                        contentDescription = null,
                        tint = RoseCoral
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "إعادة ضبط التقدم والنجوم",
                        color = RoseCoral,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

    if (showConfirmReset) {
        AlertDialog(
            onDismissRequest = { showConfirmReset = false },
            title = { Text("تأكيد إعادة الضبط") },
            text = { Text("هل تريد حقًا مسح جميع النجوم والأوسمة والتقدم المحفوظ على هذا الجهاز؟") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showConfirmReset = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoseCoral)
                ) {
                    Text("نعم، امسح التقدم")
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmReset = false }) {
                    Text("إلغاء")
                }
            }
        )
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = EmeraldPrimary
        )
    }
}
