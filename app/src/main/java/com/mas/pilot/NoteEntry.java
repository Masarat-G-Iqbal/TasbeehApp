package com.mas.pilot;

public class NoteEntry {
        private final String note;
        private final int count;
        private final String dateTime;

        public NoteEntry(String note, int count, String dateTime) {
            this.note = note;
            this.count = count;
            this.dateTime = dateTime;
        }

        public String getNote() {
            return note;
        }

        public int getCount() {
            return count;
        }

        public String getDateTime() {
            return dateTime;
        }
    }


