package com.example.emailgenerator.dto;

import jakarta.validation.constraints.NotBlank;

public class EmailRequest {
    
    @NotBlank(message = "Purpose is required")
    private String purpose;
    
    @NotBlank(message = "Recipient name is required")
    private String recipientName;
    
    @NotBlank(message = "Tone is required")
    private String tone;
    
    // Default constructor
    public EmailRequest() {}
    
    // Parameterized constructor
    public EmailRequest(String purpose, String recipientName, String tone) {
        this.purpose = purpose;
        this.recipientName = recipientName;
        this.tone = tone;
    }
    
    // Getters and Setters
    public String getPurpose() {
        return purpose;
    }
    
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
    
    public String getRecipientName() {
        return recipientName;
    }
    
    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
    
    public String getTone() {
        return tone;
    }
    
    public void setTone(String tone) {
        this.tone = tone;
    }
}

