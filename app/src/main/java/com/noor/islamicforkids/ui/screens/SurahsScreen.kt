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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noor.islamicforkids.data.AgeTier
import com.noor.islamicforkids.data.ProgressState
import com.noor.islamicforkids.data.SurahItem
import com.noor.islamicforkids.data.SurahsData
import com.noor.islamicforkids.ui.components.InfoChip
import com.noor.islamicforkids.ui.components.ListenButton
import com.noor.islamicforkids.ui.components.NoorScreenHeader
import com.noor.islamicforkids.ui.components.StarPill
import com.noor.islamicforkids.ui.theme.AmberSoft
import com.noor.islamicforkids.ui.theme.EmeraldDark
import com.noor.islamicforkids.ui.theme.EmeraldSoft
import com.noor.islamicforkids.ui.theme.IvoryBg
import com.noor.islamicforkids.ui.theme.MintGreen
import com.noor.islamicforkids.ui.theme.MintSoft
import com.noor.islamicforkids.ui.theme.WarmBorder
import com.noor.islamicforkids.util.rememberArabicSpeech

@Composable
fun SurahsScreen(
    state: ProgressState,
    onMarkSurahMastered: (String, Int) -> Boolean,
    onBack: (() -> Unit)? = null
) {
    var activeSurah by remember { mutableStateOf<SurahItem?>(null) }
    val speech = rememberArabicSpeech()

    if (activeSurah != null) {
        SurahDetailView(
            surah = activeSurah!!,
            ageTier = state.ageTier,
            isMastered = state.masteredSurahs.contains(activeSurah!!.id),
            onMarkMastered = { onMarkSurahMastered(activeSurah!!.id, activeSurah!!.stars) },
            onSpeak = { speech.speak(it) },
            onBack = {
                speech.stop()
                activeSurah = null
            }
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IvoryBg)
    ) {
        NoorScreenHeader(
            title = "القرآن • جزء عمّ",
            subtitle = "سور قصيرة وتفسير مبسط للأطفال والفتيان",
            emoji = "📖",
            gradientColors = listOf(MintGreen, Color(0xFF15803D)),
            onBack = onBack,
            trailing = { StarPill(stars = state.stars) }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(SurahsData.surahs, key = { it.id }) { surah ->
                val isMastered = state.masteredSurahs.contains(surah.id)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { activeSurah = surah },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isMastered) MintSoft.copy(alpha = 0.45f) else Color.White
                    ),
                    border = BorderStroke(
                        1.dp,
                        if (isMastered) MintGreen.copy(alpha = 0.5f) else WarmBorder
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(MintSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${surah.number}",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFF166534)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = surah.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color(0xFF14532D)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                InfoChip(
                                    text = surah.revelationType,
                                    backgroundColor = EmeraldSoft,
                                    contentColor = EmeraldDark
                                )
                                InfoChip(
                                    text = "${surah.ayahCount} آيات",
                                    backgroundColor = Color(0xFFF3EDE0),
                                    contentColor = Color(0xFF4B5563)
                                )
                                InfoChip(
                                    text = if (isMastered) "مُتقنة" else "+${surah.stars} ⭐",
                                    backgroundColor = if (isMastered) MintSoft else AmberSoft,
                                    contentColor = if (isMastered) Color(0xFF166534) else Color(0xFF92400E)
                                )
                            }
                        }
                        if (isMastered) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "متقنة",
                                tint = MintGreen,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SurahDetailView(
    surah: SurahItem,
    ageTier: AgeTier,
    isMastered: Boolean,
    onMarkMastered: () -> Boolean,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IvoryBg)
    ) {
        NoorScreenHeader(
            title = surah.name,
            subtitle = "${surah.revelationType} • ${surah.ayahCount} آيات",
            emoji = "📖",
            gradientColors = listOf(MintGreen, Color(0xFF15803D)),
            onBack = onBack,
            trailing = {
                ListenButton(
                    onClick = {
                        val fullText = buildString {
                            if (surah.showBismillah) append("بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ. ")
                            surah.ayahs.forEach { append("${it.text}. ") }
                        }
                        onSpeak(fullText)
                    },
                    label = "اسمع",
                    tint = Color.White
                )
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Mushaf Card
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDF7)),
                    border = BorderStroke(2.dp, Color(0xFFD6CBAE)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (surah.showBismillah) {
                            Text(
                                text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF166534),
                                textAlign = TextAlign.Center
                            )
                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 12.dp),
                                color = Color(0xFFE7DFCF)
                            )
                        }

                        surah.ayahs.forEach { ayah ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "${ayah.text} ﴿${ayah.number}﴾",
                                    fontSize = 23.sp,
                                    lineHeight = 42.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF1F2937),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            // Simple Tafsir
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MintSoft.copy(alpha = 0.7f)),
                    border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.AutoStories,
                                contentDescription = null,
                                tint = Color(0xFF166534)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "تفسير مبسط",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFF166534)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = surah.simpleTafsir,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            // Extra Reflection for older kids / youth (always accessible, highlighted for 11-15)
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (ageTier == AgeTier.YOUTH) AmberSoft else Color.White
                    ),
                    border = BorderStroke(
                        1.dp,
                        if (ageTier == AgeTier.YOUTH) Color(0xFFF59E0B).copy(alpha = 0.5f) else WarmBorder
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (ageTier == AgeTier.YOUTH) "🌙 تدبر للفتيان (11-15 سنة)" else "💡 فكرة للتدبر",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF92400E)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = surah.youthReflection,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            // Vocabulary
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "معاني الكلمات",
                            style = MaterialTheme.typography.titleMedium,
                            color = EmeraldDark
                        )
                        surah.vocab.forEach { v ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = EmeraldSoft
                                ) {
                                    Text(
                                        text = v.word,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = EmeraldDark,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = v.meaning,
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // Mastered Button
            item {
                Button(
                    onClick = {
                        val earned = onMarkMastered()
                        if (earned) {
                            Toast.makeText(
                                context,
                                "بارك الله فيك! أتقنت ${surah.name} +${surah.stars} ⭐",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            Toast.makeText(
                                context,
                                "أنت تحفظ هذه السورة بالفعل 🌟",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MintGreen)
                ) {
                    Text(
                        text = if (isMastered) "مُتقنة ومحفوظة ✅" else "أتقنت السورة! اجمع +${surah.stars} ⭐",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }
            }
        }
    }
}
