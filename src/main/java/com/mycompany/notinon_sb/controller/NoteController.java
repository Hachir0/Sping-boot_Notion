package com.mycompany.notinon_sb.controller;

import com.mycompany.notinon_sb.model.Note;
import com.mycompany.notinon_sb.service.NoteService;
import com.mycompany.notinon_sb.utils.MarkdownUtils;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class NoteController {

    private final NoteService noteService;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping("/notes")
    public String listNotes(Model model,
                            @RequestParam(required = false) String search) {

        if (search != null && !search.isEmpty()) {
            List<Note> result = noteService.search(search);
            model.addAttribute("notes", result);
            model.addAttribute("searchText", search);

            if (result.isEmpty()) {
                model.addAttribute("message", "Заметки не найдены.");
            }
        } else {
            model.addAttribute("notes", noteService.getAllNotes());
        }

        return "notes";
    }
    
    @PostMapping("/favorite/{id}")
    public String toggleFavorite(@PathVariable int id) {
        noteService.toggleFavorite(id);
        return "redirect:/notes";
    }

    @GetMapping("/add")
    public String addForm() {
        return "add";
    }

    @PostMapping("/add")
    public String addNote(@RequestParam String title, @RequestParam String content) {
        Note note = new Note(title, content, LocalDateTime.now());
        noteService.addNote(note);
        return "redirect:/notes";
    }

    @GetMapping("/view/{id}")
    public String viewNote(@PathVariable int id, Model model) {
        Note note = noteService.getNoteById(id);
        if (note != null) {
            String htmlContent = MarkdownUtils.toHtml(note.getContent());
            model.addAttribute("note", note);
            model.addAttribute("htmlContent", htmlContent);
            
            model.addAttribute("formattedCreatedAt", note.getCreatedAt().format(formatter));
        } else {
            model.addAttribute("note", null);
        }
        return "view";
    }

    @GetMapping("/favorites")
    public String favoriteNotes(Model model) {
        List<Note> favorites = noteService.getFavorites();
        model.addAttribute("notes", favorites);

        if (favorites.isEmpty()) {
            model.addAttribute("message", "Избранных заметок нет.");
        }

        return "favorites";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        model.addAttribute("note", noteService.getNoteById(id));
        return "edit";
    }

    @PostMapping("/edit/{id}")
    public String editNote(@PathVariable int id,
                           @RequestParam String title,
                           @RequestParam String content) {
        Note existing = noteService.getNoteById(id);
        if (existing != null) {
            existing.setTitle(title);
            existing.setContent(content);
            noteService.updateNote(existing);
        }
        return "redirect:/notes";
    }

    @GetMapping("/delete/{id}")
    public String deleteNote(@PathVariable int id) {
        noteService.deleteNote(id);
        return "redirect:/notes";
    }
    
}
