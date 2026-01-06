package com.example.emailgenerator.service.ai;

import com.example.emailgenerator.dto.ModelConfig;
import org.springframework.web.client.RestTemplate;

/**
 * Factory for creating AI provider instances based on model configuration.
 */
public class AIProviderFactory {

    private final RestTemplate restTemplate;
    private final String geminiApiKey;
    private final String openaiApiKey;
    private final String claudeApiKey;

    public AIProviderFactory(RestTemplate restTemplate,
            String geminiApiKey,
            String openaiApiKey,
            String claudeApiKey) {
        this.restTemplate = restTemplate;
        this.geminiApiKey = geminiApiKey;
        this.openaiApiKey = openaiApiKey;
        this.claudeApiKey = claudeApiKey;
    }

    /**
     * Create an AI provider instance based on the model configuration.
     * 
     * @param modelConfig The model configuration specifying provider and model
     * @return AIProvider instance
     * @throws IllegalArgumentException if provider is unsupported or API key is
     *                                  missing
     */
    public AIProvider createProvider(ModelConfig modelConfig) {
        String provider = modelConfig.getProvider();
        String modelName = modelConfig.getModelName();

        return switch (provider) {
            case "GEMINI" -> {
                if (geminiApiKey == null || geminiApiKey.trim().isEmpty()) {
                    throw new IllegalStateException("GEMINI_API_KEY environment variable is not set");
                }
                yield new GeminiProvider(restTemplate, geminiApiKey, modelName);
            }
            case "OPENAI" -> {
                if (openaiApiKey == null || openaiApiKey.trim().isEmpty()) {
                    throw new IllegalStateException("OPENAI_API_KEY environment variable is not set");
                }
                yield new OpenAIProvider(restTemplate, openaiApiKey, modelName);
            }
            case "CLAUDE" -> {
                if (claudeApiKey == null || claudeApiKey.trim().isEmpty()) {
                    throw new IllegalStateException("CLAUDE_API_KEY environment variable is not set");
                }
                yield new ClaudeProvider(restTemplate, claudeApiKey, modelName);
            }
            default -> throw new IllegalArgumentException(
                    "Unsupported AI provider: " + provider +
                            ". Supported providers are: GEMINI, OPENAI, CLAUDE");
        };
    }
}
