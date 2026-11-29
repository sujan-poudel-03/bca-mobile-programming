package com.example.bca_2080.lifecycle;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bca_2080.R;

public class ActivityLifecycle extends AppCompatActivity {

    private final Handler lifecycleHandler = new Handler(Looper.getMainLooper());

    private void showToastAfterDelay(String message) {
        lifecycleHandler.postDelayed(() ->
                        Toast.makeText(ActivityLifecycle.this, message, Toast.LENGTH_SHORT).show(),
                2000);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lifecycle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toast.makeText(this, "onCreate() starting...", Toast.LENGTH_SHORT).show();
        showToastAfterDelay("onCreate() called (after 2s)");
        Toast.makeText(this, "onCreate() finished", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStart() {
        super.onStart();
        Toast.makeText(this, "onStart() starting...", Toast.LENGTH_SHORT).show();
        showToastAfterDelay("onStart() called (after 2s)");
        Toast.makeText(this, "onStart() finished", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(this, "onResume() starting...", Toast.LENGTH_SHORT).show();
        showToastAfterDelay("onResume() called (after 2s)");
        Toast.makeText(this, "onResume() finished", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(this, "onPause() starting...", Toast.LENGTH_SHORT).show();
        showToastAfterDelay("onPause() called (after 2s)");
        Toast.makeText(this, "onPause() finished", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(this, "onStop() starting...", Toast.LENGTH_SHORT).show();
        showToastAfterDelay("onStop() called (after 2s)");
        Toast.makeText(this, "onStop() finished", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(this, "onRestart() starting...", Toast.LENGTH_SHORT).show();
        showToastAfterDelay("onRestart() called (after 2s)");
        Toast.makeText(this, "onRestart() finished", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "onDestroy() starting...", Toast.LENGTH_SHORT).show();
        showToastAfterDelay("onDestroy() called (after 2s)");
        Toast.makeText(this, "onDestroy() finished", Toast.LENGTH_SHORT).show();
    }
}