package com.noor.islamicforkids.data

enum class AgeTier(
    val id: String,
    val label: String,
    val ageRange: String,
    val description: String,
    val emoji: String
) {
    LITTLE(
        id = "little",
        label = "براعم",
        ageRange = "3-6 سنوات",
        description = "بسيط ومبهج مع أدعية قصيرة وحروف",
        emoji = "🌱"
    ),
    HERO(
        id = "hero",
        label = "أبطال",
        ageRange = "7-10 سنوات",
        description = "تفاعلي مع الوضوء والصلاة والقصص",
        emoji = "⭐"
    ),
    YOUTH(
        id = "youth",
        label = "فتيان",
        ageRange = "11-15 سنة",
        description = "تدبر أعمق ومسابقات وتحديات متقدمة",
        emoji = "🌙"
    );

    companion object {
        fun fromId(id: String?): AgeTier = entries.firstOrNull { it.id == id } ?: HERO
    }
}

enum class AdhkarCategory(val title: String, val emoji: String) {
    MORNING("أذكار الصباح", "☀️"),
    EVENING("أذكار المساء", "🌙"),
    SLEEP("قبل النوم", "😴"),
    DAILY("حياتنا اليومية", "🏡"),
    PRAYER("بعد الصلاة", "🕌")
}

data class DhikrItem(
    val id: String,
    val category: AdhkarCategory,
    val title: String,
    val arabicText: String,
    val meaning: String,
    val repeatCount: Int,
    val rewardNote: String,
    val stars: Int = 5
)

data class TasbihPreset(
    val id: String,
    val phrase: String,
    val meaning: String,
    val defaultTarget: Int
)

data class WuduStep(
    val number: Int,
    val title: String,
    val shortInstruction: String,
    val detail: String,
    val countLabel: String,
    val emoji: String
)

data class PrayerStep(
    val number: Int,
    val title: String,
    val action: String,
    val recitation: String,
    val meaning: String,
    val emoji: String
)

data class DailyPrayerInfo(
    val name: String,
    val timeHint: String,
    val fardRakat: Int,
    val sunnahHint: String,
    val emoji: String
)

data class ProphetStory(
    val id: String,
    val title: String,
    val prophetName: String,
    val ageTag: String,
    val durationMinutes: Int,
    val emoji: String,
    val summary: String,
    val paragraphs: List<String>,
    val moral: String,
    val reflectionQuestion: String,
    val reflectionAnswer: String,
    val stars: Int = 15
)

data class SurahAyah(
    val number: Int,
    val text: String
)

data class SurahVocab(
    val word: String,
    val meaning: String
)

data class SurahItem(
    val id: String,
    val number: Int,
    val name: String,
    val revelationType: String,
    val ayahCount: Int,
    val showBismillah: Boolean = true,
    val ayahs: List<SurahAyah>,
    val simpleTafsir: String,
    val youthReflection: String,
    val vocab: List<SurahVocab>,
    val stars: Int = 20
)

data class ArabicLetter(
    val letter: String,
    val name: String,
    val fatha: String,
    val damma: String,
    val kasra: String,
    val exampleWord: String,
    val exampleEmoji: String,
    val islamicFact: String
)

data class AkhlaqItem(
    val id: String,
    val title: String,
    val description: String,
    val reference: String,
    val todayAction: String,
    val emoji: String,
    val stars: Int = 10
)

data class QuizQuestion(
    val id: String,
    val category: String,
    val tier: AgeTier,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class MatchPair(
    val id: String,
    val left: String,
    val right: String
)

data class BadgeItem(
    val id: String,
    val title: String,
    val description: String,
    val emoji: String,
    val requiredText: String,
    val isUnlocked: (ProgressState) -> Boolean
)

data class ProgressState(
    val stars: Int = 0,
    val ageTier: AgeTier = AgeTier.HERO,
    val completedAdhkar: Set<String> = emptySet(),
    val totalTasbihCount: Int = 0,
    val completedWuduSteps: Set<Int> = emptySet(),
    val completedPrayerSteps: Set<Int> = emptySet(),
    val readStories: Set<String> = emptySet(),
    val masteredSurahs: Set<String> = emptySet(),
    val learnedLetters: Set<String> = emptySet(),
    val practicedAkhlaq: Set<String> = emptySet(),
    val quizBestScore: Int = 0,
    val quizGamesPlayed: Int = 0,
    val memoryGamesWon: Int = 0,
    val dailyBonusClaimedDay: String = "",
    val streakDays: Int = 1
) {
    val level: Int get() = (stars / 50) + 1
    val starsInCurrentLevel: Int get() = stars % 50
    val levelTitle: String
        get() = when {
            level < 3 -> "نور صغير"
            level < 6 -> "مستكشف مبدع"
            level < 10 -> "بطل الإسلام"
            else -> "فارس المعرفة"
        }
}
