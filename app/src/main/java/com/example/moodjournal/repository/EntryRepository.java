package com.example.moodjournal.repository;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.moodjournal.model.Entry;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class EntryRepository {
    private static final String PREFS = "mood_prefs";
    private static final String KEY = "entries";

    public static List<Entry> load(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String json = sp.getString(KEY, null);
        if (json == null) return new ArrayList<>();
        Type t = new TypeToken<List<Entry>>(){}.getType();
        return new Gson().fromJson(json, t);
    }

    public static void save(Context ctx, List<Entry> list) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String json = new Gson().toJson(list);
        sp.edit().putString(KEY, json).apply();
    }
}
