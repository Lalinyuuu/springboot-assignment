package com.techup.spring_demo.service;

import com.techup.spring_demo.dto.NoteRequest;
import com.techup.spring_demo.dto.NoteResponse;
import com.techup.spring_demo.entity.Note;
import com.techup.spring_demo.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteService {
    
    private final NoteRepository noteRepository;
    
    public NoteResponse createNote(@NonNull NoteRequest noteRequest) {
        Note note = Note.builder()
                .title(noteRequest.getTitle())
                .content(noteRequest.getContent())
                .build();
        Note savedNote = Objects.requireNonNull(noteRepository.save(note), "Failed to save note");
        return mapToResponse(savedNote);
    }
    
    public List<NoteResponse> getAllNotes() {
        return noteRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public NoteResponse getNoteById(@NonNull Long id) {
        Note note = Objects.requireNonNull(
                noteRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Note not found with id: " + id)),
                "Note should not be null after orElseThrow"
        );
        return mapToResponse(note);
    }
    
    public NoteResponse updateNote(@NonNull Long id, @NonNull NoteRequest noteRequest) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id: " + id));
        
        note.setTitle(noteRequest.getTitle());
        note.setContent(noteRequest.getContent());
        
        Note updatedNote = noteRepository.save(note);
        return mapToResponse(updatedNote);
    }
    
    public void deleteNote(@NonNull Long id) {
        if (!noteRepository.existsById(id)) {
            throw new RuntimeException("Note not found with id: " + id);
        }
        noteRepository.deleteById(id);
    }
    
    private NoteResponse mapToResponse(@NonNull Note note) {
        return NoteResponse.builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .createdAt(note.getCreatedAt())
                .updatedAt(note.getUpdatedAt())
                .build();
    }
}

