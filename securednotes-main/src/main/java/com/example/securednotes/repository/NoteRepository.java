package com.example.securednotes.repository;

import com.example.securednotes.entity.Note;
import com.example.securednotes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByUser(User user);
}
