
package com.mycompany.notinon_sb.repository;

import com.mycompany.notinon_sb.model.Note;
import com.mycompany.notinon_sb.repository.NoteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class NoteRepositoryTest {

    @Autowired
    private NoteRepository repository;

    @Test
    void testSaveAndFindById() {
        Note note = new Note("Test title", "Test content", LocalDateTime.now());
        Note saved = repository.save(note);

        Optional<Note> found = repository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("Test title", found.get().getTitle());
    }

    @Test
    void testFavoritesSearch() {
        Note n1 = new Note("A", "B", LocalDateTime.now());
        n1.setFavorite(true);

        Note n2 = new Note("C", "D", LocalDateTime.now());

        repository.save(n1);
        repository.save(n2);

        assertEquals(1, repository.findByFavoriteTrue().size());
    }
}
