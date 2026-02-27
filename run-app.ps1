$env:GEMINI_API_KEY = "test_key_placeholder"
Write-Host "Starting Spring Boot Application..."
Write-Host "API Key: $env:GEMINI_API_KEY"
java -jar target/lab-report-analyzer-1.0.0.jar
Write-Host "Application stopped."
