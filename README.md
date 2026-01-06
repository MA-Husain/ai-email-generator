# AI-Powered Email Template Generator

A Spring Boot microservice that generates customer-friendly email templates using Google's Gemini AI.

## Features

- REST API for generating email templates
- AI-powered content generation using Gemini API
- Response time logging for AI calls
- Input validation
- Modular architecture with clean separation of concerns

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Google Gemini AI API
- Maven

## Project Structure

```
email-template-generator/
├── src/main/java/com/example/emailgenerator/
│   ├── EmailGeneratorApplication.java    # Main application class
│   ├── controller/
│   │   └── EmailController.java          # REST API endpoints
│   ├── service/
│   │   └── EmailService.java             # Business logic & AI integration
│   ├── dto/
│   │   ├── EmailRequest.java             # Request DTO
│   │   └── EmailResponse.java            # Response DTO
│   ├── config/
│   │   └── GeminiConfig.java             # API configuration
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
- Gemini API key (get one from [Google AI Studio](https://makersuite.google.com/app/apikey))

**Important:** The API key must be set as an environment variable. Never hardcode it in the properties file.

### Running the Application

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/email-template-generator.git
   cd email-template-generator
   ```

2. Set your Gemini API key as an environment variable:
   ```bash
   export GEMINI_API_KEY=your-api-key-here
   ```

3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

The server will start on `http://localhost:8080`

## API Endpoints

### 1. Generate Email Template

**POST** `/api/email/generate`

Request Body:
```json
{
  "purpose": "Follow up after job interview",
  "recipientName": "John Smith",
  "tone": "professional"
}
```

**Sample Response (Success):**
```json
{
  "emailContent": "Subject: Thank You for the Interview Opportunity\n\nDear John Smith,\n\nThank you for taking the time to meet with me today to discuss the [Job Title] position at [Company Name]. I truly enjoyed learning more about the role and your team.\n\nOur conversation reinforced my enthusiasm for the opportunity, and I am confident that my skills and experience align well with your needs. I was particularly excited to hear about [specific project or aspect discussed].\n\nPlease don't hesitate to reach out if you require any additional information from me. I look forward to hearing from you soon.\n\nSincerely,\n[Your Name]",
  "responseTimeMs": 1523,
  "generatedAt": "2026-01-06T18:30:00"
}
```

### 2. Health Check

**GET** `/api/email/health`

Response:
```
Email Template Generator Service is running!
```

## Input Validation

All fields in the request are required. If any field is empty, you'll receive a validation error:

```json
{
  "error": "Validation Error",
  "details": {
    "purpose": "Purpose is required",
    "recipientName": "Recipient name is required",
    "tone": "Tone is required"
  },
  "timestamp": "2026-01-06T18:30:00"
}
```

## Error Handling

### Rate Limit Error (429)
```json
{
  "error": "Rate Limit Exceeded",
  "message": "API rate limit exceeded. Please try again in a few minutes.",
  "timestamp": "2026-01-06T18:30:00"
}
```

## AI Prompt Design

The AI prompt is structured to generate professional email templates:

```
Generate a professional email template with the following details:
- Purpose: {purpose}
- Recipient Name: {recipientName}
- Tone: {tone}

Write a concise, well-formatted email. Include a subject line (prefix with "Subject:") and body.
Keep the email brief but complete. Do not include any placeholders like [Your Name] - leave them as is for the user to fill.
```

This prompt design:
1. **Clear Structure**: Provides all necessary context in a structured format
2. **Specific Instructions**: Asks for subject line and body explicitly
3. **Tone Guidance**: Incorporates the user's desired tone
4. **Placeholder Handling**: Instructs AI to leave placeholders for personalization
5. **Brevity**: Requests concise output to avoid overly long emails

## Testing with cURL

```bash
# Health check
curl http://localhost:8080/api/email/health

# Generate email template
curl -X POST http://localhost:8080/api/email/generate \
  -H "Content-Type: application/json" \
  -d '{
    "purpose": "Follow up after job interview",
    "recipientName": "John Smith",
    "tone": "professional"
  }'
```

## Testing with Postman

1. Import the endpoint: `POST http://localhost:8080/api/email/generate`
2. Set Headers: `Content-Type: application/json`
3. Set Body (raw JSON):
   ```json
   {
     "purpose": "Thank customer for their purchase",
     "recipientName": "Jane Doe",
     "tone": "friendly"
   }
   ```
4. Send the request

## Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `GEMINI_API_KEY` | Your Gemini API key | Required |
| `SERVER_PORT` | Server port | 8080 |

## Response Time Logging

Each API call logs the response time for AI generation:

```
INFO  c.e.e.service.EmailService : Starting email generation for recipient: John Smith
INFO  c.e.e.service.EmailService : Email generated successfully. Response time: 1523 ms
```

## License

MIT License

