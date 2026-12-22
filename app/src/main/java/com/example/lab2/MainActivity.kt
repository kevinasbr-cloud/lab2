package com.example.lab2

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val historyEntries = mutableListOf<String>()
    private lateinit var historyAdapter: ArrayAdapter<String>
    private lateinit var sampleSentences: Array<String>
    private var sampleIndex = 0
    private var lastResultsText: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editTextInput = findViewById<EditText>(R.id.editTextInput)
        val buttonCount = findViewById<Button>(R.id.buttonCount)
        val buttonGenerateTest = findViewById<Button>(R.id.buttonGenerateTest)
        val textViewResults = findViewById<TextView>(R.id.textViewResults)
        val listViewHistory = findViewById<ListView>(R.id.listViewHistory)
        val textViewHistoryEmpty = findViewById<TextView>(R.id.textViewHistoryEmpty)

        sampleSentences = resources.getStringArray(R.array.sample_sentences)
        if (savedInstanceState != null) {
            savedInstanceState.getStringArrayList(KEY_HISTORY_ENTRIES)?.let { restored ->
                historyEntries.addAll(restored)
            }
            sampleIndex = savedInstanceState.getInt(KEY_SAMPLE_INDEX, 0)
            if (sampleSentences.isNotEmpty()) {
                sampleIndex %= sampleSentences.size
            }
            lastResultsText = savedInstanceState.getString(KEY_RESULTS_TEXT)
            lastResultsText?.let { textViewResults.text = it }
        }

        historyAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, historyEntries)
        listViewHistory.adapter = historyAdapter
        listViewHistory.emptyView = textViewHistoryEmpty

        buttonGenerateTest.setOnClickListener {
            if (sampleSentences.isNotEmpty()) {
                val sample = sampleSentences[sampleIndex]
                sampleIndex = (sampleIndex + 1) % sampleSentences.size
                editTextInput.setText(sample)
                editTextInput.setSelection(sample.length)
            }
        }

        buttonCount.setOnClickListener {
            val rawInput = editTextInput.text.toString()
            if (rawInput.isBlank()) {
                Toast.makeText(this, R.string.error_empty_input, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val metrics = TextMetricsCalculator.calculate(rawInput)
            val formattedResults = getString(
                R.string.results_format,
                metrics.sentences,
                metrics.words,
                metrics.punctuationMarks,
                metrics.numbers
            )
            lastResultsText = formattedResults
            textViewResults.text = formattedResults

            val displayInput = rawInput.trim().replace(Regex("\\s+"), " ")
            val entry = getString(
                R.string.history_entry_format,
                displayInput,
                metrics.sentences,
                metrics.words,
                metrics.punctuationMarks,
                metrics.numbers
            )
            historyEntries.add(0, entry)
            historyAdapter.notifyDataSetChanged()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArrayList(KEY_HISTORY_ENTRIES, ArrayList(historyEntries))
        outState.putInt(KEY_SAMPLE_INDEX, sampleIndex)
        lastResultsText?.let { outState.putString(KEY_RESULTS_TEXT, it) }
    }

    companion object {
        private const val KEY_HISTORY_ENTRIES = "history_entries"
        private const val KEY_RESULTS_TEXT = "results_text"
        private const val KEY_SAMPLE_INDEX = "sample_index"
    }
}
