
package com.example.studentlistapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    String[] students = {
            "Priya",
            "Rahul",
            "Amit",
            "Sneha",
            "Rohit"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        students
                );

        listView.setAdapter(adapter);

        // Handle student click event
        listView.setOnItemClickListener((parent, view, position, id) -> {

            String selectedStudent = students[position];

            Intent intent = new Intent(
                    MainActivity.this,
                    SecondActivity.class
            );

            intent.putExtra("studentName", selectedStudent);

            startActivity(intent);
        });
    }

    // Create Options Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        menu.add(0, 1, 0, "Home");
        menu.add(0, 2, 1, "About");
        menu.add(0, 3, 2, "Share");
        menu.add(0, 4, 3, "Exit");

        return true;
    }

    // Handle Menu Item Click
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == 1) {

            Toast.makeText(this,
                    "You are on Main Activity",
                    Toast.LENGTH_SHORT).show();

            return true;

        } else if (id == 2) {

            Toast.makeText(this,
                    "Student List Application",
                    Toast.LENGTH_LONG).show();

            return true;

        } else if (id == 3) {

            Intent shareIntent = new Intent(
                    Intent.ACTION_SEND
            );

            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Student List Application - Android Studio"
            );

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Share Application"
            ));

            return true;

        } else if (id == 4) {

            finishAffinity();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
