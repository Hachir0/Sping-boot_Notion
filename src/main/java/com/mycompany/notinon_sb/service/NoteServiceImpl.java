package com.mycompany.notinon_sb.service;

import com.mycompany.notinon_sb.model.Note;
import com.mycompany.notinon_sb.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    
    @Override
    public List<Note> getFavorites() {
        return noteRepository.findByFavoriteTrue();
    }

    public NoteServiceImpl(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Override
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    @Override
    public Note getNoteById(int id) {
        Optional<Note> note = noteRepository.findById(id);
        return note.orElse(null);
    }

    @Override
    public Note addNote(Note note) {
        return noteRepository.save(note);
    }

    @Override
    public Note updateNote(Note note) {
        return noteRepository.save(note);
    }

    @Override
    public void deleteNote(int id) {
        noteRepository.deleteById(id);
    }
    
    @Override
    public List<Note> search(String text) {
        return noteRepository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(text, text);
    }

    @Override
    @Transactional  
    public void toggleFavorite(int id) {
        Note note = noteRepository.findById(id).orElse(null);
        if (note != null) {
            note.setFavorite(!note.isFavorite());
            noteRepository.save(note);
        }
    }
}
