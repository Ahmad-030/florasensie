package com.nichenio.florasensie;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrefsHelper {

    private static final String PREFS_NAME = "FloraSensiePrefs";
    private static final String KEY_HISTORY = "history";
    private static final int MAX_ENTRIES = 20;
    private static final String ENTRY_DELIMITER = "|||";
    private static final String FIELD_DELIMITER = "~~";

    public static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // Each entry is stored as: plantName~~condition~~careAction~~timestamp
    public static List<String[]> getHistory(Context context) {
        String raw = getPrefs(context).getString(KEY_HISTORY, "");
        List<String[]> list = new ArrayList<>();
        if (raw == null || raw.isEmpty()) return list;
        String[] entries = raw.split("\\|\\|\\|");
        for (String entry : entries) {
            if (!entry.isEmpty()) {
                String[] fields = entry.split("~~", -1);
                if (fields.length >= 3) {
                    list.add(fields);
                }
            }
        }
        return list;
    }

    public static void saveEntry(Context context, String plantName, String condition, String careAction) {
        List<String[]> history = getHistory(context);
        String timestamp = java.text.DateFormat.getDateTimeInstance(
                java.text.DateFormat.MEDIUM, java.text.DateFormat.SHORT).format(new java.util.Date());
        String[] newEntry = new String[]{plantName, condition, careAction, timestamp};
        history.add(0, newEntry);
        if (history.size() > MAX_ENTRIES) {
            history = history.subList(0, MAX_ENTRIES);
        }
        saveHistory(context, history);
    }

    public static void updateEntry(Context context, int index, String plantName, String condition, String careAction) {
        List<String[]> history = getHistory(context);
        if (index >= 0 && index < history.size()) {
            String timestamp = history.get(index).length >= 4 ? history.get(index)[3] : "";
            history.set(index, new String[]{plantName, condition, careAction, timestamp});
            saveHistory(context, history);
        }
    }

    public static void deleteEntry(Context context, int index) {
        List<String[]> history = getHistory(context);
        if (index >= 0 && index < history.size()) {
            history.remove(index);
            saveHistory(context, history);
        }
    }

    public static void clearHistory(Context context) {
        getPrefs(context).edit().remove(KEY_HISTORY).apply();
    }

    private static void saveHistory(Context context, List<String[]> history) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < history.size(); i++) {
            String[] fields = history.get(i);
            for (int j = 0; j < fields.length; j++) {
                sb.append(fields[j].replace(FIELD_DELIMITER, " ").replace(ENTRY_DELIMITER, " "));
                if (j < fields.length - 1) sb.append(FIELD_DELIMITER);
            }
            if (i < history.size() - 1) sb.append(ENTRY_DELIMITER);
        }
        getPrefs(context).edit().putString(KEY_HISTORY, sb.toString()).apply();
    }
}
