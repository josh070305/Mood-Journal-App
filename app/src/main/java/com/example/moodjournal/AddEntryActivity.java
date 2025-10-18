package com.example.moodjournal;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.moodjournal.model.Entry;

public class AddEntryActivity extends AppCompatActivity {
    private EntryViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_entry);

        EditText entryText = findViewById(R.id.entry_input);
        EditText moodText = findViewById(R.id.mood_input);
        Button saveButton = findViewById(R.id.save_button);

        viewModel = new ViewModelProvider(this).get(EntryViewModel.class);

        saveButton.setOnClickListener(v -> {
            String entry = entryText.getText().toString().trim();
            String mood = moodText.getText().toString().trim();
            if (entry.isEmpty() && mood.isEmpty()) {
                finish();
                return;
            }
            viewModel.insert(new Entry(entry, mood, System.currentTimeMillis()));
            finish();
        });
    }
}