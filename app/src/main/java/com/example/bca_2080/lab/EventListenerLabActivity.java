package com.example.bca_2080.lab;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bca_2080.R;

public class EventListenerLabActivity extends AppCompatActivity {

    private int clicks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_listener_lab);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnTriggerClick = findViewById(R.id.btnTriggerClick);
        CheckBox cbOption = findViewById(R.id.cbOption);
        Spinner spnEventItems = findViewById(R.id.spnEventItems);
        TextView tvEventStatus = findViewById(R.id.tvEventStatus);

        btnTriggerClick.setOnClickListener(v -> {
            clicks++;
            String text = "Button clicked " + clicks + " time(s)";
            tvEventStatus.setText(text);
            Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
        });

        cbOption.setOnCheckedChangeListener((buttonView, isChecked) ->
                tvEventStatus.setText("CheckBox checked: " + isChecked));

        String[] actions = {"Select Action", "Start Lab", "Submit Code", "Review Output"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                actions
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnEventItems.setAdapter(adapter);

        spnEventItems.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                tvEventStatus.setText("Spinner selected: " + actions[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                tvEventStatus.setText("Spinner: nothing selected");
            }
        });

    }
}