package com.noor.islamicforkids.ui.screens

import android.widget.Toast
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noor.islamicforkids.data.AdhkarCategory
import com.noor.islamicforkids.data.AdhkarData
import com.noor.islamicforkids.data.DhikrItem
import com.noor.islamicforkids.data.ProgressState
import com.noor.islamicforkids.ui.components.InfoChip
import com.noor.islamicforkids.ui.components.ListenButton
import com.noor.islamicforkids.ui.components.NoorScreenHeader
import com.noor.islamicforkids.ui.components.StarPill
import com.noor.islamicforkids.ui.theme.AmberBright
import com.noor.islamicforkids.ui.theme.AmberSoft
import com.noor.islamicforkids.ui.theme.EmeraldDark
import com.noor.islamicforkids.ui.theme.EmeraldPrimary
import com.noor.islamicforkids.ui.theme.EmeraldSoft
import com.noor.islamicforkids.ui.theme.IvoryBg
import com.noor.islamicforkids.ui.theme.MintGreen
import com.noor.islamicforkids.ui.theme.MintSoft
import com.noor.islamicforkids.ui.theme.WarmBorder
import com.noor.islamicforkids.util.rememberArabicSpeech

@Composable
fun AdhkarScreen(
    state: ProgressState,
    onMarkDhikrDone: (String, Int) -> Boolean,
    onIncrementTasbih: () -> Unit,
    onBack: (() -> Unit)? = null
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val speech = rememberArabicSpeech()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IvoryBg)
    ) {
        NoorScreenHeader(
            title = "الأذكار والتسبيح",
            subtitle = "بذكر الله تطمئن القلوب",
            emoji = "📿",
            onBack = onBack,
            trailing = { StarPill(stars = state.stars) }
        )

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            contentColor = EmeraldPrimary,
            indicator = { positions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(positions[selectedTab]),
                    color = EmeraldPrimary
                )
            }
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("أذكار يومية", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("المسبحة الإلكترونية", fontWeight = FontWeight.Bold) }
            )
        }

        if (selectedTab == 0) {
            AdhkarListTab(
                state = state,
                onMarkDhikrDone = onMarkDhikrDone,
                onSpeak = { speech.speak(it) }
            )
        } else {
            TasbihCounterTab(
                totalLifetimeCount = state.totalTasbihCount,
                onIncrement = onIncrementTasbih,
                onSpeak = { speech.speak(it) }
            )
        }
    }
}

@Composable
private fun AdhkarListTab(
    state: ProgressState,
    onMarkDhikrDone: (String, Int) -> Boolean,
    onSpeak: (String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf(AdhkarCategory.MORNING) }
    val counts = remember { mutableStateMapOf<String, Int>() }
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    val items = remember(selectedCategory) {
        AdhkarData.adhkarList.filter { it.category == selectedCategory }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(AdhkarCategory.entries) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text("${cat.emoji} ${cat.title}") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = EmeraldPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }

        items(items, key = { it.id }) { dhikr ->
            val currentCount = counts[dhikr.id] ?: 0
            val completedBefore = state.completedAdhkar.contains(dhikr.id)
            DhikrCard(
                dhikr = dhikr,
                currentCount = currentCount,
                completedBefore = completedBefore,
                onTapCount = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    val next = (currentCount + 1).coerceAtMost(dhikr.repeatCount)
                    counts[dhikr.id] = next
                    if (next == dhikr.repeatCount) {
                        val earned = onMarkDhikrDone(dhikr.id, dhikr.stars)
                        if (earned) {
                            Toast.makeText(
                                context,
                                "أحسنت! ربحت +${dhikr.stars} نجوم ⭐",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                },
                onResetCount = { counts[dhikr.id] = 0 },
                onSpeak = { onSpeak(dhikr.arabicText) }
            )
        }
    }
}

@Composable
private fun DhikrCard(
    dhikr: DhikrItem,
    currentCount: Int,
    completedBefore: Boolean,
    onTapCount: () -> Unit,
    onResetCount: () -> Unit,
    onSpeak: () -> Unit
) {
    val isDoneNow = currentCount >= dhikr.repeatCount
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDoneNow || completedBefore) Color(0xFFF6FEF9) else Color.White
        ),
        border = BorderStroke(
            1.dp,
            if (isDoneNow || completedBefore) MintGreen.copy(alpha = 0.45f) else WarmBorder
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (completedBefore) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "مكتمل",
                            tint = MintGreen,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Text(
                        text = dhikr.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = EmeraldDark
                    )
                }
                ListenButton(onClick = onSpeak)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = EmeraldSoft.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = dhikr.arabicText,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = 20.sp,
                        lineHeight = 34.sp
                    ),
                    textAlign = TextAlign.Center,
                    color = Color(0xFF0B3D38),
                    modifier = Modifier.padding(14.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "المعنى: ${dhikr.meaning}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "✨ ${dhikr.rewardNote}",
                style = MaterialTheme.typography.labelMedium,
                color = EmeraldPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                InfoChip(
                    text = if (completedBefore) "مكتمل (+${dhikr.stars} ⭐)" else "الهدف: ${dhikr.repeatCount} ×",
                    backgroundColor = if (completedBefore) MintSoft else AmberSoft,
                    contentColor = if (completedBefore) Color(0xFF166534) else Color(0xFF92400E)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (currentCount > 0) {
                        OutlinedButton(
                            onClick = onResetCount,
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = "إعادة",
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Button(
                        onClick = onTapCount,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDoneNow) MintGreen else EmeraldPrimary
                        )
                    ) {
                        Text(
                            text = if (isDoneNow) "أتممت الذكر ✅" else "قرأتها ($currentCount/${dhikr.repeatCount})",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TasbihCounterTab(
    totalLifetimeCount: Int,
    onIncrement: () -> Unit,
    onSpeak: (String) -> Unit
) {
    var selectedPreset by remember { mutableStateOf(AdhkarData.tasbihPresets.first()) }
    var sessionCount by remember { mutableIntStateOf(0) }
    var target by remember { mutableIntStateOf(selectedPreset.defaultTarget) }
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    val progress = (sessionCount.toFloat() / target.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
    val animatedScale by animateFloatAsState(
        targetValue = if (sessionCount % 2 == 0) 1f else 0.96f,
        label = "tasbihScale"
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(AdhkarData.tasbihPresets) { preset ->
                    FilterChip(
                        selected = preset.id == selectedPreset.id,
                        onClick = {
                            selectedPreset = preset
                            sessionCount = 0
                            target = preset.defaultTarget
                        },
                        label = { Text(preset.phrase) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = EmeraldPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, WarmBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = selectedPreset.phrase,
                        style = MaterialTheme.typography.headlineLarge,
                        color = EmeraldDark,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = selectedPreset.meaning,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    ListenButton(onClick = { onSpeak(selectedPreset.phrase) })
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(230.dp)
                    .scale(animatedScale)
                    .clip(CircleShape)
                    .background(EmeraldSoft.copy(alpha = 0.45f))
                    .clickable {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        sessionCount++
                        onIncrement()
                        if (sessionCount == target) {
                            Toast.makeText(
                                context,
                                "ما شاء الله! أكملت $target تسبيحة 🎉",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
            ) {
                CircularProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxSize().padding(10.dp),
                    strokeWidth = 12.dp,
                    color = if (sessionCount >= target) AmberBright else EmeraldPrimary,
                    trackColor = EmeraldSoft
                )
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$sessionCount",
                        fontSize = 56.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = EmeraldDark
                    )
                    Text(
                        text = "من $target",
                        style = MaterialTheme.typography.titleMedium,
                        color = EmeraldPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.TouchApp,
                            contentDescription = null,
                            tint = EmeraldPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "اضغط للتسبيح",
                            style = MaterialTheme.typography.labelMedium,
                            color = EmeraldPrimary
                        )
                    }
                }
            }
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { sessionCount = 0 },
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("تصفير العداد")
                }

                InfoChip(
                    text = "مجموع تسبيحاتك: $totalLifetimeCount",
                    backgroundColor = AmberSoft,
                    contentColor = Color(0xFF92400E)
                )
            }
        }
    }
}
