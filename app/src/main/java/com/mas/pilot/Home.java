package com.mas.pilot;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.media.MediaPlayer;
import android.os.Vibrator;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Home extends Fragment {

    TextView textviewDis;
    TextView noteTextView;
    Button add_btn, minus_btn, note_btn, reset_btn;

    int i = 0;
    String currentNote = "";

    private static final String PREFS_NAME = "HomePrefs";
    private static final String KEY_COUNTER = "counter_value";
    private static final String KEY_NOTE = "note_value";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Initialize views
        textviewDis = view.findViewById(R.id.displayTextView);
        noteTextView = view.findViewById(R.id.noteTextView);
        add_btn = view.findViewById(R.id.add_button);
        minus_btn = view.findViewById(R.id.minus_button);
        note_btn = view.findViewById(R.id.note_button);
        reset_btn = view.findViewById(R.id.reset_button);

        // Load saved state
        loadSavedData();

        // Display saved values
        textviewDis.setText(String.valueOf(i));
        noteTextView.setText(currentNote.isEmpty() ? "" : "Note: " + currentNote);

        // Set button colors (emerald & gold)
      //  add_btn.setBackgroundColor(getResources().getColor(R.color.emerald_green));
      //  minus_btn.setBackgroundColor(getResources().getColor(R.color.soft_gold));

        // ✅ Counter increment
        add_btn.setOnClickListener(v -> {
            i++;
            textviewDis.setText(String.valueOf(i));
            triggerFeedback(); // sound + vibrate
            showNotification("@string/notify_msg " + i);
            saveData();
        });

        // ✅ Counter decrement
        minus_btn.setOnClickListener(v -> {
            if (i > 0) i--;
            textviewDis.setText(String.valueOf(i));
            triggerFeedback();
            showNotification("@string/notify_msg" + i);
            saveData();
        });

        // ✅ Add note
        note_btn.setOnClickListener(v -> {
            final EditText input = new EditText(requireContext());
            input.setHint("Enter your note");

            new AlertDialog.Builder(requireContext())
                    .setTitle("Add Note")
                    .setView(input)
                    .setPositiveButton("OK", (dialog, which) -> {
                        String userNote = input.getText().toString().trim();
                        if (!userNote.isEmpty()) {
                            currentNote = userNote;
                            noteTextView.setText("Note: " + currentNote);
                            saveNoteToCSV(currentNote, i);
                            saveData();
                            triggerFeedback();
                            showNotification("Note saved");
                            Toast.makeText(requireContext(), "Note saved", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                    .show();
        });

        // ✅ Reset
        reset_btn.setOnClickListener(v -> {
            i = 0;
            currentNote = "";
            textviewDis.setText("0");
            noteTextView.setText("");
            triggerFeedback();
            showNotification("Counter reset");
            saveData();
        });

        return view;
    }

    // 🔹 Trigger sound + vibration based on preferences
    private void triggerFeedback() {
        Context context = requireContext();

        if (PrefsHelper.isSoundEnabled(context)) {
            MediaPlayer mp = MediaPlayer.create(context, R.raw.click_sound);
            mp.start();
        }

        if (PrefsHelper.isVibrateEnabled(context)) {
            Vibrator v = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
            if (v != null) {
                v.vibrate(100);
            }
        }
    }

    // 🔹 Show notification if enabled
    private void showNotification(String message) {
        Context context = requireContext();

        if (!PrefsHelper.isNotificationsEnabled(context)) return;

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "default")
                .setSmallIcon(R.drawable.ic_notify) // exists in res/drawable
                .setContentTitle("My App")
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }

    // 🔹 Save state
    private void saveData() {
        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt(KEY_COUNTER, i);
        editor.putString(KEY_NOTE, currentNote);
        editor.apply();
    }

    // 🔹 Load state
    private void loadSavedData() {
        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        i = prefs.getInt(KEY_COUNTER, 0);
        currentNote = prefs.getString(KEY_NOTE, "");
    }

    // 🔹 Save note history
    private void saveNoteToCSV(String note, int counter) {
        String fileName = "note_log.csv";
        File file = new File(requireContext().getFilesDir(), fileName);

        boolean fileExists = file.exists();
        try (FileWriter writer = new FileWriter(file, true)) {
            if (!fileExists) {
                writer.append("Note,Counter,DateTime\n");
            }
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                    .format(new Date());
            String safeNote = note.replace("\"", "\"\"");
            writer.append(String.format(Locale.getDefault(),
                    "\"%s\",%d,\"%s\"\n", safeNote, counter, timestamp));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
