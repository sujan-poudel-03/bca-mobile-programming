package com.example.bca_2080.lab;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bca_2080.R;

public class GridViewLabActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid_view_lab);

        GridView gvTopics = findViewById(R.id.gvTopics);
        TextView tvGridSelected = findViewById(R.id.tvGridSelected);

        String[] items = getResources().getStringArray(R.array.unit6_adapter_items);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );
        gvTopics.setAdapter(adapter);

        gvTopics.setOnItemClickListener((parent, view, position, id) -> {
            String chosen = items[position];
            tvGridSelected.setText("Grid Cell (" + (position + 1) + "): " + chosen);
            Toast.makeText(this, chosen, Toast.LENGTH_SHORT).show();
        });
    }
}
