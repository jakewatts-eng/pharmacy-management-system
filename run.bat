@echo off
rem Build and run the Pharmacy Management System on Windows. Requires a JDK (17 or newer).
cd /d "%~dp0"
if exist out rmdir /s /q out
mkdir out
dir /s /b src\*.java > sources.txt
javac --release 17 -encoding UTF-8 -cp "lib/*" -d out @sources.txt
del sources.txt
java -cp "out;lib/*" main.PharmacySystemMain
