package com.mas.pilot;

import android.os.Bundle;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
//notification stuff
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

public class MainActivity extends AppCompatActivity {

    TabLayout tablayout;
    ViewPager2 viewPager2;
    VPAdaptor vpAdaptor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // 🔹 Load theme preference *before* super.onCreate + setContentView
        SharedPreferences prefs = getSharedPreferences("app_settings", MODE_PRIVATE);
        boolean isDark = prefs.getBoolean("dark_theme", false);

        if (isDark) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
// Create notification channel (Android 8+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            String channelId = "default";
            String channelName = "General Notifications";
            String channelDesc = "App alerts and updates";
            int importance = NotificationManager.IMPORTANCE_DEFAULT;

            NotificationChannel channel = new NotificationChannel(channelId, channelName, importance);
            channel.setDescription(channelDesc);

            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(channel);
            }
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 Setup TabLayout + ViewPager
        tablayout = findViewById(R.id.tab_layout);
        viewPager2 = findViewById(R.id.view_pager);
        vpAdaptor = new VPAdaptor(this);
        viewPager2.setAdapter(vpAdaptor);

        new TabLayoutMediator(tablayout, viewPager2,
                (tab, position) -> {
                    switch (position) {
                        case 0:
                            tab.setText("Home");
                            break;
                        case 1:
                            tab.setText("Note");
                            break;
                        case 2:
                            tab.setText("Settings");
                            break;
                    }
                }).attach();
    }
}
