package com.example.gridview;

import android.os.Bundle;
import android.widget.GridView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    GridView gridView;

    String[] items = {
        "Apple", "Banana", "Mango",
        "Orange", "Grapes", "Pineapple"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridView = findViewById(R.id.gridView);

        MyAdapter adapter = new MyAdapter(this, items);

        gridView.setAdapter(adapter);
    }
}