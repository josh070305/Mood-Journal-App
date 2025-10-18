package com.example.moodjournal;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.example.moodjournal.model.Entry;
import com.example.moodjournal.repository.EntryRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class EntryViewModel extends AndroidViewModel {
    private final MutableLiveData<List<Entry>> entries = new MutableLiveData<>();

    public EntryViewModel(@NonNull Application application) {
        super(application);
        List<Entry> loaded = EntryRepository.load(application);
        entries.setValue(loaded != null ? loaded : new ArrayList<Entry>());
    }

    public MutableLiveData<List<Entry>> getEntries() { return entries; }

    public void insert(final Entry e) {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<Entry> list = entries.getValue();
            if (list == null) list = new ArrayList<>();
            list.add(0, e); // newest first
            EntryRepository.save(getApplication(), list);
            entries.postValue(list);
        });
    }
}
