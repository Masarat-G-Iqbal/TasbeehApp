package com.mas.pilot;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefsHelper {
    private static final String PREFS_NAME = "app_settings";

    public static boolean isSoundEnabled(Context context) {
        return getPrefs(context).getBoolean("sound", true);
    }

    public static boolean isVibrateEnabled(Context context) {
        return getPrefs(context).getBoolean("vibrate", true);
    }

    public static boolean isNotificationsEnabled(Context context) {
        return getPrefs(context).getBoolean("notifications", true);
    }

    public static boolean isDarkTheme(Context context) {
        return getPrefs(context).getBoolean("dark_theme", false);
    }

    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }
}
