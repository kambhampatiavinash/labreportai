@echo off
echo Starting Spring Boot Application...
set GEMINI_API_KEY=test_key
start "Spring Boot" cmd /k "mvn spring-boot:run"
echo Waiting for server to start...
timeout /t 15 /nobreak > nul
echo Opening browser...
start http://localhost:8080
echo Done! Check if the browser opened to http://localhost:8080
pause
