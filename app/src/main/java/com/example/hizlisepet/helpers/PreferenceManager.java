package com.example.hizlisepet.helpers;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceManager {
    private static final String PREF_NAME = "HizliSepetPrefs";
    private final SharedPreferences sharedPreferences;
    private final SharedPreferences.Editor editor;

    public PreferenceManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void saveUser(String username, String password) {
        editor.putString("user_username", username);
        editor.putString("user_password", password);
        editor.apply();
    }

    public String getUsername() {
        return sharedPreferences.getString("user_username", "");
    }

    public String getPassword() {
        return sharedPreferences.getString("user_password", "");
    }
}
