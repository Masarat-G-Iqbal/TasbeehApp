package com.mas.pilot;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.ViewHolder> {

    private final List<NoteItem> notes;
    private final Context context;

    public NoteAdapter(Context context, List<NoteItem> notes) {
        this.context = context;
        this.notes = notes;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.note_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NoteItem noteItem = notes.get(position);
        holder.tvNote.setText(noteItem.note);
        holder.tvCount.setText("Count: " + noteItem.count);
        holder.tvDateTime.setText(noteItem.dateTime);

        // 📌 Click listener for showing full details
        holder.itemView.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Note Details")
                    .setMessage(
                            "Note: " + noteItem.note + "\n" +
                                    "Count: " + noteItem.count + "\n" +
                                    "Date: " + noteItem.dateTime
                    )
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNote, tvCount, tvDateTime;

        ViewHolder(View itemView) {
            super(itemView);
            tvNote = itemView.findViewById(R.id.tvNote);
            tvCount = itemView.findViewById(R.id.tvCount);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
        }
    }
}
