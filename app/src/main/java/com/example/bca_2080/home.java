package com.example.bca_2080;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bca_2080.lifecycle.ActivityLifecycle;

public class home extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvActivityLifecycleNav;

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

        etUsername = findViewById(R.id.username);
        etPassword = findViewById(R.id.password);
        btnLogin = findViewById(R.id.login);
        tvActivityLifecycleNav = findViewById(R.id.activity_lifecycle_nav);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(home.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (username.equals("admin") && password.equals("password123")) {
                    Intent i = new Intent(home.this, WelcomeActivity.class);
                    // i.putExtra("EXTRA_USERNAME", username);
                    startActivity(i);
                } else {
                    Toast.makeText(home.this, "Invalid Username or Password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvActivityLifecycleNav.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(home.this, ActivityLifecycle.class);
                startActivity(intent);
            }
        });
    }
}
