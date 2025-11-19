package com.techup.spring_demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupabaseStorageService {
    
    @Value("${supabase.url:}")
    private String supabaseUrl;
    
    @Value("${supabase.bucket:uploads}")
    private String bucketName;
    
    @Value("${supabase.apiKey:}")
    private String serviceRoleKey;
    
    private final RestTemplate restTemplate;
    
    public String uploadFile(MultipartFile file) throws IOException {
        if (supabaseUrl.isEmpty() || bucketName.isEmpty() || serviceRoleKey.isEmpty()) {
            throw new RuntimeException("Supabase configuration is missing. Please configure supabase.url, supabase.bucket, and supabase.apiKey in application.properties");
        }
        
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        String uploadUrl = String.format("%s/storage/v1/object/%s/%s", supabaseUrl, bucketName, fileName);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("Authorization", "Bearer " + serviceRoleKey);
        headers.set("apikey", serviceRoleKey);
        
        ByteArrayResource resource = new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();
            }
        };
        
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", resource);
        
        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
        
        ResponseEntity<String> response = restTemplate.exchange(
                Objects.requireNonNull(uploadUrl, "Upload URL cannot be null"),
                Objects.requireNonNull(HttpMethod.POST, "HTTP method cannot be null"),
                requestEntity,
                String.class
        );
        
        String responseBody = response.getBody() != null ? response.getBody() : "";
        
        if (response.getStatusCode().is2xxSuccessful()) {
            String publicUrl = String.format("%s/storage/v1/object/public/%s/%s", supabaseUrl, bucketName, fileName);
            return publicUrl;
        } else {
            throw new RuntimeException("Failed to upload file to Supabase: " + responseBody);
        }
    }
    
    public void deleteFile(String fileName) {
        if (supabaseUrl.isEmpty() || bucketName.isEmpty() || serviceRoleKey.isEmpty()) {
            throw new RuntimeException("Supabase configuration is missing. Please configure supabase.url, supabase.bucket, and supabase.apiKey in application.properties");
        }
        
        String deleteUrl = String.format("%s/storage/v1/object/%s/%s", supabaseUrl, bucketName, fileName);
        
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + serviceRoleKey);
        headers.set("apikey", serviceRoleKey);
        
        HttpEntity<String> entity = new HttpEntity<>(headers);
        
        restTemplate.exchange(
                Objects.requireNonNull(deleteUrl, "Delete URL cannot be null"),
                Objects.requireNonNull(HttpMethod.DELETE, "HTTP method cannot be null"),
                entity,
                String.class
        );
    }
}

