@echo off
echo Starting Kotlin To-Do List Application...
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java 8 or higher
    pause
    exit /b 1
)

REM Check if Gradle wrapper exists
if not exist "gradlew.bat" (
    echo Error: Gradle wrapper not found
    echo Please run: gradle wrapper
    pause
    exit /b 1
)

REM Run the application
echo Building and running the application...
gradlew.bat run

pause 