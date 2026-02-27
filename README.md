# Lab Report Analyzer

A Spring Boot application that analyzes medical lab reports using Google AI Gemini and LangChain4j.

## Features

- PDF lab report processing using Apache PDFBox
- AI-powered analysis with Google AI Gemini
- RESTful API for lab report analysis
- CORS support for web applications
- Structured JSON output with biomarkers and insights

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Google AI Gemini API key

## Setup

1. **Get Google AI Gemini API Key**
   - Visit [Google AI Studio](https://ai.google.dev/gemini-api/docs/api-key)
   - Create a free API key

2. **Set Environment Variable**
   ```bash
   export GEMINI_API_KEY=your_api_key_here
   ```
   Or set it in your IDE environment variables.

3. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

## API Usage

### Analyze Lab Report

**Endpoint:** `POST /api/analyze`

**Request:**
- Content-Type: `multipart/form-data`
- Parameter: `file` (PDF lab report)

**Example using curl:**
```bash
curl -X POST \
  http://localhost:8080/api/analyze \
  -H 'Content-Type: multipart/form-data' \
  -F 'file=@/path/to/lab-report.pdf'
```

**Response Format:**
```json
{
  "summary": "Overall lab report summary",
  "status": "Normal",
  "biomarkers": [
    {
      "name": "Glucose",
      "value": "95",
      "unit": "mg/dL",
      "flag": "Normal",
      "insight": "Your glucose level is within the normal range."
    }
  ]
}
```

## Configuration

The application uses the following configuration in `application.properties`:

```properties
langchain4j.google-ai.gemini.api-key=${GEMINI_API_KEY}
langchain4j.google-ai.gemini.model-name=gemini-1.5-flash
server.port=8080
```

## Project Structure

```
src/main/java/com/labpulse/
├── LabReportAnalyzerApplication.java  # Main application class
├── config/
│   ├── CorsConfig.java              # CORS configuration
│   └── LangChain4jConfig.java       # LangChain4j configuration
├── controller/
│   └── LabController.java           # REST API controller
├── model/
│   ├── Biomarker.java               # Biomarker data model
│   └── LabReportResponse.java       # Response data model
└── service/
    └── MedicalAnalyzer.java         # AI service interface
```

## Dependencies

- Spring Boot Web
- LangChain4j Core
- LangChain4j Google AI Gemini
- Apache PDFBox
- Spring Boot Test

## License

This project is for educational and demonstration purposes.
