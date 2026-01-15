package com.example.codingin;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class HistoryManager {
    private static final String PREF_NAME = "quiz_history";
    private static final String KEY_HISTORY_LIST = "history_list";

    public static void saveHistory(Context context, QuizHistory history) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        List<QuizHistory> histories = loadHistories(context);
        histories.add(0, history); // Tambah di awal (terbaru dulu)

        // Simpan maksimal 10 riwayat terakhir
        if (histories.size() > 10) {
            histories = histories.subList(0, 10);
        }

        Gson gson = new Gson();
        String json = gson.toJson(histories);
        prefs.edit().putString(KEY_HISTORY_LIST, json).apply();
    }

    public static List<QuizHistory> loadHistories(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_HISTORY_LIST, "[]");
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<QuizHistory>>(){}.getType();
        return gson.fromJson(json, type);
    }
}