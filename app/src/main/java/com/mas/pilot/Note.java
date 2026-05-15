package com.mas.pilot;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Note extends Fragment {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
       // return inflater.inflate(R.layout.fragment_note, container, false);
        View view = inflater.inflate(R.layout.fragment_note, container, false);


        RecyclerView recyclerView = view.findViewById(R.id.list);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 3)); // 3 columns

        List<NoteItem> notes = readNotesFromCSV(requireContext());
        recyclerView.setAdapter(new NoteAdapter(requireContext(), notes)); // ✅ Pass context

        return view;
    }

       // Context context = view.getContext();

     //   if (mColumnCount <= 1) {
    //        recyclerView.setLayoutManager(new LinearLayoutManager(context));
      //  } else {
       //     recyclerView.setLayoutManager(new GridLayoutManager(context, mColumnCount));
       // }
    //    recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 3)); // ✅ 3 columns



           // List<NoteItem> notes = readNotesFromCSV(requireContext());
         //   recyclerView.setAdapter(new NoteAdapter(notes));

       //     return view;
     //   }


      //  List<NoteItem> notes = readNotesFromCSV(requireContext());
      //  recyclerView.setAdapter(new NoteAdapter(notes));

     //   return view;

   // }
    private List<NoteItem> readNotesFromCSV(Context context) {
        List<NoteItem> notes = new ArrayList<>();
        File file = new File(context.getFilesDir(), "note_log.csv");

        if (!file.exists()) return notes;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirst = true;
            while ((line = reader.readLine()) != null) {
                if (isFirst) { isFirst = false; continue; } // skip header
                String[] tokens = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
                if (tokens.length == 3) {
                    String note = tokens[0].replace("\"", "");
                    int count = Integer.parseInt(tokens[1]);
                    String dateTime = tokens[2].replace("\"", "");
                    notes.add(new NoteItem(note, count, dateTime));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return notes;
    }
}