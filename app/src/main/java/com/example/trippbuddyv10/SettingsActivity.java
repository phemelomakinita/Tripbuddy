package com.example.trippbuddyv10;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Themes.applyTheme(this);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        RadioGroup rgTheme = findViewById(R.id.rgTheme);
        RadioButton rbLight = findViewById(R.id.rbLight);
        RadioButton rbDark = findViewById(R.id.rbDark);
        RadioGroup rgLanguage = findViewById(R.id.rgLanguage);
        RadioButton rbEnglish = findViewById(R.id.rbEnglish);
        RadioButton rbOther = findViewById(R.id.rbOther);
        Button btnSaveSettings = findViewById(R.id.btnSaveSettings);


        SharedPreferences sp = getSharedPreferences("AppPrefs", MODE_PRIVATE);

        String currentTheme = sp.getString("theme", "light");

        if(currentTheme.equals("light")) rbLight.setChecked(true);
        else rbDark.setChecked(true);
        String currentLang = sp.getString("language", "english");
        if(currentLang.equals("english")) rbEnglish.setChecked(true);
        else rbOther.setChecked(true);

        btnSaveSettings.setOnClickListener(v ->
        {
            String selectedTheme = rbLight.isChecked() ? "light" : "dark";
            String selectedLanguage = rbEnglish.isChecked() ? "english" : "Spanish";
            SharedPreferences.Editor editor = sp.edit();

            editor.putString("theme", selectedTheme);
            editor.putString("language", selectedLanguage);
            editor.apply();

            Toast.makeText(SettingsActivity.this, "Settings saved!", Toast.LENGTH_SHORT).show();
            recreate();
        });
    }
}