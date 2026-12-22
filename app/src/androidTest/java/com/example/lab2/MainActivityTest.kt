package com.example.lab2

import android.content.Context
import androidx.test.espresso.Espresso.onData
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.hamcrest.CoreMatchers.anything
import org.hamcrest.CoreMatchers.not
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun enteringTextAndTappingCount_updatesResultsView() {
        val sampleText = "Hello, world! Today is 2026."
        val expectedResults = context.getString(R.string.results_format, 2, 4, 3, 1)

        onView(withId(R.id.editTextInput))
            .perform(replaceText(sampleText), closeSoftKeyboard())
        onView(withId(R.id.buttonCount))
            .perform(click())

        onView(withId(R.id.textViewResults))
            .check(matches(withText(expectedResults)))
        onView(withId(R.id.textViewHistoryEmpty))
            .check(matches(not(isDisplayed())))
    }

    @Test
    fun emptyOrBlankInput_keepsPlaceholderAndEmptyHistoryVisible() {
        val placeholder = context.getString(R.string.results_placeholder)

        // Empty input
        onView(withId(R.id.buttonCount))
            .perform(click())

        onView(withId(R.id.textViewResults))
            .check(matches(withText(placeholder)))
        onView(withId(R.id.textViewHistoryEmpty))
            .check(matches(isDisplayed()))

        // Whitespace-only (blank) input
        onView(withId(R.id.editTextInput))
            .perform(replaceText("   \n\t  "), closeSoftKeyboard())
        onView(withId(R.id.buttonCount))
            .perform(click())

        onView(withId(R.id.textViewResults))
            .check(matches(withText(placeholder)))
        onView(withId(R.id.textViewHistoryEmpty))
            .check(matches(isDisplayed()))
    }

    @Test
    fun tappingGenerateTest_populatesInputFromSampleSentences() {
        val samples = context.resources.getStringArray(R.array.sample_sentences)
        assertTrue("R.array.sample_sentences must not be empty", samples.isNotEmpty())

        onView(withId(R.id.buttonGenerateTest))
            .perform(click())
        onView(withId(R.id.editTextInput))
            .check(matches(withText(samples[0])))

        if (samples.size > 1) {
            onView(withId(R.id.buttonGenerateTest))
                .perform(click())
            onView(withId(R.id.editTextInput))
                .check(matches(withText(samples[1])))
        }
    }

    @Test
    fun countingMultipleEntries_updatesHistoryWithNewestFirst() {
        val firstInput = "Good morning"
        val firstEntry = context.getString(R.string.history_entry_format, firstInput, 1, 2, 0, 0)

        val secondInput = "Hello, world! 2026."
        val secondEntry = context.getString(R.string.history_entry_format, secondInput, 2, 2, 3, 1)

        onView(withId(R.id.editTextInput))
            .perform(replaceText(firstInput), closeSoftKeyboard())
        onView(withId(R.id.buttonCount))
            .perform(click())

        onView(withId(R.id.editTextInput))
            .perform(replaceText(secondInput), closeSoftKeyboard())
        onView(withId(R.id.buttonCount))
            .perform(click())

        onView(withId(R.id.textViewHistoryEmpty))
            .check(matches(not(isDisplayed())))

        onData(anything())
            .inAdapterView(withId(R.id.listViewHistory))
            .atPosition(0)
            .check(matches(withText(secondEntry)))

        onData(anything())
            .inAdapterView(withId(R.id.listViewHistory))
            .atPosition(1)
            .check(matches(withText(firstEntry)))
    }

    @Test
    fun blankInputAfterValidCount_preservesPreviousResultsAndHistory() {
        val validInput = "Good morning"
        val expectedResults = context.getString(R.string.results_format, 1, 2, 0, 0)
        val expectedEntry = context.getString(R.string.history_entry_format, validInput, 1, 2, 0, 0)

        onView(withId(R.id.editTextInput))
            .perform(replaceText(validInput), closeSoftKeyboard())
        onView(withId(R.id.buttonCount))
            .perform(click())

        onView(withId(R.id.editTextInput))
            .perform(replaceText("   "), closeSoftKeyboard())
        onView(withId(R.id.buttonCount))
            .perform(click())

        onView(withId(R.id.textViewResults))
            .check(matches(withText(expectedResults)))
        onData(anything())
            .inAdapterView(withId(R.id.listViewHistory))
            .atPosition(0)
            .check(matches(withText(expectedEntry)))
    }
}
