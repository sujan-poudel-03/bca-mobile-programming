package com.example.bca_2080;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize the TextView where the greeting will show
        TextView tvWelcomeMessage = findViewById(R.id.tvWelcomeMessage);

        // Retrieve the Intent that started this activity
        String username = getIntent().getStringExtra("EXTRA_USERNAME");

        // Display the passed data
        if (username != null) {
            tvWelcomeMessage.setText("Welcome back, " + username + "!");
        } else {
            tvWelcomeMessage.setText("Welcome!");
        }

    }
}