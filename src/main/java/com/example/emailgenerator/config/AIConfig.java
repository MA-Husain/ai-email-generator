package com.example.emailgenerator.config;

import com.example.emailgenerator.service.ai.AIProviderFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AIConfig {

    @Value("${ai.default.model:GEMINI:gemini-2.0-flash}")
    private String defaultModel;

    @Value("${gemini.api.key:#{null}}")
    private String geminiApiKey;

    @Value("${openai.api.key:#{null}}")
    private String openaiApiKey;

    @Value("${claude.api.key:#{null}}")
    private String claudeApiKey;

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public AIProviderFactory aiProviderFactory(RestTemplate restTemplate) {
        return new AIProviderFactory(restTemplate, geminiApiKey, openaiApiKey, claudeApiKey);
    }

    public String getDefaultModel() {
        return defaultModel;
    }

    public String getGeminiApiKey() {
        return geminiApiKey;
    }

    public String getOpenaiApiKey() {
        return openaiApiKey;
    }

    public String getClaudeApiKey() {
        return claudeApiKey;
    }
}
