
package com.example.studentlistapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView txtStudent;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        txtStudent = findViewById(R.id.txtStudent);
        btnBack = findViewById(R.id.btnBack);

        // Receive student name
        String name = getIntent().getStringExtra("studentName");

        txtStudent.setText("Selected Student: " + name);

        // Back button event
        btnBack.setOnClickListener(v -> {
            finish();
        });
    }
}
