package com.example.emailgenerator.service.ai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;

/**
 * Claude (Anthropic) provider implementation.
 */
public class ClaudeProvider implements AIProvider {

    private static final Logger logger = LoggerFactory.getLogger(ClaudeProvider.class);
    private static final String BASE_URL = "https://api.anthropic.com/v1/messages";
    private static final String ANTHROPIC_VERSION = "2023-06-01";

    private final RestTemplate restTemplate;
    private final String apiKey;
    private final String modelName;

    public ClaudeProvider(RestTemplate restTemplate, String apiKey, String modelName) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
        this.modelName = modelName;
    }

    @Override
    @SuppressWarnings("unchecked")
    public String generateEmail(String prompt) {
        // Build request body
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", modelName);
        requestBody.put("max_tokens", 1024);

        // Create messages array
        List<Map<String, String>> messages = new ArrayList<>();
        Map<String, String> userMessage = new HashMap<>();
        userMessage.put("role", "user");
        userMessage.put("content", prompt);
        messages.add(userMessage);

        requestBody.put("messages", messages);

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-api-key", apiKey);
        headers.set("anthropic-version", ANTHROPIC_VERSION);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                    BASE_URL,
                    HttpMethod.POST,
                    entity,
                    Map.class);

            // Parse response
            Map<String, Object> responseBody = response.getBody();
            if (responseBody != null && responseBody.containsKey("content")) {
                List<Map<String, Object>> content = (List<Map<String, Object>>) responseBody.get("content");
                if (!content.isEmpty()) {
                    Map<String, Object> firstContent = content.get(0);
                    if (firstContent.containsKey("text")) {
                        return (String) firstContent.get("text");
                    }
                }
            }

            return "Unable to generate email content. Please try again.";

        } catch (Exception e) {
            logger.error("Error calling Claude API: {}", e.getMessage());
            throw new RuntimeException("Failed to generate email: " + e.getMessage());
        }
    }

    @Override
    public String getProviderName() {
        return "Claude";
    }

    @Override
    public String getModelName() {
        return modelName;
    }
}
