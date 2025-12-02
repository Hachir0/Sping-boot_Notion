package com.mycompany.notinon_sb.service;

import com.mycompany.notinon_sb.model.Note;
import java.util.List;

public interface NoteService {
    List<Note> getAllNotes();
    Note getNoteById(int id);
    Note addNote(Note note);
    Note updateNote(Note note);
    void deleteNote(int id);
    
    List<Note> search(String text);
    void toggleFavorite(int id);
    List<Note> getFavorites();

}
