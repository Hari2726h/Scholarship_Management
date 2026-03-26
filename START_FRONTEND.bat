@echo off
echo ========================================
echo   Frontend Startup Script
echo ========================================
echo.

set PROJECT_DIR=%~dp0
cd /d "%PROJECT_DIR%scholarship-portal-frontend"

echo Installing dependencies (if needed)...
if not exist "node_modules" (
    echo Running npm install...
    call npm install
) else (
    echo Dependencies already installed.
)

echo.
echo Starting React Development Server...
echo Frontend will open at: http://localhost:3000
echo.
echo Press Ctrl+C to stop the server.
echo.

call npm start

pause
