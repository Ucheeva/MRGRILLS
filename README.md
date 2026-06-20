# 🍖 MR GRILLS Ordering System

A Java console-based food ordering system for MR GRILLS.

---

## 📋 Features

- Customer name welcome screen
- Wallet system with balance tracking
- Wallet top-up (at start and mid-order if funds are low)
- Full menu with 6 items
- Quantity selection with automatic total calculation
- Payment processing with insufficient-funds handling
- Repeat ordering loop

---

## 🚀 How to Run

### Requirements
- Java JDK 8 or higher installed
- [Download Java JDK](https://www.oracle.com/java/technologies/downloads/)

---

### ▶ On Windows
Double-click `run.bat` or open a terminal in this folder and type:
```
run.bat
```

### ▶ On Linux / macOS
Open a terminal in this folder and type:
```bash
chmod +x run.sh
./run.sh
```

---

### ▶ Manual Compile & Run (any OS)
```bash
# 1. Compile
javac -d out src/mrgrills/MrGrills.java

# 2. Run
java -cp out mrgrills.MrGrills
```

---

## 📁 Project Structure

```
MrGrills/
├── src/
│   └── mrgrills/
│       └── MrGrills.java   ← Main source code
├── out/                     ← Compiled .class files (auto-generated)
├── run.sh                   ← Run script for Linux/macOS
├── run.bat                  ← Run script for Windows
└── README.md
```

---

## 🍽 Menu

| Item         | Price  |
|--------------|--------|
| Noodles      | ₦1,500 |
| Bread and Egg| ₦1,000 |
| Shawarma     | ₦3,500 |
| Suya         | ₦500   |
| Chips        | ₦2,000 |
| Drinks       | ₦500   |
