package com.example.trippbuddyv10;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class FullImageActivity extends AppCompatActivity
{
    private MediaPlayer mediaPlayer;
    private Uri songUri;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_full_image);

        ImageView fullImageView = findViewById(R.id.fullImageView);
        ImageButton btnPlay = findViewById(R.id.btnPlay);
        ImageButton btnPause = findViewById(R.id.btnPause);

        String imageUriString = getIntent().getStringExtra("image_uri");
        if (imageUriString != null)
        {
            fullImageView.setImageURI(Uri.parse(imageUriString));
        }

        String songUriString = getIntent().getStringExtra("songUri");
        if (songUriString != null)
        {
            songUri = Uri.parse(songUriString);
            mediaPlayer = MediaPlayer.create(this, songUri);
        }

        btnPlay.setOnClickListener(v ->
        {
            if (mediaPlayer != null && !mediaPlayer.isPlaying())
            {
                mediaPlayer.start();
            }
        });

        btnPause.setOnClickListener(v ->
        {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });
    }

    @Override
    protected void onDestroy()
    {
        super.onDestroy();
        if (mediaPlayer != null)
        {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
