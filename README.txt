============================
   MR GRILLS Ordering System
============================

HOW TO RUN
----------

WINDOWS:
  1. Double-click run.bat
     OR open Command Prompt in this folder and type: run.bat

MAC / LINUX:
  1. Open Terminal in this folder and type: bash run.sh

REQUIREMENTS:
  - Java JDK 8 or higher must be installed.
  - Download from: https://www.oracle.com/java/technologies/downloads/

PROJECT STRUCTURE:
  MrGrills/
  ├── src/
  │   └── mrgrills/
  │       └── MrGrills.java   <- Source code
  ├── out/                    <- Compiled class files (created on first run)
  ├── run.bat                 <- Windows launcher
  ├── run.sh                  <- Mac/Linux launcher
  └── README.txt              <- This file

FEATURES:
  - Customer name entry
  - Wallet balance management (deposit / top-up)
  - Full menu with 6 items
  - Automatic total calculation
  - Insufficient balance top-up flow
  - Multiple orders per session
