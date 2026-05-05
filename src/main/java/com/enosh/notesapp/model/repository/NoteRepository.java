package com.enosh.notesapp.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.enosh.notesapp.model.Note;

public interface NoteRepository extends JpaRepository<Note, Integer> {
}