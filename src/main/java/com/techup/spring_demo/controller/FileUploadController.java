package com.techup.spring_demo.controller;

import com.techup.spring_demo.dto.FileUploadResponse;
import com.techup.spring_demo.service.SupabaseStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileUploadController {
    
    private final SupabaseStorageService supabaseStorageService;
    
    @PostMapping("/upload")
    public ResponseEntity<FileUploadResponse> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(FileUploadResponse.builder()
                                .message("File is empty")
                                .build());
            }
            
            String fileUrl = supabaseStorageService.uploadFile(file);
            
            FileUploadResponse response = FileUploadResponse.builder()
                    .url(fileUrl)
                    .fileName(file.getOriginalFilename())
                    .message("File uploaded successfully")
                    .build();
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(FileUploadResponse.builder()
                            .message("Failed to upload file: " + e.getMessage())
                            .build());
        }
    }
    
    @DeleteMapping("/{fileName}")
    public ResponseEntity<Void> deleteFile(@PathVariable String fileName) {
        try {
            supabaseStorageService.deleteFile(fileName);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

