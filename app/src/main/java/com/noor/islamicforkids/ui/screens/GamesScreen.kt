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
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.LaunchedEffect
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
import com.noor.islamicforkids.data.AgeTier
import com.noor.islamicforkids.data.ProgressState
import com.noor.islamicforkids.data.QuizData
import com.noor.islamicforkids.ui.components.AgeTierSelector
import com.noor.islamicforkids.ui.components.InfoChip
import com.noor.islamicforkids.ui.components.NoorScreenHeader
import com.noor.islamicforkids.ui.components.StarPill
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
import com.noor.islamicforkids.ui.theme.RoseCoral
import com.noor.islamicforkids.ui.theme.RoseSoft
import com.noor.islamicforkids.ui.theme.WarmBorder
import kotlinx.coroutines.delay

@Composable
fun GamesScreen(
    state: ProgressState,
    onQuizFinished: (score: Int, earnedStars: Int) -> Unit,
    onMemoryGameWon: () -> Unit,
    onBack: (() -> Unit)? = null
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IvoryBg)
    ) {
        NoorScreenHeader(
            title = "الألعاب والمسابقات",
            subtitle = "العب وتعلّم واجمع النجوم!",
            emoji = "🎮",
            gradientColors = listOf(OrangeWarm, Color(0xFFC2410C)),
            onBack = onBack,
            trailing = { StarPill(stars = state.stars) }
        )

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            contentColor = OrangeWarm,
            indicator = { positions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(positions[selectedTab]),
                    color = OrangeWarm
                )
            }
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("المسابقة الإسلامية", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("تطابق البطاقات", fontWeight = FontWeight.Bold) }
            )
        }

        if (selectedTab == 0) {
            IslamicQuizTab(
                defaultTier = state.ageTier,
                bestScore = state.quizBestScore,
                onQuizFinished = onQuizFinished
            )
        } else {
            MemoryMatchTab(
                wins = state.memoryGamesWon,
                onWin = onMemoryGameWon
            )
        }
    }
}

@Composable
private fun IslamicQuizTab(
    defaultTier: AgeTier,
    bestScore: Int,
    onQuizFinished: (score: Int, earnedStars: Int) -> Unit
) {
    var selectedTier by remember { mutableStateOf(defaultTier) }
    var started by remember { mutableStateOf(false) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var finished by remember { mutableStateOf(false) }
    var recorded by remember { mutableStateOf(false) }
    val haptic = LocalHapticFeedback.current

    val quizQuestions = remember(selectedTier, started) {
        QuizData.questions.filter { it.tier == selectedTier }.shuffled().take(6)
    }

    if (!started) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "🏆", fontSize = 54.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "تحدي المعرفة الإسلامية",
                            style = MaterialTheme.typography.headlineMedium,
                            color = OrangeWarm,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "أجب عن 6 أسئلة ممتعة واجمع +5 نجوم لكل إجابة صحيحة!",
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        InfoChip(
                            text = "أفضل نتيجة: $bestScore / 6",
                            backgroundColor = AmberSoft,
                            contentColor = Color(0xFF92400E)
                        )
                    }
                }
            }

            item {
                Text(
                    text = "اختر مستوى الأسئلة:",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                AgeTierSelector(
                    selected = selectedTier,
                    onSelect = { selectedTier = it }
                )
            }

            item {
                Button(
                    onClick = {
                        questionIndex = 0
                        score = 0
                        selectedOption = null
                        finished = false
                        recorded = false
                        started = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OrangeWarm)
                ) {
                    Text(
                        text = "ابدأ المسابقة الآن 🚀",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }
            }
        }
        return
    }

    if (finished) {
        val earnedStars = score * 5 + if (score == quizQuestions.size) 10 else 0
        LaunchedEffect(Unit) {
            if (!recorded) {
                recorded = true
                onQuizFinished(score, earnedStars)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = when {
                    score == quizQuestions.size -> "🎉"
                    score >= 4 -> "🌟"
                    else -> "💪"
                },
                fontSize = 72.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = when {
                    score == quizQuestions.size -> "ممتاز! درجة كاملة!"
                    score >= 4 -> "رائع جدًا يا بطل!"
                    else -> "بداية جميلة، حاول مرة أخرى!"
                },
                style = MaterialTheme.typography.headlineMedium,
                color = EmeraldDark,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "نتيجتك: $score من ${quizQuestions.size}",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(10.dp))
            InfoChip(
                text = "ربحت +$earnedStars نجمة ⭐",
                backgroundColor = AmberSoft,
                contentColor = Color(0xFF92400E)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    questionIndex = 0
                    score = 0
                    selectedOption = null
                    finished = false
                    recorded = false
                    started = false
                },
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OrangeWarm),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("العب جولة جديدة 🔄", style = MaterialTheme.typography.titleMedium)
            }
        }
        return
    }

    val current = quizQuestions[questionIndex]
    val answered = selectedOption != null

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                InfoChip(
                    text = "سؤال ${questionIndex + 1} من ${quizQuestions.size}",
                    backgroundColor = OrangeSoft,
                    contentColor = OrangeWarm
                )
                InfoChip(
                    text = "${current.category} • النقاط: $score",
                    backgroundColor = EmeraldSoft,
                    contentColor = EmeraldDark
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { (questionIndex + 1).toFloat() / quizQuestions.size.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = OrangeWarm,
                trackColor = OrangeSoft
            )
        }

        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, WarmBorder)
            ) {
                Text(
                    text = current.question,
                    style = MaterialTheme.typography.headlineMedium.copy(lineHeight = 36.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp)
                )
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                current.options.forEachIndexed { idx, opt ->
                    val isCorrect = idx == current.correctIndex
                    val isPicked = idx == selectedOption

                    val bgColor = when {
                        !answered -> Color.White
                        isCorrect -> MintSoft
                        isPicked && !isCorrect -> RoseSoft
                        else -> Color.White
                    }
                    val borderColor = when {
                        !answered -> WarmBorder
                        isCorrect -> MintGreen
                        isPicked && !isCorrect -> RoseCoral
                        else -> WarmBorder
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable(enabled = !answered) {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                selectedOption = idx
                                if (idx == current.correctIndex) score++
                            },
                        shape = RoundedCornerShape(18.dp),
                        color = bgColor,
                        border = BorderStroke(if (answered && (isCorrect || isPicked)) 2.dp else 1.dp, borderColor)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f)
                            )
                            if (answered && isCorrect) Text("✅", fontSize = 20.sp)
                            if (answered && isPicked && !isCorrect) Text("❌", fontSize = 20.sp)
                        }
                    }
                }
            }
        }

        item {
            AnimatedVisibility(visible = answered) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (selectedOption == current.correctIndex) MintSoft else AmberSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (selectedOption == current.correctIndex) {
                                "أحسنت! ${current.explanation}"
                            } else {
                                "معلومة جميلة: ${current.explanation}"
                            },
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                    Button(
                        onClick = {
                            if (questionIndex + 1 < quizQuestions.size) {
                                questionIndex++
                                selectedOption = null
                            } else {
                                finished = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                    ) {
                        Text(
                            text = if (questionIndex + 1 < quizQuestions.size) "السؤال التالي" else "اعرض نتيجتي 🏆",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}

private data class MemoryCard(
    val uid: Int,
    val pairId: String,
    val label: String,
    val isMatched: Boolean = false
)

@Composable
private fun MemoryMatchTab(
    wins: Int,
    onWin: () -> Unit
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    fun buildDeck(): List<MemoryCard> {
        var id = 0
        return QuizData.memoryPairs.flatMap { pair ->
            listOf(
                MemoryCard(id++, pair.id, pair.left),
                MemoryCard(id++, pair.id, pair.right)
            )
        }.shuffled()
    }

    var deck by remember { mutableStateOf(buildDeck()) }
    var flippedIndices by remember { mutableStateOf(listOf<Int>()) }
    var moves by remember { mutableIntStateOf(0) }
    var won by remember { mutableStateOf(false) }

    LaunchedEffect(flippedIndices) {
        if (flippedIndices.size == 2) {
            delay(650)
            val first = deck[flippedIndices[0]]
            val second = deck[flippedIndices[1]]
            if (first.pairId == second.pairId) {
                deck = deck.map {
                    if (it.pairId == first.pairId) it.copy(isMatched = true) else it
                }
                if (deck.all { it.isMatched } && !won) {
                    won = true
                    onWin()
                    Toast.makeText(
                        context,
                        "بطل الذاكرة! ربحت +15 نجمة ⭐",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            flippedIndices = emptyList()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "طابق الكلمة بمعناها!",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "الحركات: $moves • الانتصارات: $wins",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            OutlinedButton(
                onClick = {
                    deck = buildDeck()
                    flippedIndices = emptyList()
                    moves = 0
                    won = false
                },
                shape = RoundedCornerShape(12.dp)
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

        if (won) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MintSoft,
                border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "🎉 رائع! طابقت جميع البطاقات في $moves حركة (+15 ⭐)",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFF166534),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(deck) { index, card ->
                val isRevealed = card.isMatched || flippedIndices.contains(index)
                Surface(
                    modifier = Modifier
                        .aspectRatio(0.9f)
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(
                            enabled = !isRevealed && flippedIndices.size < 2
                        ) {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            val next = flippedIndices + index
                            if (next.size == 2) moves++
                            flippedIndices = next
                        },
                    shape = RoundedCornerShape(18.dp),
                    color = when {
                        card.isMatched -> MintSoft
                        isRevealed -> AmberSoft
                        else -> OrangeWarm
                    },
                    border = BorderStroke(
                        width = if (isRevealed) 2.dp else 0.dp,
                        color = if (card.isMatched) MintGreen else AmberGold
                    ),
                    shadowElevation = 2.dp
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.padding(8.dp)
                    ) {
                        if (isRevealed) {
                            Text(
                                text = card.label,
                                style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                                color = if (card.isMatched) Color(0xFF166534) else Color(0xFF78350F),
                                textAlign = TextAlign.Center
                            )
                        } else {
                            Text(
                                text = "🌙",
                                fontSize = 30.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
