package com.enosh.notesapp.model.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.enosh.notesapp.model.Note;
import com.enosh.notesapp.model.repository.NoteRepository;

@RestController
@CrossOrigin
@RequestMapping("/notes")
public class Controller {

    @Autowired
    private NoteRepository repo;

    @GetMapping
    public List<Note> getAllNotes() {
        return repo.findAll();
    }

    @PostMapping
    public Note addNote(@RequestBody Note note) {
        return repo.save(note);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable int id) {
        repo.deleteById(id);
    }

    @PutMapping("/{id}")
    public Note updateNote(@PathVariable int id, @RequestBody Note updatedNote) {
        Note note = repo.findById(id).orElseThrow();
        note.setTitle(updatedNote.getTitle());
        note.setContent(updatedNote.getContent());
        return repo.save(note);
    }
}