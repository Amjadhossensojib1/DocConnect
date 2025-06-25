package com.dalazu.docconnect.ui.favoriteFragment;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Set;

public class FavoriteSharedPreference {

    private static final String PREF_NAME = "doctor_favorites";

    public static void addFavorite(Context context, String doctorId) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(doctorId, true);
        editor.apply();
    }

    public static void removeFavorite(Context context, String doctorId) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.remove(doctorId);
        editor.apply();
    }

    public static boolean isFavorite(Context context, String doctorId) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(doctorId, false);
    }

    public static Set<String> getAllFavorites(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getAll().keySet();
    }

}
