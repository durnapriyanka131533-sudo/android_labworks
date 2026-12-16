package com.mu.radiogroupexample;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private ImageView flagImage;
    private RadioGroup radioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        flagImage = findViewById(R.id.flagImage);
        radioGroup = findViewById(R.id.radioGroup);

        // Show India's flag when the app starts.
        flagImage.setImageResource(R.drawable.india);
        radioGroup.check(R.id.rb1);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rb1) {
                flagImage.setImageResource(R.drawable.india);
            } else if (checkedId == R.id.rb2) {
                flagImage.setImageResource(R.drawable.australia);
            } else if (checkedId == R.id.rb3) {
                flagImage.setImageResource(R.drawable.fiji);
            }
        });
    }
}
