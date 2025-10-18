package com.example.moodjournal;

public class Entry {
    private int id;
    private String mood;
    private String date;
    private String text;

    // Full constructor
    public Entry(int id, String mood, String date, String text) {
        this.id = id;
        this.mood = mood;
        this.date = date;
        this.text = text;
    }

    // 👇 Add this simple constructor
    public Entry(String mood, String date) {
        this.mood = mood;
        this.date = date;
        this.text = "";
    }

    // Getters
    public int getId() { return id; }
    public String getMood() { return mood; }
    public String getDate() { return date; }
    public String getText() { return text; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setMood(String mood) { this.mood = mood; }
    public void setDate(String date) { this.date = date; }
    public void setText(String text) { this.text = text; }
}
