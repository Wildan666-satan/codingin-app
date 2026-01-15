// app/src/main/java/com/example/codingin/ScoreManager.java
package com.example.codingin;

import android.content.Context;
import android.content.SharedPreferences;

public class ScoreManager {
    private static final String PREF_NAME = "user_scores";
    private SharedPreferences prefs;

    public ScoreManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveScore(String level, int score, int total) {
        String key = "score_" + level.toLowerCase();
        prefs.edit().putString(key, score + "/" + total).apply();
    }

    public String getScore(String level) {
        String key = "score_" + level.toLowerCase();
        return prefs.getString(key, "-");
    }
}