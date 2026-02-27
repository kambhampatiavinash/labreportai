@echo off
echo Testing if application is running...
curl -s http://localhost:8080/actuator/health
if %errorlevel% equ 0 (
    echo Application is running!
    echo Testing text endpoint...
    curl -X POST http://localhost:8080/api/analyze/text -H "Content-Type: text/plain" -d "Glucose: 95 mg/dL"
) else (
    echo Application is NOT running on port 8080
    echo Please start the application first with: mvn spring-boot:run
)
pause
