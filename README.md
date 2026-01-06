# AI-Powered Email Template Generator

A Spring Boot microservice that generates customer-friendly email templates using multiple AI providers (currently supporting Gemini, OpenAI, Claude).

## Features

- **Multi-Model Support** - Switch between Gemini, OpenAI, and Claude
- **Flexible Configuration** - Default model or per-request override
- REST API for generating email templates
- Response time logging for AI calls
- Input validation and comprehensive error handling
- Modular architecture with clean separation of concerns

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Google Gemini AI API
- OpenAI GPT API
- Anthropic Claude API
- Maven

## Project Structure

```
email-template-generator/
├── src/main/java/com/example/emailgenerator/
│   ├── EmailGeneratorApplication.java    # Main application class
│   ├── controller/
│   │   └── EmailController.java          # REST API endpoints
│   ├── service/
│   │   ├── EmailService.java             # Business logic
│   │   └── ai/
│   │       ├── AIProvider.java           # Provider interface
│   │       ├── GeminiProvider.java       # Gemini implementation
│   │       ├── OpenAIProvider.java       # OpenAI implementation
│   │       ├── ClaudeProvider.java       # Claude implementation
│   │       └── AIProviderFactory.java    # Provider factory
│   ├── dto/
│   │   ├── EmailRequest.java             # Request DTO
│   │   ├── EmailResponse.java            # Response DTO
│   │   └── ModelConfig.java              # Model configuration
│   ├── config/
│   │   └── AIConfig.java                 # Multi-provider configuration
│   └── exception/
│       └── GlobalExceptionHandler.java   # Error handling
├── src/main/resources/
│   └── application.properties            # Configuration
└── pom.xml                               # Dependencies
```

## Setup Instructions

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- At least one AI provider API key:
  - Gemini: [Google AI Studio](https://makersuite.google.com/app/apikey)
  - OpenAI: [OpenAI Platform](https://platform.openai.com/api-keys)
  - Claude: [Anthropic Console](https://console.anthropic.com/)

**Important:** API keys must be set as environment variables. Never hardcode them in the properties file.

### Running the Application

1. Clone the repository:
   ```bash
   git clone https://github.com/MA-Husain/ai-email-generator.git
   cd ai-email-generator
   ```

2. Set your API keys as environment variables (at least one required):
   ```bash
   export GEMINI_API_KEY=your-gemini-key-here
   export OPENAI_API_KEY=your-openai-key-here  # Optional
   export CLAUDE_API_KEY=your-claude-key-here  # Optional
   
   # Optional: Set default model
   export AI_DEFAULT_MODEL=GEMINI:gemini-2.0-flash
   ```

3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

The server will start on `http://localhost:8080`

## AI Model Configuration

### Model Specification Format

Models are specified in the format: `PROVIDER:MODEL_NAME`

**Supported Providers and Models:**

| Provider | Model Examples | API Key Required |
|----------|---------------|------------------|
| GEMINI | `gemini-2.0-flash`, `gemini-1.5-pro` | `GEMINI_API_KEY` |
| OPENAI | `gpt-4`, `gpt-3.5-turbo`, `gpt-4-turbo` | `OPENAI_API_KEY` |
| CLAUDE | `claude-3-opus-20240229`, `claude-3-sonnet-20240229` | `CLAUDE_API_KEY` |

### Configuration Options

**Option 1: Use Default Model (Set Once)**
```bash
export AI_DEFAULT_MODEL=GEMINI:gemini-2.0-flash
```
All requests without a `model` field will use this model.

**Option 2: Per-Request Override**
Specify the `model` field in your API request to override the default.

**Option 3: Both**
Set a default for convenience, but override when needed.

## API Endpoints

### 1. Generate Email Template

**POST** `/api/email/generate`

#### Request Body (Using Default Model):
```json
{
  "purpose": "Follow up after job interview",
  "recipientName": "John Smith",
  "tone": "professional"
}
```

#### Request Body (Explicit Model Selection):
```json
{
  "purpose": "Follow up after job interview",
  "recipientName": "John Smith",
  "tone": "professional",
  "model": "OPENAI:gpt-4"
}
```

#### Success Response:
```json
{
  "emailContent": "Subject: Thank You for the Interview Opportunity\n\nDear John Smith,\n\nThank you for taking the time to meet with me...",
  "responseTimeMs": 1523,
  "generatedAt": "2026-01-07T00:30:00"
}
```

### 2. Health Check

**GET** `/api/email/health`

Response:
```
Email Template Generator Service is running!
```

## Example API Requests

### Using Gemini (Default)
```bash
curl -X POST http://localhost:8080/api/email/generate \
  -H "Content-Type: application/json" \
  -d '{
    "purpose": "Thank customer for their purchase",
    "recipientName": "Sarah Johnson",
    "tone": "friendly"
  }'
```

### Using OpenAI GPT-4
```bash
curl -X POST http://localhost:8080/api/email/generate \
  -H "Content-Type: application/json" \
  -d '{
    "purpose": "Apologize for service delay",
    "recipientName": "Michael Chen",
    "tone": "apologetic",
    "model": "OPENAI:gpt-4"
  }'
```

### Using Claude
```bash
curl -X POST http://localhost:8080/api/email/generate \
  -H "Content-Type: application/json" \
  -d '{
    "purpose": "Announce new product feature",
    "recipientName": "Team",
    "tone": "excited",
    "model": "CLAUDE:claude-3-sonnet-20240229"
  }'
```

## Error Handling

### Invalid Model Format (400)
```json
{
  "error": "Invalid Request",
  "message": "Invalid model format. Expected 'PROVIDER:MODEL_NAME', got: INVALID",
  "timestamp": "2026-01-07T00:30:00"
}
```

### Missing API Key (503)
```json
{
  "error": "Service Unavailable",
  "message": "OPENAI_API_KEY environment variable is not set",
  "timestamp": "2026-01-07T00:30:00"
}
```

### Validation Error (400)
```json
{
  "error": "Validation Error",
  "details": {
    "purpose": "Purpose is required",
    "recipientName": "Recipient name is required",
    "tone": "Tone is required"
  },
  "timestamp": "2026-01-07T00:30:00"
}
```

### Rate Limit (429)
```json
{
  "error": "Rate Limit Exceeded",
  "message": "API rate limit exceeded. Please try again in a few minutes.",
  "timestamp": "2026-01-07T00:30:00"
}
```

## AI Prompt Design

The prompt is structured to generate professional email templates:

```
Generate a professional email template with the following details:
- Purpose: {purpose}
- Recipient Name: {recipientName}
- Tone: {tone}

Write a concise, well-formatted email. Include a subject line (prefix with "Subject:") and body.
Keep the email brief but complete. Do not include any placeholders like [Your Name] - leave them as is for the user to fill.
```

### Prompt Design Rationale:

1. **Structured Input** - Clear context (purpose, recipient, tone)
2. **Explicit Instructions** - Requests subject line and body format
3. **Tone Flexibility** - Adapts to any user-specified tone
4. **Practical Output** - Leaves placeholders for personalization
5. **Provider Agnostic** - Works well across Gemini, OpenAI, and Claude

## Architecture: Strategy Pattern

The application uses the **Strategy Pattern** to abstract AI provider implementations:

```
AIProvider (Interface)
├── GeminiProvider
├── OpenAIProvider
└── ClaudeProvider

AIProviderFactory → Creates appropriate provider based on model config
EmailService → Uses factory to get provider, calls generateEmail()
```

**Benefits:**
- ✅ Easy to add new providers
- ✅ Clean separation of concerns
- ✅ Testable with mocks
- ✅ No coupling to specific AI APIs

## Environment Variables

| Variable | Description | Required | Default |
|----------|-------------|----------|---------|
| `AI_DEFAULT_MODEL` | Default model to use | No | `GEMINI:gemini-2.0-flash` |
| `GEMINI_API_KEY` | Gemini API key | If using Gemini | None |
| `OPENAI_API_KEY` | OpenAI API key | If using OpenAI | None |
| `CLAUDE_API_KEY` | Claude API key | If using Claude | None |
| `SERVER_PORT` | Server port | No | 8080 |

## Response Time Logging

Each API call logs the response time and provider used:

```
INFO  c.e.e.service.EmailService : Starting email generation for recipient: John Smith
INFO  c.e.e.service.EmailService : Using default model: GEMINI:gemini-2.0-flash
INFO  c.e.e.service.EmailService : Using provider: Gemini with model: gemini-2.0-flash
INFO  c.e.e.service.EmailService : Email generated successfully using Gemini:gemini-2.0-flash. Response time: 1523 ms
```

## Testing with Different Providers

```bash
# Test with default model (Gemini)
curl -X POST http://localhost:8080/api/email/generate \
  -H "Content-Type: application/json" \
  -d '{"purpose": "Test", "recipientName": "User", "tone": "friendly"}'

# Test with OpenAI
curl -X POST http://localhost:8080/api/email/generate \
  -H "Content-Type: application/json" \
  -d '{"purpose": "Test", "recipientName": "User", "tone": "friendly", "model": "OPENAI:gpt-3.5-turbo"}'

# Test with Claude
curl -X POST http://localhost:8080/api/email/generate \
  -H "Content-Type: application/json" \
  -d '{"purpose": "Test", "recipientName": "User", "tone": "friendly", "model": "CLAUDE:claude-3-sonnet-20240229"}'

# Test validation
curl -X POST http://localhost:8080/api/email/generate \
  -H "Content-Type: application/json" \
  -d '{"purpose": "Test", "recipientName": "User", "tone": "friendly", "model": "INVALID"}'
```

