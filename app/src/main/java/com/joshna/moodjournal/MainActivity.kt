package com.joshna.moodjournal

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.joshna.moodjournal.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.*

// ...existing code...

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var repo: MoodRepository
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = MoodRepository(this)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, repo.loadHistory().toMutableList())
        binding.historyList.adapter = adapter

        binding.analyzeButton.setOnClickListener {
            val text = binding.inputMood.text.toString().trim()
            if (text.isEmpty()) {
                binding.resultText.text = "Please enter some text."
                return@setOnClickListener
            }

            val res = MoodAnalyzer.analyze(text)
            val time = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
            val entry = "$time — ${res.emoji} ${res.label} (score=${res.score}) — \"$text\""

            repo.saveEntry(entry)
            adapter.insert(entry, 0)
            adapter.notifyDataSetChanged()
            binding.inputMood.text?.clear()

            binding.resultText.text = "${res.emoji} ${res.label} (score ${res.score})"
        }

        binding.clearButton.setOnClickListener {
            repo.clearHistory()
            adapter.clear()
            adapter.notifyDataSetChanged()
        }
    }
}

