@echo off
echo ========================================
echo FitNexus AI - Quick Start Script
echo ========================================
echo.

echo Checking Java version...
java -version 2>nul
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17+ and add to PATH
    pause
    exit /b 1
)

echo Checking Maven...
mvn -version 2>nul
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven 3.6+ and add to PATH
    echo See SETUP.md for installation instructions
    pause
    exit /b 1
)

echo.
echo Building project...
call mvn clean install
if %errorlevel% neq 0 (
    echo ERROR: Build failed
    pause
    exit /b 1
)

echo.
echo Starting FitNexus AI...
echo Application will be available at: http://localhost:8080/api/v1
echo Press Ctrl+C to stop the application
echo.

call mvn spring-boot:run

pause
