@echo off
REM Compilation script for VirtualVista
echo Compiling VirtualVista...
if not exist bin mkdir bin
javac -d bin src/virtualvista/model/*.java src/virtualvista/util/*.java src/virtualvista/repository/*.java src/virtualvista/service/*.java src/virtualvista/app/*.java
if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] Compilation finished without errors.
) else (
    echo [ERROR] Compilation failed.
)
pause
