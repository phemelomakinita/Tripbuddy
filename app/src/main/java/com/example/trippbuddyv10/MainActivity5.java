package com.example.trippbuddyv10;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity5 extends AppCompatActivity {
    Uri addedPicture;
    Uri selectedSong;
    private ArrayList<Uri> pictureList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Themes.applyTheme(this);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnAddPictures = findViewById(R.id.btnAddPictures);
        Button btnChooseSong = findViewById(R.id.btnChooseSong);
        Button btnCreateMemory = findViewById(R.id.btnCreateMemory);

        btnAddPictures.setOnClickListener(v ->
        {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("image/*");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
            startActivityForResult(intent, 1);
        });

        btnChooseSong.setOnClickListener(v ->
        {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("audio/*");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
            startActivityForResult(intent, 2);
        });

        btnCreateMemory.setOnClickListener(v ->
        {
            if (addedPicture != null && selectedSong != null)
            {
                MemoryStore.memoryList.add(new Memory(addedPicture, selectedSong));
                MemoryStore.songMap.put(addedPicture, selectedSong);
                MemoryStore.pictureList.add(addedPicture);
                Toast.makeText(MainActivity5.this, "Memory saved with picture and a song (View Gallery)", Toast.LENGTH_LONG).show();
            }
            else
            {
                Toast.makeText(MainActivity5.this, "Please select both a picture and a song", Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null)
        {
            if (requestCode == 1)
            {
                addedPicture = data.getData();
                if (addedPicture != null)
                {
                    getContentResolver().takePersistableUriPermission(addedPicture, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    Toast.makeText(this, "Picture added (" + MemoryStore.pictureList.size() + " total)", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(MainActivity5.this, MainActivity3.class));
                }
            }
            else if (requestCode == 2)
            {
                selectedSong = data.getData();
                if (selectedSong != null)
                {
                    getContentResolver().takePersistableUriPermission(selectedSong, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    Toast.makeText(this, "Song selected", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
}
