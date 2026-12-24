package com.noor.islamicforkids.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ProgressStore(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val _state = MutableStateFlow(loadState())
    val state: StateFlow<ProgressState> = _state.asStateFlow()

    private fun todayKey(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun loadState(): ProgressState {
        return ProgressState(
            stars = prefs.getInt(KEY_STARS, 0),
            ageTier = AgeTier.fromId(prefs.getString(KEY_AGE_TIER, AgeTier.HERO.id)),
            completedAdhkar = prefs.getStringSet(KEY_ADHKAR, emptySet())?.toSet() ?: emptySet(),
            totalTasbihCount = prefs.getInt(KEY_TASBIH_TOTAL, 0),
            completedWuduSteps = prefs.getStringSet(KEY_WUDU, emptySet())
                ?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet(),
            completedPrayerSteps = prefs.getStringSet(KEY_PRAYER, emptySet())
                ?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet(),
            readStories = prefs.getStringSet(KEY_STORIES, emptySet())?.toSet() ?: emptySet(),
            masteredSurahs = prefs.getStringSet(KEY_SURAHS, emptySet())?.toSet() ?: emptySet(),
            learnedLetters = prefs.getStringSet(KEY_LETTERS, emptySet())?.toSet() ?: emptySet(),
            practicedAkhlaq = prefs.getStringSet(KEY_AKHLAQ, emptySet())?.toSet() ?: emptySet(),
            quizBestScore = prefs.getInt(KEY_QUIZ_BEST, 0),
            quizGamesPlayed = prefs.getInt(KEY_QUIZ_GAMES, 0),
            memoryGamesWon = prefs.getInt(KEY_MEMORY_WINS, 0),
            dailyBonusClaimedDay = prefs.getString(KEY_DAILY_BONUS, "") ?: "",
            streakDays = prefs.getInt(KEY_STREAK, 1)
        )
    }

    private fun update(transform: (ProgressState) -> ProgressState) {
        val next = transform(_state.value)
        _state.value = next
        prefs.edit()
            .putInt(KEY_STARS, next.stars)
            .putString(KEY_AGE_TIER, next.ageTier.id)
            .putStringSet(KEY_ADHKAR, next.completedAdhkar)
            .putInt(KEY_TASBIH_TOTAL, next.totalTasbihCount)
            .putStringSet(KEY_WUDU, next.completedWuduSteps.map { it.toString() }.toSet())
            .putStringSet(KEY_PRAYER, next.completedPrayerSteps.map { it.toString() }.toSet())
            .putStringSet(KEY_STORIES, next.readStories)
            .putStringSet(KEY_SURAHS, next.masteredSurahs)
            .putStringSet(KEY_LETTERS, next.learnedLetters)
            .putStringSet(KEY_AKHLAQ, next.practicedAkhlaq)
            .putInt(KEY_QUIZ_BEST, next.quizBestScore)
            .putInt(KEY_QUIZ_GAMES, next.quizGamesPlayed)
            .putInt(KEY_MEMORY_WINS, next.memoryGamesWon)
            .putString(KEY_DAILY_BONUS, next.dailyBonusClaimedDay)
            .putInt(KEY_STREAK, next.streakDays)
            .apply()
    }

    fun setAgeTier(tier: AgeTier) {
        update { it.copy(ageTier = tier) }
    }

    fun addStars(amount: Int) {
        if (amount <= 0) return
        update { it.copy(stars = it.stars + amount) }
    }

    fun isDailyBonusAvailable(): Boolean = _state.value.dailyBonusClaimedDay != todayKey()

    fun claimDailyBonus(): Boolean {
        val today = todayKey()
        if (_state.value.dailyBonusClaimedDay == today) return false
        update { current ->
            val newStreak = if (current.dailyBonusClaimedDay.isNotEmpty()) current.streakDays + 1 else 1
            current.copy(
                stars = current.stars + 10,
                dailyBonusClaimedDay = today,
                streakDays = newStreak
            )
        }
        return true
    }

    fun markDhikrDone(id: String, stars: Int): Boolean {
        if (_state.value.completedAdhkar.contains(id)) return false
        update {
            it.copy(
                completedAdhkar = it.completedAdhkar + id,
                stars = it.stars + stars
            )
        }
        return true
    }

    fun incrementTasbih() {
        val newTotal = _state.value.totalTasbihCount + 1
        val bonus = if (newTotal % 33 == 0) 10 else 0
        update {
            it.copy(
                totalTasbihCount = newTotal,
                stars = it.stars + bonus
            )
        }
    }

    fun toggleWuduStep(stepNumber: Int): Boolean {
        val alreadyDone = _state.value.completedWuduSteps.contains(stepNumber)
        update { current ->
            if (alreadyDone) {
                current.copy(completedWuduSteps = current.completedWuduSteps - stepNumber)
            } else {
                val added = current.completedWuduSteps + stepNumber
                val bonus = if (added.size == WorshipData.wuduSteps.size) 20 else 3
                current.copy(
                    completedWuduSteps = added,
                    stars = current.stars + bonus
                )
            }
        }
        return !alreadyDone
    }

    fun resetWuduSteps() {
        update { it.copy(completedWuduSteps = emptySet()) }
    }

    fun togglePrayerStep(stepNumber: Int): Boolean {
        val alreadyDone = _state.value.completedPrayerSteps.contains(stepNumber)
        update { current ->
            if (alreadyDone) {
                current.copy(completedPrayerSteps = current.completedPrayerSteps - stepNumber)
            } else {
                val added = current.completedPrayerSteps + stepNumber
                val bonus = if (added.size == WorshipData.prayerSteps.size) 25 else 3
                current.copy(
                    completedPrayerSteps = added,
                    stars = current.stars + bonus
                )
            }
        }
        return !alreadyDone
    }

    fun resetPrayerSteps() {
        update { it.copy(completedPrayerSteps = emptySet()) }
    }

    fun markStoryRead(id: String, stars: Int): Boolean {
        if (_state.value.readStories.contains(id)) return false
        update {
            it.copy(
                readStories = it.readStories + id,
                stars = it.stars + stars
            )
        }
        return true
    }

    fun markSurahMastered(id: String, stars: Int): Boolean {
        if (_state.value.masteredSurahs.contains(id)) return false
        update {
            it.copy(
                masteredSurahs = it.masteredSurahs + id,
                stars = it.stars + stars
            )
        }
        return true
    }

    fun markLetterLearned(letter: String): Boolean {
        if (_state.value.learnedLetters.contains(letter)) return false
        update {
            it.copy(
                learnedLetters = it.learnedLetters + letter,
                stars = it.stars + 3
            )
        }
        return true
    }

    fun toggleAkhlaq(id: String, stars: Int): Boolean {
        val done = _state.value.practicedAkhlaq.contains(id)
        update {
            if (done) {
                it.copy(practicedAkhlaq = it.practicedAkhlaq - id)
            } else {
                it.copy(
                    practicedAkhlaq = it.practicedAkhlaq + id,
                    stars = it.stars + stars
                )
            }
        }
        return !done
    }

    fun recordQuizResult(score: Int, earnedStars: Int) {
        update {
            it.copy(
                stars = it.stars + earnedStars,
                quizBestScore = maxOf(it.quizBestScore, score),
                quizGamesPlayed = it.quizGamesPlayed + 1
            )
        }
    }

    fun recordMemoryGameWin() {
        update {
            it.copy(
                stars = it.stars + 15,
                memoryGamesWon = it.memoryGamesWon + 1
            )
        }
    }

    fun resetAllProgress() {
        prefs.edit().clear().apply()
        _state.value = ProgressState()
    }

    companion object {
        private const val PREFS_NAME = "noor_kids_progress"
        private const val KEY_STARS = "stars"
        private const val KEY_AGE_TIER = "age_tier"
        private const val KEY_ADHKAR = "adhkar"
        private const val KEY_TASBIH_TOTAL = "tasbih_total"
        private const val KEY_WUDU = "wudu"
        private const val KEY_PRAYER = "prayer"
        private const val KEY_STORIES = "stories"
        private const val KEY_SURAHS = "surahs"
        private const val KEY_LETTERS = "letters"
        private const val KEY_AKHLAQ = "akhlaq"
        private const val KEY_QUIZ_BEST = "quiz_best"
        private const val KEY_QUIZ_GAMES = "quiz_games"
        private const val KEY_MEMORY_WINS = "memory_wins"
        private const val KEY_DAILY_BONUS = "daily_bonus"
        private const val KEY_STREAK = "streak"
    }
}
