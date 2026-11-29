package com.example.bca_2080.lab;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bca_2080.R;

public class StringsLabActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_strings_lab);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvSingleString = findViewById(R.id.tvSingleString);
        TextView tvArrayList = findViewById(R.id.tvArrayList);
        Spinner spnSubjects = findViewById(R.id.spnSubjects);

        String msg = getString(R.string.sample_string_msg);
        tvSingleString.setText("String Resource: " + msg);

        String[] subjects = getResources().getStringArray(R.array.bca_subjects_array);
        StringBuilder sb = new StringBuilder("String Array Items:\n");
        for (int i = 0; i < subjects.length; i++) {
            sb.append(i + 1).append(". ").append(subjects[i]).append("\n");
        }
        tvArrayList.setText(sb.toString().trim());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                subjects
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnSubjects.setAdapter(adapter);

    }


}