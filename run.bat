@echo off
echo Compiling MR GRILLS...
if not exist out mkdir out
javac -d out src/mrgrills/MrGrills.java
if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed. Make sure Java JDK is installed.
    pause
    exit /b 1
)
echo Running MR GRILLS...
java -cp out mrgrills.MrGrills
pause
