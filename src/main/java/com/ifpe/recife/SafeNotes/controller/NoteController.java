package com.ifpe.recife.SafeNotes.controller;

import com.ifpe.recife.SafeNotes.model.Note;
import com.ifpe.recife.SafeNotes.model.User;
import com.ifpe.recife.SafeNotes.repository.NoteRepository;
import com.ifpe.recife.SafeNotes.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class NoteController {

    private static final Logger logger = LoggerFactory.getLogger(NoteController.class);

    @Autowired private NoteRepository noteRepo;
    @Autowired private UserRepository userRepo;

    private User getLoggedUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepo.findByUsername(username);
    }

    @GetMapping("/notes")
    public String dashboard(Model model) {
        User user = getLoggedUser();
        List<Note> notes = noteRepo.findByOwner(user);
        model.addAttribute("notes", notes);
        model.addAttribute("username", user.getUsername());
        return "dashboard";
    }

    @PostMapping("/notes/save")
    public String saveNote(@ModelAttribute Note note) {
        User user = getLoggedUser();

        logger.info("Saving note for user {}: Title: {}, Content: {}",
                user.getUsername(), note.getTitle(), note.getContent());

        note.setOwner(user);
        noteRepo.save(note);
        return "redirect:/notes";
    }

    @GetMapping("/notes/view/{id}")
    public String viewNote(@PathVariable Long id, Model model) {
        Note note = noteRepo.findById(id).orElseThrow();
        model.addAttribute("note", note);
        return "view_note";
    }

    @GetMapping("/notes/delete/{id}")
    public String deleteNote(@PathVariable Long id) {
        noteRepo.deleteById(id);
        return "redirect:/notes";
    }
}