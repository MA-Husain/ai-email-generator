package com.example.emailgenerator.service;

import com.example.emailgenerator.config.GeminiConfig;
import com.example.emailgenerator.dto.EmailRequest;
import com.example.emailgenerator.dto.EmailResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    
    private final RestTemplate restTemplate;
    private final GeminiConfig geminiConfig;
    
    public EmailService(RestTemplate restTemplate, GeminiConfig geminiConfig) {
        this.restTemplate = restTemplate;
        this.geminiConfig = geminiConfig;
    }
    
    public EmailResponse generateEmail(EmailRequest request) {
        // Record start time
        long startTime = System.currentTimeMillis();
        logger.info("Starting email generation for recipient: {}", request.getRecipientName());
        
        // Build the AI prompt
        String prompt = buildPrompt(request);
        
        // Call Gemini API
        String emailContent = callGeminiApi(prompt);
        
        // Calculate response time
        long endTime = System.currentTimeMillis();
        long responseTimeMs = endTime - startTime;
        
        logger.info("Email generated successfully. Response time: {} ms", responseTimeMs);
        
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
    
    @SuppressWarnings("unchecked")
    private String callGeminiApi(String prompt) {
        String url = geminiConfig.getApiUrl() + "?key=" + geminiConfig.getApiKey();
        
        // Build request body
        Map<String, Object> requestBody = new HashMap<>();
        Map<String, Object> content = new HashMap<>();
        Map<String, String> part = new HashMap<>();
        
        part.put("text", prompt);
        content.put("parts", Collections.singletonList(part));
        requestBody.put("contents", Collections.singletonList(content));
        
        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
        
        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                Map.class
            );
            
            // Parse response
            Map<String, Object> responseBody = response.getBody();
            if (responseBody != null && responseBody.containsKey("candidates")) {
                List<Map<String, Object>> candidates = (List<Map<String, Object>>) responseBody.get("candidates");
                if (!candidates.isEmpty()) {
                    Map<String, Object> firstCandidate = candidates.get(0);
                    Map<String, Object> contentResponse = (Map<String, Object>) firstCandidate.get("content");
                    List<Map<String, Object>> parts = (List<Map<String, Object>>) contentResponse.get("parts");
                    if (!parts.isEmpty()) {
                        return (String) parts.get(0).get("text");
                    }
                }
            }
            
            return "Unable to generate email content. Please try again.";
            
        } catch (Exception e) {
            logger.error("Error calling Gemini API: {}", e.getMessage());
            throw new RuntimeException("Failed to generate email: " + e.getMessage());
        }
    }
}

