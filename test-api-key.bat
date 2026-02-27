@echo off
echo Testing Gemini API key...
curl -X POST "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.0-pro:generateContent?key=AIzaSyDcCoTWZqW78lJ-7vSQZX5xKGLQ8tqDQOE" ^
-H "Content-Type: application/json" ^
-d "{\"contents\":[{\"parts\":[{\"text\":\"Hello, test message\"}]}]}"

pause
