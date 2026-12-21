package com.example.bca_2080.projects;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bca_2080.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class home extends AppCompatActivity {

    private Button btnAuthAction;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mAuth = FirebaseAuth.getInstance();
        btnAuthAction = findViewById(R.id.btnAuthAction);
    }

    @Override
    protected void onResume() {
        super.onResume();
        FirebaseUser currentUser = mAuth.getCurrentUser();

        if (currentUser != null) {
            btnAuthAction.setText("Sign Out");
            btnAuthAction.setOnClickListener(v -> {
                mAuth.signOut();
                Toast.makeText(home.this, "Signed out successfully", Toast.LENGTH_SHORT).show();
                recreate();
            });
        } else {
            btnAuthAction.setText("Login / Sign Up");
            btnAuthAction.setOnClickListener(v -> {
                Intent intent = new Intent(home.this, login.class);
                startActivity(intent);
            });
        }
    }
}
