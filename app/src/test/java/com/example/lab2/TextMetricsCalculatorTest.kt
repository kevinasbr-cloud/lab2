package com.example.lab2

import org.junit.Assert.assertEquals
import org.junit.Test

class TextMetricsCalculatorTest {

    @Test
    fun calculate_emptyInput_returnsZeros() {
        val result = TextMetricsCalculator.calculate("")
        assertEquals(TextMetrics(sentences = 0, words = 0, punctuationMarks = 0, numbers = 0), result)
    }

    @Test
    fun calculate_blankInput_returnsZeros() {
        val result = TextMetricsCalculator.calculate("   \t\n  ")
        assertEquals(TextMetrics(sentences = 0, words = 0, punctuationMarks = 0, numbers = 0), result)
    }

    @Test
    fun calculate_normalText_countsExpectedMetrics() {
        val result = TextMetricsCalculator.calculate("Hello, world! This is a test.")
        assertEquals(TextMetrics(sentences = 2, words = 6, punctuationMarks = 3, numbers = 0), result)
    }

    @Test
    fun calculate_ellipsisMidSentence_countsAsSinglePunctuationAndSplitsSentence() {
        val result = TextMetricsCalculator.calculate("Wait... did you see that?")
        assertEquals(TextMetrics(sentences = 2, words = 5, punctuationMarks = 2, numbers = 0), result)
    }

    @Test
    fun calculate_trailingEllipsis_countsAsSinglePunctuationWithoutExtraSentence() {
        val result = TextMetricsCalculator.calculate("Going home...")
        assertEquals(TextMetrics(sentences = 1, words = 2, punctuationMarks = 1, numbers = 0), result)
    }

    @Test
    fun calculate_decimalAndGroupingNumbers_notSplitOrCountedAsPunctuation() {
        val result = TextMetricsCalculator.calculate("Pi is 3.14 and the total is 1,000.")
        assertEquals(TextMetrics(sentences = 1, words = 6, punctuationMarks = 1, numbers = 2), result)
    }

    @Test
    fun calculate_standaloneFormattedNumbers_countsOneSentenceAndOneNumberEach() {
        assertEquals(
            TextMetrics(sentences = 1, words = 0, punctuationMarks = 0, numbers = 1),
            TextMetricsCalculator.calculate("3.14")
        )
        assertEquals(
            TextMetrics(sentences = 1, words = 0, punctuationMarks = 0, numbers = 1),
            TextMetricsCalculator.calculate("1,000")
        )
    }

    @Test
    fun calculate_punctuationOnly_countsOnlyPunctuation() {
        assertEquals(
            TextMetrics(sentences = 0, words = 0, punctuationMarks = 6, numbers = 0),
            TextMetricsCalculator.calculate("!?,.;:")
        )
        assertEquals(
            TextMetrics(sentences = 0, words = 0, punctuationMarks = 1, numbers = 0),
            TextMetricsCalculator.calculate("...")
        )
    }
}
