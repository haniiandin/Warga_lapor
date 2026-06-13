package com.example.wargalapor;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "WargaLaporSession";
    private static final String KEY_LOGGED = "isLoggedIn";
    private static final String KEY_NAME = "NamaUser";

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void createSession(String namaUser) {
        editor.putBoolean(KEY_LOGGED, true);
        editor.putString(KEY_NAME, namaUser);
        editor.apply();
    }

    public void saveLogin(String nama) {
        editor.putBoolean(KEY_LOGGED, true);
        editor.putString(KEY_NAME, nama);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_LOGGED, false);
    }

    public String getNamaUser() {
        return prefs.getString(KEY_NAME, null);
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}
