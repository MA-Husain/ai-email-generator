package com.example.emailgenerator.service.ai;

/**
 * Interface for AI providers that generate email content.
 * Implementations should handle provider-specific API calls and response
 * parsing.
 */
public interface AIProvider {

    /**
     * Generate email content based on the provided prompt.
     * 
     * @param prompt The prompt describing the email to generate
     * @return The generated email content
     * @throws RuntimeException if the API call fails
     */
    String generateEmail(String prompt);

    /**
     * Get the provider name for logging and identification.
     * 
     * @return The provider name (e.g., "Gemini", "OpenAI", "Claude")
     */
    String getProviderName();

    /**
     * Get the specific model being used.
     * 
     * @return The model name (e.g., "gemini-2.0-flash", "gpt-4")
     */
    String getModelName();
}
