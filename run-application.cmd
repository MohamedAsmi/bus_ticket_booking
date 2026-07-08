@echo off
setlocal

pushd "%~dp0"

where javac >nul 2>nul
if errorlevel 1 (
    echo Java JDK was not found. Please install a JDK and make sure javac is available in PATH.
    pause
    popd
    exit /b 1
)

where java >nul 2>nul
if errorlevel 1 (
    echo Java was not found. Please install Java and make sure java is available in PATH.
    pause
    popd
    exit /b 1
)

if not exist out mkdir out

echo Compiling Bus Ticket Booking Counter System...
javac -source 8 -target 8 -d out src\*.java
if errorlevel 1 (
    echo.
    echo Compilation failed.
    pause
    popd
    exit /b 1
)

echo.
echo Starting application...
echo.
java -cp out K2534814BusTicketApp

echo.
pause
popd
