package com.example.bca_2080.lab;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bca_2080.R;

public class ListViewLabActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view_lab);

        ListView lvTopics = findViewById(R.id.lvTopics);
        TextView tvListSelected = findViewById(R.id.tvListSelected);

        String[] items = getResources().getStringArray(R.array.unit6_adapter_items);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );
        lvTopics.setAdapter(adapter);

        lvTopics.setOnItemClickListener((parent, view, position, id) -> {
            String chosen = items[position];
            tvListSelected.setText("Selected (" + (position + 1) + "): " + chosen);
            Toast.makeText(this, chosen, Toast.LENGTH_SHORT).show();
        });
    }
}
