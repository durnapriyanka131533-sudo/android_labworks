
package com.example.toastdemo;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    EditText editText;
    Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(v -> {

            String text = editText.getText().toString();

            Toast.makeText(
                MainActivity.this,
                text,
                Toast.LENGTH_SHORT
            ).show();

        });
    }
}
