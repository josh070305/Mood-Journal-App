package com.joshna.moodjournal

// ...existing code...

data class MoodResult(val label: String, val score: Int, val emoji: String)

object MoodAnalyzer {
    private val positive = setOf("happy","joy","great","good","awesome","love","excited","pleased","glad","fantastic","amazing","nice")
    private val negative = setOf("sad","angry","bad","hate","upset","depressed","terrible","awful","miserable","bored","anxious","stressed")

    fun analyze(text: String): MoodResult {
        val words = text.lowercase()
            .replace(Regex("[^a-z0-9\\s]"), " ")
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }

        var score = 0
        for (w in words) {
            when {
                positive.contains(w) -> score += 2
                negative.contains(w) -> score -= 2
                w.length >= 6 && positive.any { w.contains(it) } -> score += 1
                w.length >= 6 && negative.any { w.contains(it) } -> score -= 1
            }
        }

        val label = when {
            score >= 3 -> "Very Positive"
            score in 1..2 -> "Positive"
            score == 0 -> "Neutral"
            score in -2..-1 -> "Negative"
            else -> "Very Negative"
        }

        val emoji = when {
            score >= 3 -> "\uD83D\uDE03" // 😃
            score in 1..2 -> "\uD83D\uDE0A" // 😊
            score == 0 -> "\uD83D\uDE10" // 😐
            score in -2..-1 -> "\uD83D\uDE1E" // 😞
            else -> "\uD83D\uDE22" // 😢
        }

        return MoodResult(label, score, emoji)
    }
}

