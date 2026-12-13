package com.example.bca_2080.lab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bca_2080.R;

public class SqliteLabActivity extends AppCompatActivity {

    private EditText etStudentId, etStudentName, etStudentSemester;
    private TextView tvDbOutput;
    private StudentDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sqlite_lab);

        dbHelper = new StudentDbHelper(this);

        etStudentId = findViewById(R.id.etStudentId);
        etStudentName = findViewById(R.id.etStudentName);
        etStudentSemester = findViewById(R.id.etStudentSemester);
        tvDbOutput = findViewById(R.id.tvDbOutput);

        Button btnInsert = findViewById(R.id.btnDbInsert);
        Button btnView = findViewById(R.id.btnDbView);
        Button btnUpdate = findViewById(R.id.btnDbUpdate);
        Button btnDelete = findViewById(R.id.btnDbDelete);

        // Load existing rows on start
        refreshRecords();

        btnInsert.setOnClickListener(v -> {
            String name = etStudentName.getText().toString().trim();
            String sem = etStudentSemester.getText().toString().trim();
            if (name.isEmpty() || sem.isEmpty()) {
                Toast.makeText(this, "Enter Name and Semester", Toast.LENGTH_SHORT).show();
                return;
            }
            long rowId = dbHelper.insertStudent(name, sem);
            if (rowId != -1) {
                Toast.makeText(this, "Inserted ID: " + rowId, Toast.LENGTH_SHORT).show();
                clearInputs();
                refreshRecords();
            }
        });

        btnView.setOnClickListener(v -> refreshRecords());

        btnUpdate.setOnClickListener(v -> {
            String idText = etStudentId.getText().toString().trim();
            String name = etStudentName.getText().toString().trim();
            String sem = etStudentSemester.getText().toString().trim();
            if (idText.isEmpty() || name.isEmpty() || sem.isEmpty()) {
                Toast.makeText(this, "Enter ID, Name, and Semester", Toast.LENGTH_SHORT).show();
                return;
            }
            int rows = dbHelper.updateStudent(Integer.parseInt(idText), name, sem);
            Toast.makeText(this, rows > 0 ? "Updated!" : "ID not found", Toast.LENGTH_SHORT).show();
            clearInputs();
            refreshRecords();
        });

        btnDelete.setOnClickListener(v -> {
            String idText = etStudentId.getText().toString().trim();
            if (idText.isEmpty()) {
                Toast.makeText(this, "Enter Student ID to delete", Toast.LENGTH_SHORT).show();
                return;
            }
            int rows = dbHelper.deleteStudent(Integer.parseInt(idText));
            Toast.makeText(this, rows > 0 ? "Deleted!" : "ID not found", Toast.LENGTH_SHORT).show();
            clearInputs();
            refreshRecords();
        });
    }

    private void refreshRecords() {
        tvDbOutput.setText(dbHelper.getAllStudents());
    }

    private void clearInputs() {
        etStudentId.setText("");
        etStudentName.setText("");
        etStudentSemester.setText("");
    }
}