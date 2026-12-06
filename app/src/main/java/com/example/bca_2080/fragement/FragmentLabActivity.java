package com.example.bca_2080.fragement;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;


import com.example.bca_2080.R;

public class FragmentLabActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fragment_lab);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Start

        Button btnLoadFirst = findViewById(R.id.btnLoadFirst);
        Button btnLoadSecond = findViewById(R.id.btnLoadSecond);

        if (savedInstanceState == null) {
            loadFragment(new FirstFragement(), false);
        }

        btnLoadFirst.setOnClickListener(v -> loadFragment(new FirstFragement(), true));
        btnLoadSecond.setOnClickListener(v -> loadFragment(new SecondFragement(), true));
    }

    private void loadFragment(Fragment fragment, boolean addToBackStack) {
        FragmentManager fm = getSupportFragmentManager();
        var transaction = fm.beginTransaction()
                .replace(R.id.fragmentContainer, fragment);

        if (addToBackStack) {
            transaction.addToBackStack(null);
        }

        transaction.commit();
    }
}