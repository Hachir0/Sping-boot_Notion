package com.mycompany.notinon_sb.repository;

import com.mycompany.notinon_sb.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface NoteRepository extends JpaRepository<Note, Integer> {
    
    List<Note> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String title, String content);

    List<Note> findByFavoriteTrue();
}
