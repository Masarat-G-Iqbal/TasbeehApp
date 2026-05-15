package com.mas.pilot;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class Settings extends Fragment {

    private SwitchCompat sw_Theme, sw_Notify, sw_Sound, sw_Vibrate;
    private SharedPreferences prefs;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        prefs = requireContext().getSharedPreferences("app_settings", getContext().MODE_PRIVATE);
        // Find views
        sw_Theme   = view.findViewById(R.id.sw_compact_theme);
        sw_Notify  = view.findViewById(R.id.sw_compact_notify);
        sw_Sound   = view.findViewById(R.id.sw_compact_sound);
        sw_Vibrate = view.findViewById(R.id.sw_compact_vibrate);

        // ✅ Restore saved states
        sw_Theme.setChecked(prefs.getBoolean("dark_theme", false));
        sw_Notify.setChecked(prefs.getBoolean("notifications", true));
        sw_Sound.setChecked(prefs.getBoolean("sound", true));
        sw_Vibrate.setChecked(prefs.getBoolean("vibrate", true));

        // ✅ Dark/Light Theme switch
        sw_Theme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("dark_theme", isChecked).apply();
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });

        // ✅ Notifications switch
        sw_Notify.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("notifications", isChecked).apply();
            // You could add logic to enable/disable push notifications here
        });

        // ✅ Sound switch
        sw_Sound.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("sound", isChecked).apply();
            // Here you could mute/unmute sounds immediately if needed
        });

        // ✅ Vibrate switch
        sw_Vibrate.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("vibrate", isChecked).apply();
            // Here you could disable vibration feedback if needed
        });

        return view;
    }
}
