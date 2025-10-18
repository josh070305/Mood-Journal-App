package com.example.moodjournal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.moodjournal.model.Entry;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private EntryViewModel viewModel;
    private ArrayAdapter<Entry> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);
        Button addButton = findViewById(R.id.addButton);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        listView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(EntryViewModel.class);
        viewModel.getEntries().observe(this, list -> {
            adapter.clear();
            if (list != null) adapter.addAll(list);
            adapter.notifyDataSetChanged();
        });

        addButton.setOnClickListener(v -> startActivity(new Intent(this, AddEntryActivity.class)));
    }
}
