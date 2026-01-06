package com.example.emailgenerator.dto;

import jakarta.validation.constraints.NotBlank;

public class EmailRequest {

    @NotBlank(message = "Purpose is required")
    private String purpose;

    @NotBlank(message = "Recipient name is required")
    private String recipientName;

    @NotBlank(message = "Tone is required")
    private String tone;

    // Optional: AI model to use (format: "PROVIDER:MODEL_NAME")
    // If not specified, uses default from environment variable
    private String model;

    // Default constructor
    public EmailRequest() {
    }

    // Parameterized constructor
    public EmailRequest(String purpose, String recipientName, String tone) {
        this.purpose = purpose;
        this.recipientName = recipientName;
        this.tone = tone;
    }

    // Full constructor with model
    public EmailRequest(String purpose, String recipientName, String tone, String model) {
        this.purpose = purpose;
        this.recipientName = recipientName;
        this.tone = tone;
        this.model = model;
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

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
