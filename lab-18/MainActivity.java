
package com.example.videoviewexample;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    VideoView videoView;
    Button btnPlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        videoView = findViewById(R.id.videoView);
        btnPlay = findViewById(R.id.btnPlay);

        // Set video path
        Uri videoUri = Uri.parse(
                "android.resource://" +
                getPackageName() + "/" + R.raw.sample
        );

        videoView.setVideoURI(videoUri);

        // Add media controller
        MediaController mediaController =
                new MediaController(this);

        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        // Play button
        btnPlay.setOnClickListener(v -> {
            videoView.start();
        });
    }
}
