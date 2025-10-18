package com.joshna.moodjournal

import android.content.Context
import org.json.JSONArray

// ...existing code...

class MoodRepository(private val context: Context) {
    private val prefs = context.getSharedPreferences("mood_prefs", Context.MODE_PRIVATE)
    private val KEY = "mood_history"

    fun loadHistory(): List<String> {
        val json = prefs.getString(KEY, null) ?: return emptyList()
        return try {
            val arr = JSONArray(json)
            List(arr.length()) { i -> arr.optString(i) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveEntry(entry: String) {
        val list = loadHistory().toMutableList()
        list.add(0, entry) // newest first
        val arr = JSONArray()
        list.take(100).forEach { arr.put(it) } // cap history
        prefs.edit().putString(KEY, arr.toString()).apply()
    }

    fun clearHistory() {
        prefs.edit().remove(KEY).apply()
    }
}

