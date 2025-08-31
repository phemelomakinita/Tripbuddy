package com.example.trippbuddyv10;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity6 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Themes.applyTheme(this);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main6);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnSettings = findViewById(R.id.btnSettings);
        btnSettings.setOnClickListener( v ->
        {
            Intent intent = new Intent(MainActivity6.this, SettingsActivity.class);
            startActivity(intent);
        });
        Button btnTrips = findViewById(R.id.btnTrips);
        btnTrips.setOnClickListener(v ->
        {
            Intent intent = new Intent(MainActivity6.this, TripsActivity.class);
            startActivity(intent);

        });
    }
}

