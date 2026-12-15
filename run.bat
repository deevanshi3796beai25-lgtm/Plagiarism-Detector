@echo off
cd /d "%~dp0"
javac -d out src\*.java test\*.java || (pause & exit /b 1)
if "%1"=="test" (java -cp "out;lib\*" TestRunner) else if "%1"=="console" (java -cp "out;lib\*" Main) else (start "" http://localhost:8080 & java -cp "out;lib\*" WebServer)
