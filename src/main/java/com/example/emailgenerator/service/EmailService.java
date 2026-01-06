package com.example.emailgenerator.service;

import com.example.emailgenerator.config.AIConfig;
import com.example.emailgenerator.dto.EmailRequest;
import com.example.emailgenerator.dto.EmailResponse;
import com.example.emailgenerator.dto.ModelConfig;
import com.example.emailgenerator.service.ai.AIProvider;
import com.example.emailgenerator.service.ai.AIProviderFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    
    private final AIProviderFactory aiProviderFactory;
    private final AIConfig aiConfig;
    
    public EmailService(AIProviderFactory aiProviderFactory, AIConfig aiConfig) {
        this.aiProviderFactory = aiProviderFactory;
        this.aiConfig = aiConfig;
    }
    
    public EmailResponse generateEmail(EmailRequest request) {
        // Record start time
        long startTime = System.currentTimeMillis();
        logger.info("Starting email generation for recipient: {}", request.getRecipientName());
        
        // Determine which model to use
        String modelString = request.getModel();
        if (modelString == null || modelString.trim().isEmpty()) {
            modelString = aiConfig.getDefaultModel();
            logger.info("Using default model: {}", modelString);
        } else {
            logger.info("Using requested model: {}", modelString);
        }
        
        // Parse model configuration
        ModelConfig modelConfig;
        try {
            modelConfig = ModelConfig.parse(modelString);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid model format: " + e.getMessage());
        }
        
        // Create AI provider
        AIProvider provider = aiProviderFactory.createProvider(modelConfig);
        logger.info("Using provider: {} with model: {}", provider.getProviderName(), provider.getModelName());
        
        // Build the AI prompt
        String prompt = buildPrompt(request);
        
        // Call AI API
        String emailContent = provider.generateEmail(prompt);
        
        // Calculate response time
        long endTime = System.currentTimeMillis();
        long responseTimeMs = endTime - startTime;
        
        logger.info("Email generated successfully using {}:{}. Response time: {} ms", 
            provider.getProviderName(), provider.getModelName(), responseTimeMs);
        
        // Build and return response
        return new EmailResponse(emailContent, responseTimeMs, LocalDateTime.now());
    }
    
    private String buildPrompt(EmailRequest request) {
        return String.format("""
            Generate a professional email template with the following details:
            - Purpose: %s
            - Recipient Name: %s
            - Tone: %s
            
            Write a concise, well-formatted email. Include a subject line (prefix with "Subject:") and body.
            Keep the email brief but complete. Do not include any placeholders like [Your Name] - leave them as is for the user to fill.
            """, 
            request.getPurpose(), 
            request.getRecipientName(), 
            request.getTone()
        );
    }
}
