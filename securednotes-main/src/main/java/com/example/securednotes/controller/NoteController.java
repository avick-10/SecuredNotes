package com.example.securednotes.controller;

import com.example.securednotes.entity.Note;
import com.example.securednotes.entity.User;
import com.example.securednotes.service.NoteService;
import com.example.securednotes.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;
    private final UserRepository userRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElse(null);
        model.addAttribute("notes", noteService.getAllNotes(user));
        model.addAttribute("note", new Note());
        return "dashboard";
    }

    @PostMapping("/notes")
    public String addNote(@ModelAttribute Note note, Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElse(null);
        note.setUser(user);
        noteService.saveNote(note);
        return "redirect:/dashboard";
    }

    @GetMapping("/notes/delete/{id}")
    public String deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
        return "redirect:/dashboard";
    }

    @GetMapping("/notes/edit/{id}")
    public String editNote(@PathVariable Long id, Model model, Authentication authentication) {
        Note note = noteService.getNoteById(id);
        model.addAttribute("note", note);
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElse(null);
        model.addAttribute("notes", noteService.getAllNotes(user));
        return "dashboard";
    }
}
