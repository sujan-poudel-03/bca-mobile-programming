package com.example.bca_2080.lab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bca_2080.R;
import com.example.bca_2080.fragement.SampleDialogFragment;

public class DialogsLabActivity extends AppCompatActivity {

    private TextView tvDialogStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dialogs_lab);

        Button btnStandardAlert = findViewById(R.id.btnStandardAlert);
        Button btnCustomDialogFragment = findViewById(R.id.btnCustomDialogFragment);
        tvDialogStatus = findViewById(R.id.tvDialogStatus);

        // 1. Standard AlertDialog (Basic Android Dialog)
        btnStandardAlert.setOnClickListener(v -> showStandardAlertDialog());

        // 2. Custom DialogFragment (Recommended Unit 5 topic)
        btnCustomDialogFragment.setOnClickListener(v -> showCustomDialogFragment());
    }

    private void showStandardAlertDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Unit 5 Dialog Alert")
                .setMessage("This is a standard AlertDialog using AlertDialog.Builder.")
                .setPositiveButton("OK", (dialog, which) -> {
                    tvDialogStatus.setText("Status: User clicked OK");
                })
                .setNegativeButton("Cancel", (dialog, which) -> {
                    tvDialogStatus.setText("Status: User clicked Cancel");
                })
                .show();
    }

    private void showCustomDialogFragment() {
        SampleDialogFragment dialogFragment = new SampleDialogFragment();
        dialogFragment.setDialogResultListener(feedback -> {
            String result = "Feedback Received: " + (feedback.isEmpty() ? "No text" : feedback);
            tvDialogStatus.setText("Status: " + result);
            Toast.makeText(DialogsLabActivity.this, result, Toast.LENGTH_SHORT).show();
        });
        dialogFragment.show(getSupportFragmentManager(), "SampleDialogFragment");
    }
}