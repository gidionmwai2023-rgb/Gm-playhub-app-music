package com.gmplayhub;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    VideoView videoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        videoView = findViewById(R.id.videoView);
        Button playBtn = findViewById(R.id.playBtn);
        Button pauseBtn = findViewById(R.id.pauseBtn);

        // mfano wa video (link)
        String videoUrl = "https://www.w3schools.com/html/mov_bbb.mp4";
        Uri uri = Uri.parse(videoUrl);

        videoView.setVideoURI(uri);

        playBtn.setOnClickListener(v -> videoView.start());
        pauseBtn.setOnClickListener(v -> videoView.pause());
    }
}