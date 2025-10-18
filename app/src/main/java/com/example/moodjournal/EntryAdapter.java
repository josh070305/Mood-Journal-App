package com.example.moodjournal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.BaseAdapter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class EntryAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Entry> entryList;

    public EntryAdapter(Context context, ArrayList<Entry> entryList) {
        this.context = context;
        this.entryList = entryList;
    }

    @Override
    public int getCount() {
        return entryList.size();
    }

    @Override
    public Object getItem(int position) {
        return entryList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.entry_item, parent, false);
        }

        // Find views by ID (same as in XML)
        TextView entryText = convertView.findViewById(R.id.entryText);
        TextView entryMood = convertView.findViewById(R.id.entryMood);
        TextView entryDate = convertView.findViewById(R.id.entryDate);

        // Get the current entry
        Entry entry = entryList.get(position);

        // Set text values
        entryText.setText(entry.getText());
        entryMood.setText(entry.getMood());

        // Format date (timestamp → readable format)
        String formattedDate = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                .format(new Date(entry.getDate()));
        entryDate.setText(formattedDate);

        return convertView;
    }
}
