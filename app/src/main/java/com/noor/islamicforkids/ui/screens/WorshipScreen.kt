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
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noor.islamicforkids.data.ProgressState
import com.noor.islamicforkids.data.WorshipData
import com.noor.islamicforkids.ui.components.InfoChip
import com.noor.islamicforkids.ui.components.ListenButton
import com.noor.islamicforkids.ui.components.NoorScreenHeader
import com.noor.islamicforkids.ui.components.StarPill
import com.noor.islamicforkids.ui.theme.IvoryBg
import com.noor.islamicforkids.ui.theme.MintGreen
import com.noor.islamicforkids.ui.theme.MintSoft
import com.noor.islamicforkids.ui.theme.SkyBlue
import com.noor.islamicforkids.ui.theme.SkySoft
import com.noor.islamicforkids.ui.theme.WarmBorder
import com.noor.islamicforkids.util.rememberArabicSpeech

@Composable
fun WorshipScreen(
    state: ProgressState,
    onToggleWuduStep: (Int) -> Boolean,
    onResetWudu: () -> Unit,
    onTogglePrayerStep: (Int) -> Boolean,
    onResetPrayer: () -> Unit,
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
            title = "الوضوء والصلاة",
            subtitle = "تعلّم خطوة بخطوة بكل سهولة",
            emoji = "🕌",
            gradientColors = listOf(SkyBlue, Color(0xFF0369A1)),
            onBack = onBack,
            trailing = { StarPill(stars = state.stars) }
        )

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            contentColor = SkyBlue,
            indicator = { positions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(positions[selectedTab]),
                    color = SkyBlue
                )
            }
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("الوضوء (10 خطوات)", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("الصلاة (12 خطوة)", fontWeight = FontWeight.Bold) }
            )
        }

        if (selectedTab == 0) {
            WuduTab(
                completed = state.completedWuduSteps,
                onToggleStep = onToggleWuduStep,
                onReset = onResetWudu,
                onSpeak = { speech.speak(it) }
            )
        } else {
            PrayerTab(
                completed = state.completedPrayerSteps,
                onToggleStep = onTogglePrayerStep,
                onReset = onResetPrayer,
                onSpeak = { speech.speak(it) }
            )
        }
    }
}

@Composable
private fun WuduTab(
    completed: Set<Int>,
    onToggleStep: (Int) -> Boolean,
    onReset: () -> Unit,
    onSpeak: (String) -> Unit
) {
    val total = WorshipData.wuduSteps.size
    val progress = completed.size.toFloat() / total.toFloat()
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ProgressBanner(
                title = "تقدمك في تعلم الوضوء",
                countText = "${completed.size} من $total خطوات",
                progress = progress,
                accentColor = SkyBlue,
                onReset = if (completed.isNotEmpty()) onReset else null
            )
        }

        items(WorshipData.wuduSteps, key = { it.number }) { step ->
            val isDone = completed.contains(step.number)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        val added = onToggleStep(step.number)
                        if (added && completed.size + 1 == total) {
                            Toast.makeText(
                                context,
                                "رائع! أتممت خطوات الوضوء كلها +20 ⭐",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDone) Color(0xFFF0F9FF) else Color.White
                ),
                border = BorderStroke(
                    1.dp,
                    if (isDone) SkyBlue.copy(alpha = 0.55f) else WarmBorder
                )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (isDone) SkySoft else Color(0xFFF5F1E8)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = step.emoji, fontSize = 24.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${step.number}. ${step.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFF0C4A6E),
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                contentDescription = null,
                                tint = if (isDone) MintGreen else Color(0xFFBDB6A6),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = step.shortInstruction,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = step.detail,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            InfoChip(
                                text = step.countLabel,
                                backgroundColor = SkySoft,
                                contentColor = Color(0xFF075985)
                            )
                            ListenButton(
                                onClick = { onSpeak("${step.title}. ${step.shortInstruction}") },
                                tint = SkyBlue
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PrayerTab(
    completed: Set<Int>,
    onToggleStep: (Int) -> Boolean,
    onReset: () -> Unit,
    onSpeak: (String) -> Unit
) {
    val total = WorshipData.prayerSteps.size
    val progress = completed.size.toFloat() / total.toFloat()
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 5 Daily Prayers Summary
        item {
            Text(
                text = "الصلوات الخمس وعدد ركعاتها",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF0C4A6E)
            )
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(WorshipData.dailyPrayers) { p ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, SkyBlue.copy(alpha = 0.25f)),
                        shadowElevation = 1.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .width(126.dp)
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = p.emoji, fontSize = 24.sp)
                            Text(
                                text = p.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = SkyBlue
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Surface(
                                shape = CircleShape,
                                color = SkySoft
                            ) {
                                Text(
                                    text = "${p.fardRakat} ركعات",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(0xFF075985),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = p.timeHint,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }

        item {
            ProgressBanner(
                title = "رحلتك في تعلم الصلاة",
                countText = "${completed.size} من $total خطوات",
                progress = progress,
                accentColor = MintGreen,
                onReset = if (completed.isNotEmpty()) onReset else null
            )
        }

        items(WorshipData.prayerSteps, key = { it.number }) { step ->
            val isDone = completed.contains(step.number)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        val added = onToggleStep(step.number)
                        if (added && completed.size + 1 == total) {
                            Toast.makeText(
                                context,
                                "ما شاء الله! تعلّمت خطوات الصلاة كاملة +25 ⭐",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDone) MintSoft.copy(alpha = 0.55f) else Color.White
                ),
                border = BorderStroke(
                    1.dp,
                    if (isDone) MintGreen.copy(alpha = 0.5f) else WarmBorder
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = step.emoji, fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "${step.number}. ${step.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFF0C4A6E)
                            )
                        }
                        Icon(
                            imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                            contentDescription = null,
                            tint = if (isDone) MintGreen else Color(0xFFBDB6A6),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = step.action,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SkySoft.copy(alpha = 0.65f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "ماذا نقول:",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFF075985)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = step.recitation,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    lineHeight = 30.sp
                                ),
                                color = Color(0xFF0C4A6E)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "💡 ${step.meaning}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        ListenButton(
                            onClick = { onSpeak("${step.title}. ${step.recitation}") },
                            tint = SkyBlue
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProgressBanner(
    title: String,
    countText: String,
    progress: Float,
    accentColor: Color,
    onReset: (() -> Unit)?
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        border = BorderStroke(1.dp, WarmBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = title, style = MaterialTheme.typography.titleMedium)
                    Text(text = countText, style = MaterialTheme.typography.bodyMedium)
                }
                if (onReset != null) {
                    OutlinedButton(
                        onClick = onReset,
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("إعادة")
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50)),
                color = accentColor,
                trackColor = accentColor.copy(alpha = 0.16f)
            )
        }
    }
}
