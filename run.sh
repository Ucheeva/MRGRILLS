#!/bin/bash
echo "Compiling MR GRILLS..."
mkdir -p out
javac -d out src/mrgrills/MrGrills.java
if [ $? -ne 0 ]; then
    echo "Compilation failed. Make sure Java JDK is installed."
    exit 1
fi
echo "Running MR GRILLS..."
java -cp out mrgrills.MrGrills
