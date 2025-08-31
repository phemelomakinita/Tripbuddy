package com.example.trippbuddyv10;

import android.content.Context;
import android.content.SharedPreferences;

public class Themes {
    private static final String PREFS_NAME = "AppPrefs";
    private static final String KEY_THEME = "theme";
    public static void applyTheme(Context context)
    {
        SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String theme = sp.getString(KEY_THEME, "light");

        if(theme.equals("dark"))
        {
            context.setTheme(android.R.style.ThemeOverlay_Material_Dark);
        }
        else
        {
            context.setTheme(android.R.style.ThemeOverlay_Material_Light);
        }
    }
}
