package com.noor.islamicforkids.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noor.islamicforkids.data.ProgressState
import com.noor.islamicforkids.data.ProphetStory
import com.noor.islamicforkids.data.StoriesData
import com.noor.islamicforkids.ui.components.InfoChip
import com.noor.islamicforkids.ui.components.ListenButton
import com.noor.islamicforkids.ui.components.NoorScreenHeader
import com.noor.islamicforkids.ui.components.StarPill
import com.noor.islamicforkids.ui.theme.AmberSoft
import com.noor.islamicforkids.ui.theme.IvoryBg
import com.noor.islamicforkids.ui.theme.MintGreen
import com.noor.islamicforkids.ui.theme.MintSoft
import com.noor.islamicforkids.ui.theme.PlumPurple
import com.noor.islamicforkids.ui.theme.PlumSoft
import com.noor.islamicforkids.ui.theme.WarmBorder
import com.noor.islamicforkids.util.rememberArabicSpeech

@Composable
fun StoriesScreen(
    state: ProgressState,
    onMarkStoryRead: (String, Int) -> Boolean,
    onBack: () -> Unit
) {
    var activeStory by remember { mutableStateOf<ProphetStory?>(null) }
    val speech = rememberArabicSpeech()

    if (activeStory != null) {
        StoryReaderView(
            story = activeStory!!,
            isRead = state.readStories.contains(activeStory!!.id),
            onMarkRead = { onMarkStoryRead(activeStory!!.id, activeStory!!.stars) },
            onSpeak = { speech.speak(it) },
            onBack = {
                speech.stop()
                activeStory = null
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
            title = "قصص الأنبياء والسيرة",
            subtitle = "حكايات ملهمة وعِبر جميلة",
            emoji = "📚",
            gradientColors = listOf(PlumPurple, Color(0xFF5B21B6)),
            onBack = onBack,
            trailing = { StarPill(stars = state.stars) }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(StoriesData.stories, key = { it.id }) { story ->
                val isRead = state.readStories.contains(story.id)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { activeStory = story },
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isRead) Color(0xFFFAF5FF) else Color.White
                    ),
                    border = BorderStroke(
                        1.dp,
                        if (isRead) PlumPurple.copy(alpha = 0.45f) else WarmBorder
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(PlumSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = story.emoji, fontSize = 30.sp)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = story.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color(0xFF4C1D95),
                                    modifier = Modifier.weight(1f)
                                )
                                if (isRead) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "مقروءة",
                                        tint = MintGreen,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = story.summary,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                InfoChip(
                                    text = story.ageTag,
                                    backgroundColor = PlumSoft,
                                    contentColor = Color(0xFF5B21B6)
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Rounded.Schedule,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text(
                                        text = "${story.durationMinutes} د",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                InfoChip(
                                    text = "+${story.stars} ⭐",
                                    backgroundColor = AmberSoft,
                                    contentColor = Color(0xFF92400E)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StoryReaderView(
    story: ProphetStory,
    isRead: Boolean,
    onMarkRead: () -> Boolean,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit
) {
    var showAnswer by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IvoryBg)
    ) {
        NoorScreenHeader(
            title = story.prophetName,
            subtitle = story.title,
            emoji = story.emoji,
            gradientColors = listOf(PlumPurple, Color(0xFF5B21B6)),
            onBack = onBack,
            trailing = {
                ListenButton(
                    onClick = { onSpeak("${story.title}. " + story.paragraphs.joinToString(" ")) },
                    label = "اسمع",
                    tint = Color.White
                )
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(story.paragraphs) { para ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Text(
                        text = para,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = 18.sp,
                            lineHeight = 33.sp
                        ),
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MintSoft),
                    border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = MintGreen,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "ماذا تعلمنا من القصة؟",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFF166534)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = story.moral,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(0xFF14532D)
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PlumSoft.copy(alpha = 0.7f)),
                    border = BorderStroke(1.dp, PlumPurple.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "🤔 سؤال التفكير",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF4C1D95)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = story.reflectionQuestion,
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = { showAnswer = !showAnswer },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(if (showAnswer) "إخفاء الإجابة" else "اعرض الإجابة")
                        }
                        AnimatedVisibility(visible = showAnswer) {
                            Text(
                                text = "✅ ${story.reflectionAnswer}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(0xFF166534),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 10.dp)
                            )
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        val earned = onMarkRead()
                        if (earned) {
                            Toast.makeText(
                                context,
                                "رائع! أنهيت القصة وربحت +${story.stars} نجوم ⭐",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            Toast.makeText(
                                context,
                                "قرأت هذه القصة من قبل 🌟",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isRead) MintGreen else PlumPurple
                    )
                ) {
                    Text(
                        text = if (isRead) "أنهيت هذه القصة ✅" else "أنهيت القصة! اجمع +${story.stars} ⭐",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }
            }
        }
    }
}
