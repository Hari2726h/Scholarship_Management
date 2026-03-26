@echo off
echo ========================================
echo   Python Scraper Script
echo ========================================
echo.

set PROJECT_DIR=%~dp0
cd /d "%PROJECT_DIR%scholarship-scraper"

REM Check if .env file exists
if not exist ".env" (
    echo ERROR: .env file not found!
    echo.
    echo Please create .env file with your database credentials:
    echo.
    echo DB_HOST=localhost
    echo DB_PORT=3306
    echo DB_USER=root
    echo DB_PASSWORD=your_password_here
    echo DB_NAME=scholarship_db
    echo.
    pause
    exit /b 1
)

echo Installing Python dependencies...
pip install -r requirements.txt

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Failed to install dependencies!
    pause
    exit /b 1
)

echo.
echo Starting Scholarship Scraper...
echo Sources: Buddy4Study, NSP, Vidya Lakshmi
echo.

python scraper.py

echo.
echo Scraping completed!
echo.
pause
