package com.example.trippbuddyv10;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TripsActivity extends AppCompatActivity {

    SharedPreferences sharedPreferences;
    final String PREFS_NAME = "TripPrefs";
    final String KEY_TRIPS = "SavedTrips";
    final String KEY_TRIP_COUNT = "TripCount";
    TextView tvTrips;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Themes.applyTheme(this);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trips);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvTrips = findViewById(R.id.tvTrips);
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        String savedTrips = sharedPreferences.getString(KEY_TRIPS, "No trips saved yet.");
        int tripCount = sharedPreferences.getInt(KEY_TRIP_COUNT, 0);

        String loyaltyMessage = "";

        if(tripCount >= 3)
        {
            loyaltyMessage = "\n Congrats! You have made " + tripCount + " trips! You qualify for a 10% loyalty discount on future trips!";
        }
        else
        {
            loyaltyMessage = "\n So close! " + tripCount + " trips. Make " + (3 - tripCount) + " more to get a loyalty discount!";
        }
        tvTrips.setText(savedTrips + loyaltyMessage);
        tvTrips.setMovementMethod(new android.text.method.ScrollingMovementMethod());
    }
}
