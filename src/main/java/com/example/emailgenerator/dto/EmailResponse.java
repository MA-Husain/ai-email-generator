package com.example.emailgenerator.dto;

import java.time.LocalDateTime;

public class EmailResponse {
    
    private String emailContent;
    private long responseTimeMs;
    private LocalDateTime generatedAt;
    
    // Default constructor
    public EmailResponse() {}
    
    // Parameterized constructor
    public EmailResponse(String emailContent, long responseTimeMs, LocalDateTime generatedAt) {
        this.emailContent = emailContent;
        this.responseTimeMs = responseTimeMs;
        this.generatedAt = generatedAt;
    }
    
    // Getters and Setters
    public String getEmailContent() {
        return emailContent;
    }
    
    public void setEmailContent(String emailContent) {
        this.emailContent = emailContent;
    }
    
    public long getResponseTimeMs() {
        return responseTimeMs;
    }
    
    public void setResponseTimeMs(long responseTimeMs) {
        this.responseTimeMs = responseTimeMs;
    }
    
    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }
    
    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }
}

