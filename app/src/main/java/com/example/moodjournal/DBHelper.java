package com.example.moodjournal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

// Handles database operations: saving, reading, deleting journal entries
public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "moodjournal.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_NAME = "entries";
    private static final String COL_ID = "id";
    private static final String COL_TEXT = "text";
    private static final String COL_MOOD = "mood";
    private static final String COL_DATE = "date";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TEXT + " TEXT, " +
                COL_MOOD + " TEXT, " +
                COL_DATE + " TEXT)";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Insert a new entry into the database
    public long addEntry(String text, String mood, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TEXT, text);
        cv.put(COL_MOOD, mood);
        cv.put(COL_DATE, date);
        long result = db.insert(TABLE_NAME, null, cv);
        db.close();
        return result;
    }

    // Fetch all entries from database
    public ArrayList<Entry> getAllEntries() {
        ArrayList<Entry> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY id DESC", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String text = cursor.getString(1);
                String mood = cursor.getString(2);
                String date = cursor.getString(3);
                list.add(new Entry(id, text, mood, date));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }
}
