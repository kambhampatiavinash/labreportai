@echo off
echo Starting Spring Boot on port 8081...
set GEMINI_API_KEY=test_key
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
pause
