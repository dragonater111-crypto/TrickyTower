@echo off
setlocal
TITLE Tricky Tower - Release Launcher
COLOR 0E

echo ========================================================
echo          TRICKY TOWER - ONE-CLICK LAUNCHER
echo ========================================================
echo.

:: Check if Java JDK (javac) is installed on the player's machine
where javac >nul 2>&1
if %errorlevel% neq 0 (
echo [NOTICE] Java JDK was not found on your system PATH.
echo [FALLBACK] Launching Tricky Tower directly in Standalone Browser Mode...
start "" "index.html"
exit /b 0
)

echo [1/3] Compiling Java classes (Player, Library, Exam, Maze, CoinFlip, Tower, TrickyTower)...
if not exist "bin" mkdir "bin"
javac -d bin *.java
if %errorlevel% neq 0 (
echo [WARNING] Java compilation failed.
echo [FALLBACK] Opening Standalone Browser Mode instead...
start "" "index.html"
pause
exit /b 1
)

echo [2/3] Starting TrickyTower Java Server on http://localhost:8080 ...
echo [3/3] Opening browser automatically. Keep this window open while playing.
echo.
java -cp bin TrickyTower
pause