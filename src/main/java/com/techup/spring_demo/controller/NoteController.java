package com.techup.spring_demo.controller;

import com.techup.spring_demo.dto.NoteRequest;
import com.techup.spring_demo.dto.NoteResponse;
import com.techup.spring_demo.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {
    
    private final NoteService noteService;
    
    @PostMapping
    public ResponseEntity<NoteResponse> createNote(@RequestBody @NonNull NoteRequest noteRequest) {
        NoteResponse createdNote = noteService.createNote(noteRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdNote);
    }
    
    @GetMapping
    public ResponseEntity<List<NoteResponse>> getAllNotes() {
        List<NoteResponse> notes = noteService.getAllNotes();
        return ResponseEntity.ok(notes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<NoteResponse> getNoteById(@PathVariable @NonNull Long id) {
        NoteResponse note = noteService.getNoteById(id);
        return ResponseEntity.ok(note);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> updateNote(@PathVariable @NonNull Long id, @RequestBody @NonNull NoteRequest noteRequest) {
        NoteResponse updatedNote = noteService.updateNote(id, noteRequest);
        return ResponseEntity.ok(updatedNote);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable @NonNull Long id) {
        noteService.deleteNote(id);
        return ResponseEntity.noContent().build();
    }
}

