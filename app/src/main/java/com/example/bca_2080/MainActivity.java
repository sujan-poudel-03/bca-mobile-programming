package com.example.bca_2080;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bca_2080.projects.home;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Open Home page first
        Intent intent = new Intent(MainActivity.this, home.class);
        startActivity(intent);
        finish();
    }
}
