package com.mycompany.notinon_sb.service;

import com.mycompany.notinon_sb.model.Note;
import com.mycompany.notinon_sb.service.NoteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = com.mycompany.notinon_sb.NotionApplication.class)
class NoteServiceTest {

    @Autowired
    private NoteService noteService;

    @Test
    void testAddNote() {
        Note note = new Note("Test", "Content", LocalDateTime.now());
        Note saved = noteService.addNote(note);

        assertNotNull(saved.getId());
    }

    @Test
    void testToggleFavorite() {
        Note note = noteService.addNote(new Note("A", "B", LocalDateTime.now()));
        assertFalse(note.isFavorite());

        noteService.toggleFavorite(note.getId());
        Note updated = noteService.getNoteById(note.getId());

        assertTrue(updated.isFavorite());
    }
}
