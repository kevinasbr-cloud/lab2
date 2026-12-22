package com.example.lab2

data class TextMetrics(
    val sentences: Int,
    val words: Int,
    val punctuationMarks: Int,
    val numbers: Int
)

object TextMetricsCalculator {
    private val sentenceSplitRegex = Regex("(?<!\\d)[.!?]+|[.!?]+(?!\\d)")
    private val wordRegex = Regex("\\p{L}+(?:['’-]\\p{L}+)*")
    private val punctuationRegex = Regex("\\.{2,}|(?!(?<=\\d)[.,](?=\\d))\\p{P}")
    private val numberRegex = Regex("\\b\\d+(?:[.,]\\d+)*\\b")

    fun calculate(text: String): TextMetrics {
        if (text.isBlank()) {
            return TextMetrics(
                sentences = 0,
                words = 0,
                punctuationMarks = 0,
                numbers = 0
            )
        }

        return TextMetrics(
            sentences = countSentences(text),
            words = countWords(text),
            punctuationMarks = countPunctuationMarks(text),
            numbers = countNumbers(text)
        )
    }

    fun countSentences(text: String): Int {
        if (text.isBlank()) return 0
        return text.trim()
            .split(sentenceSplitRegex)
            .count { segment -> segment.any { it.isLetterOrDigit() } }
    }

    fun countWords(text: String): Int {
        if (text.isBlank()) return 0
        return wordRegex.findAll(text).count()
    }

    fun countPunctuationMarks(text: String): Int {
        if (text.isBlank()) return 0
        return punctuationRegex.findAll(text).count()
    }

    fun countNumbers(text: String): Int {
        if (text.isBlank()) return 0
        return numberRegex.findAll(text).count()
    }
}
