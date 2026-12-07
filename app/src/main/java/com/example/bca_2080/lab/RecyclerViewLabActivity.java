package com.example.bca_2080.lab;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bca_2080.R;

public class RecyclerViewLabActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view_lab);

        RecyclerView rvTopics = findViewById(R.id.rvTopics);
        TextView tvRecyclerSelected = findViewById(R.id.tvRecyclerSelected);

        String[] items = getResources().getStringArray(R.array.unit6_adapter_items);

        rvTopics.setLayoutManager(new LinearLayoutManager(this));
        TopicAdapter adapter = new TopicAdapter(items, (topic, position) -> {
            tvRecyclerSelected.setText("Recycler Item (" + (position + 1) + "): " + topic);
            Toast.makeText(this, topic, Toast.LENGTH_SHORT).show();
        });
        rvTopics.setAdapter(adapter);
    }
}

//package com.example.bca_2080.lab;
//
//import android.os.Bundle;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.graphics.Insets;
//import androidx.core.view.ViewCompat;
//import androidx.core.view.WindowInsetsCompat;
//
//import com.example.bca_2080.R;
//
//public class RecyclerViewLabActivity extends AppCompatActivity {
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_recycler_view_lab2);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//    }
//}