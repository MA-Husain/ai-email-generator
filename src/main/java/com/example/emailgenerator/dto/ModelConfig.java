package com.example.emailgenerator.dto;

/**
 * Configuration for AI model selection.
 * Format: "PROVIDER:MODEL_NAME" (e.g., "GEMINI:gemini-2.0-flash")
 */
public class ModelConfig {

    private final String provider;
    private final String modelName;
    private final String fullModelString;

    public ModelConfig(String provider, String modelName) {
        this.provider = provider.toUpperCase();
        this.modelName = modelName;
        this.fullModelString = this.provider + ":" + this.modelName;
    }

    /**
     * Parse a model string in format "PROVIDER:MODEL_NAME"
     * 
     * @param modelString The model string to parse
     * @return ModelConfig object
     * @throws IllegalArgumentException if format is invalid
     */
    public static ModelConfig parse(String modelString) {
        if (modelString == null || modelString.trim().isEmpty()) {
            throw new IllegalArgumentException("Model string cannot be null or empty");
        }

        String[] parts = modelString.split(":", 2);
        if (parts.length != 2) {
            throw new IllegalArgumentException(
                    "Invalid model format. Expected 'PROVIDER:MODEL_NAME', got: " + modelString);
        }

        String provider = parts[0].trim();
        String modelName = parts[1].trim();

        if (provider.isEmpty() || modelName.isEmpty()) {
            throw new IllegalArgumentException(
                    "Provider and model name cannot be empty. Got: " + modelString);
        }

        return new ModelConfig(provider, modelName);
    }

    public String getProvider() {
        return provider;
    }

    public String getModelName() {
        return modelName;
    }

    public String getFullModelString() {
        return fullModelString;
    }

    @Override
    public String toString() {
        return fullModelString;
    }
}
