package com.example.moodjournal;

// Simple rule-based AI that detects mood from text
public class MoodAnalyzer {

    public static String analyze(String text) {
        text = text.toLowerCase();

        if (text.contains("happy") || text.contains("great") || text.contains("joy") || text.contains("excited"))
            return "Happy 😊";
        else if (text.contains("sad") || text.contains("upset") || text.contains("depressed") || text.contains("cry"))
            return "Sad 😢";
        else if (text.contains("angry") || text.contains("mad") || text.contains("furious"))
            return "Angry 😠";
        else if (text.contains("tired") || text.contains("lazy") || text.contains("sleepy"))
            return "Tired 😴";
        else
            return "Neutral 😐";
    }
}

