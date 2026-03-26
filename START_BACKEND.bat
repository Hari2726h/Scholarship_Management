@echo off
echo ========================================
echo   Scholarship Management System
echo   Enterprise Edition - Startup Script
echo ========================================
echo.

REM Set project directory
set PROJECT_DIR=%~dp0
cd /d "%PROJECT_DIR%"

echo [1/4] Building Backend...
echo.
cd "%PROJECT_DIR%Scholarship_Portal_for_Students-main"
call mvn clean package -Dmaven.test.skip=true

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Backend build failed!
    echo Please check the error messages above.
    pause
    exit /b 1
)

echo.
echo ========================================
echo   BUILD SUCCESSFUL!
echo ========================================
echo.
echo JAR Location: %PROJECT_DIR%Scholarship_Portal_for_Students-main\target\scholarshipportal-0.0.1-SNAPSHOT.jar
echo.
echo.
echo [2/4] Starting Backend Server...
echo Backend will run on: http://localhost:8080
echo.
echo Press Ctrl+C to stop the server when you're done testing.
echo.

REM Start backend in current window
java -jar "%PROJECT_DIR%Scholarship_Portal_for_Students-main\target\scholarshipportal-0.0.1-SNAPSHOT.jar"

pause
