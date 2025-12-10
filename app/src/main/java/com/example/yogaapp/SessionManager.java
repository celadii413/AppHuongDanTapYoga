package com.example.yogaapp;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    Context context;

    public SessionManager(Context context) {
        this.context = context;
        pref = context.getSharedPreferences("YogaSession", Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createSession(int userId) {
        editor.putBoolean("IS_LOGIN", true);
        editor.putInt("USER_ID", userId);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean("IS_LOGIN", false);
    }

    public int getUserId() {
        return pref.getInt("USER_ID", -1);
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}
