package com.example.contentproviderexample;

import android.app.Activity;
import android.os.Bundle;
import android.content.ContentValues;
import android.database.Cursor;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private EditText nameInput, emailInput;
    private TextView resultText;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 24, 24, 24);

        TextView heading = new TextView(this);
        heading.setText("Student Content Provider");
        heading.setTextSize(24);
        layout.addView(heading);

        nameInput = new EditText(this);
        nameInput.setHint("Enter student name");
        layout.addView(nameInput);

        emailInput = new EditText(this);
        emailInput.setHint("Enter email address");
        emailInput.setInputType(33);
        layout.addView(emailInput);

        addButton(layout, "INSERT STUDENT", v -> insertStudent());
        addButton(layout, "VIEW ALL STUDENTS", v -> displayStudents());
        addButton(layout, "DELETE ALL STUDENTS", v -> deleteAllStudents());

        resultText = new TextView(this);
        resultText.setTextSize(16);
        resultText.setPadding(0, 20, 0, 0);
        layout.addView(resultText);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(layout);
        setContentView(scroll);
    }

    private void addButton(LinearLayout layout, String text,
                           android.view.View.OnClickListener listener) {
        Button button = new Button(this);
        button.setText(text);
        button.setOnClickListener(listener);
        layout.addView(button);
    }

    private void insertStudent() {
        String name = nameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please enter both name and email", Toast.LENGTH_SHORT).show();
            return;
        }
        ContentValues values = new ContentValues();
        values.put(StudentContract.StudentEntry.COLUMN_NAME, name);
        values.put(StudentContract.StudentEntry.COLUMN_EMAIL, email);
        android.net.Uri uri = getContentResolver().insert(StudentContract.CONTENT_URI, values);
        if (uri != null) {
            Toast.makeText(this, "Student inserted successfully", Toast.LENGTH_SHORT).show();
            nameInput.setText("");
            emailInput.setText("");
            displayStudents();
        } else {
            Toast.makeText(this, "Insert failed", Toast.LENGTH_SHORT).show();
        }
    }

    private void displayStudents() {
        Cursor cursor = getContentResolver().query(StudentContract.CONTENT_URI, null,
                null, null, StudentContract.StudentEntry._ID + " DESC");
        StringBuilder output = new StringBuilder("STUDENT RECORDS\n\n");
        if (cursor != null) {
            try {
                int idCol = cursor.getColumnIndexOrThrow(StudentContract.StudentEntry._ID);
                int nameCol = cursor.getColumnIndexOrThrow(StudentContract.StudentEntry.COLUMN_NAME);
                int emailCol = cursor.getColumnIndexOrThrow(StudentContract.StudentEntry.COLUMN_EMAIL);
                while (cursor.moveToNext()) {
                    output.append("ID: ").append(cursor.getInt(idCol)).append("\n")
                            .append("Name: ").append(cursor.getString(nameCol)).append("\n")
                            .append("Email: ").append(cursor.getString(emailCol)).append("\n\n");
                }
            } finally {
                cursor.close();
            }
        }
        if (output.toString().equals("STUDENT RECORDS\n\n"))
            output.append("No student records found.");
        resultText.setText(output.toString());
    }

    private void deleteAllStudents() {
        int deleted = getContentResolver().delete(StudentContract.CONTENT_URI, null, null);
        Toast.makeText(this, deleted + " record(s) deleted", Toast.LENGTH_SHORT).show();
        displayStudents();
    }
}
