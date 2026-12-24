package com.noor.islamicforkids.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noor.islamicforkids.data.ArabicLetter
import com.noor.islamicforkids.data.LettersAkhlaqData
import com.noor.islamicforkids.data.ProgressState
import com.noor.islamicforkids.ui.components.InfoChip
import com.noor.islamicforkids.ui.components.ListenButton
import com.noor.islamicforkids.ui.components.NoorScreenHeader
import com.noor.islamicforkids.ui.components.StarPill
import com.noor.islamicforkids.ui.theme.AmberSoft
import com.noor.islamicforkids.ui.theme.IvoryBg
import com.noor.islamicforkids.ui.theme.MintGreen
import com.noor.islamicforkids.ui.theme.MintSoft
import com.noor.islamicforkids.ui.theme.RoseCoral
import com.noor.islamicforkids.ui.theme.RoseSoft
import com.noor.islamicforkids.ui.theme.WarmBorder
import com.noor.islamicforkids.util.rememberArabicSpeech

@Composable
fun LettersAkhlaqScreen(
    state: ProgressState,
    onMarkLetterLearned: (String) -> Boolean,
    onToggleAkhlaq: (String, Int) -> Boolean,
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val speech = rememberArabicSpeech()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IvoryBg)
    ) {
        NoorScreenHeader(
            title = "الحروف والأخلاق",
            subtitle = "لغة القرآن وأخلاق المسلم الصغير",
            emoji = "🔤",
            gradientColors = listOf(RoseCoral, Color(0xFFBE123C)),
            onBack = onBack,
            trailing = { StarPill(stars = state.stars) }
        )

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            contentColor = RoseCoral,
            indicator = { positions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(positions[selectedTab]),
                    color = RoseCoral
                )
            }
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("الحروف الهجائية (${state.learnedLetters.size}/28)", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("أخلاق المسلم (${state.practicedAkhlaq.size}/12)", fontWeight = FontWeight.Bold) }
            )
        }

        if (selectedTab == 0) {
            LettersGridTab(
                learned = state.learnedLetters,
                onMarkLearned = onMarkLetterLearned,
                onSpeak = { speech.speak(it) }
            )
        } else {
            AkhlaqTab(
                practiced = state.practicedAkhlaq,
                onToggle = onToggleAkhlaq,
                onSpeak = { speech.speak(it) }
            )
        }
    }
}

@Composable
private fun LettersGridTab(
    learned: Set<String>,
    onMarkLearned: (String) -> Boolean,
    onSpeak: (String) -> Unit
) {
    var selectedLetter by remember { mutableStateOf<ArabicLetter?>(null) }
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    val palette = listOf(
        Color(0xFFFFE4E6) to Color(0xFFBE123C),
        Color(0xFFD9F5F0) to Color(0xFF0F766E),
        Color(0xFFFEF3C7) to Color(0xFFB45309),
        Color(0xFFE0F2FE) to Color(0xFF0369A1),
        Color(0xFFEDE9FE) to Color(0xFF6D28D9),
        Color(0xFFDCFCE7) to Color(0xFF15803D)
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(LettersAkhlaqData.letters) { item ->
            val idx = LettersAkhlaqData.letters.indexOf(item)
            val (bg, fg) = palette[idx % palette.size]
            val isLearned = learned.contains(item.letter)
            Surface(
                modifier = Modifier
                    .aspectRatio(0.95f)
                    .clip(RoundedCornerShape(18.dp))
                    .clickable {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        selectedLetter = item
                        onSpeak("${item.name}، ${item.exampleWord}")
                    },
                shape = RoundedCornerShape(18.dp),
                color = if (isLearned) bg else Color.White,
                border = BorderStroke(
                    width = if (isLearned) 2.dp else 1.dp,
                    color = if (isLearned) fg.copy(alpha = 0.6f) else WarmBorder
                ),
                shadowElevation = 2.dp
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (isLearned) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MintGreen,
                            modifier = Modifier
                                .size(16.dp)
                                .align(Alignment.TopEnd)
                                .padding(2.dp)
                        )
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = item.letter,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = fg
                        )
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFF4B5563)
                        )
                    }
                }
            }
        }
    }

    selectedLetter?.let { letter ->
        val isLearned = learned.contains(letter.letter)
        AlertDialog(
            onDismissRequest = { selectedLetter = null },
            containerColor = Color.White,
            shape = RoundedCornerShape(26.dp),
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "حرف ${letter.name}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = RoseCoral
                    )
                    ListenButton(
                        onClick = { onSpeak("${letter.name}. ${letter.fatha}، ${letter.damma}، ${letter.kasra}. ${letter.exampleWord}") },
                        tint = RoseCoral
                    )
                }
            },
            text = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = RoseSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = letter.letter,
                                fontSize = 68.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = RoseCoral
                            )
                            Text(
                                text = "${letter.exampleEmoji}  ${letter.exampleWord}",
                                style = MaterialTheme.typography.headlineMedium
                            )
                        }
                    }

                    // Harakat practice
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "فتحة" to letter.fatha,
                            "ضمة" to letter.damma,
                            "كسرة" to letter.kasra
                        ).forEach { (title, form) ->
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onSpeak(form) },
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0xFFFAF6EE),
                                border = BorderStroke(1.dp, WarmBorder)
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = form,
                                        fontSize = 28.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1F2937)
                                    )
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color(0xFF6B7280)
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MintSoft.copy(alpha = 0.7f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "🌟 ${letter.islamicFact}",
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center,
                            color = Color(0xFF14532D),
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val earned = onMarkLearned(letter.letter)
                        if (earned) {
                            Toast.makeText(
                                context,
                                "ممتاز! تعلّمت حرف ${letter.name} +3 ⭐",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        selectedLetter = null
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isLearned) MintGreen else RoseCoral
                    )
                ) {
                    Text(if (isLearned) "حفظته ✅" else "تعلّمته! +3 ⭐")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedLetter = null }) {
                    Text("إغلاق")
                }
            }
        )
    }
}

@Composable
private fun AkhlaqTab(
    practiced: Set<String>,
    onToggle: (String, Int) -> Boolean,
    onSpeak: (String) -> Unit
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(LettersAkhlaqData.akhlaqList, key = { it.id }) { item ->
            val isDone = practiced.contains(item.id)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        val added = onToggle(item.id, item.stars)
                        if (added) {
                            Toast.makeText(
                                context,
                                "ما شاء الله! طبّقت خلق ${item.title} +${item.stars} ⭐",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDone) MintSoft.copy(alpha = 0.45f) else Color.White
                ),
                border = BorderStroke(
                    1.dp,
                    if (isDone) MintGreen.copy(alpha = 0.5f) else WarmBorder
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(if (isDone) MintSoft else RoseSoft),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = item.emoji, fontSize = 24.sp)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color(0xFF881337)
                            )
                        }
                        Icon(
                            imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                            contentDescription = null,
                            tint = if (isDone) MintGreen else Color(0xFFBDB6A6),
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = item.description,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = item.reference,
                        style = MaterialTheme.typography.bodyMedium,
                        color = RoseCoral,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AmberSoft.copy(alpha = 0.8f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "🎯 تحدي اليوم: ${item.todayAction}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF78350F),
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(10.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        InfoChip(
                            text = if (isDone) "تم التطبيق ✅" else "اضغط عند التطبيق +${item.stars} ⭐",
                            backgroundColor = if (isDone) MintSoft else RoseSoft,
                            contentColor = if (isDone) Color(0xFF166534) else RoseCoral
                        )
                        ListenButton(
                            onClick = { onSpeak("${item.title}. ${item.description}. ${item.todayAction}") },
                            tint = RoseCoral
                        )
                    }
                }
            }
        }
    }
}
