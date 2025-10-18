package com.example.moodjournal.model;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;

public class Entry implements Serializable {
    private String text;
    private String mood;
    private long timestamp;

    public Entry() {
        // ...existing code...
    }

    // constructor used by AddEntryActivity (accepts long)
    public Entry(String text, String mood, long timestamp) {
        this.text = text;
        this.mood = mood;
        this.timestamp = timestamp;
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    @Override
    public String toString() {
        String date = DateFormat.getDateTimeInstance().format(new Date(timestamp));
        return mood + " — " + date + "\n" + text;
    }
}
