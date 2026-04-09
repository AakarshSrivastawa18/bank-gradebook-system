# Bank & Gradebook System

Two complete Java business applications with interactive web frontends and integrated machine learning analytics — all built from scratch with zero external dependencies.

---

## Table of Contents

- [Overview](#overview)
- [Project 1: Bank Account Management System](#project-1-bank-account-management-system)
- [Project 2: Student Gradebook System](#project-2-student-gradebook-system)
- [ML Analytics Engine](#ml-analytics-engine)
- [Project Structure](#project-structure)
- [How to Run](#how-to-run)
- [Design Patterns](#design-patterns)
- [Tech Stack](#tech-stack)

---

## Overview

This repository contains two independent business applications demonstrating object-oriented design, SOLID principles, and real-world domain logic:

| Project | Domain | Backend | Frontend | ML Models |
|---------|--------|---------|----------|-----------|
| **Bank Account Management** | Banking & Finance | Java | HTML/CSS/JS | 3 models |
| **Student Gradebook** | Education & Grading | Java | HTML/CSS/JS | 3 models |

Both projects feature:
- Full Java backend with business logic
- Interactive web frontend mirroring the Java logic in JavaScript
- Vanilla JS machine learning models (Neural Network, Regression, Anomaly Detection)

---

## Project 1: Bank Account Management System

A comprehensive banking system supporting multiple account types with transaction processing, fee structures, and interest calculations.

### Features

- **Account Management** — Open/close Checking and Savings accounts
- **Transactions** — Deposits, withdrawals, and account-to-account transfers
- **Business Rules**:
  - Checking: 10 free transactions/month, $2.50 fee after
  - Savings: $100 minimum balance, 2% monthly interest, max 5 withdrawals/month
- **Monthly Statements** — Formatted account statements with full transaction history
- **Interest Processing** — Automatic 2% monthly interest for savings accounts

### Backend Classes

```
com.bank/
├── BankDemo.java                    # Demo with 30+ transactions
├── model/
│   ├── Account.java                 # Abstract base class
│   ├── AccountType.java             # CHECKING, SAVINGS enum
│   ├── CheckingAccount.java         # Fee-based transactions
│   ├── SavingsAccount.java          # Interest-bearing with limits
│   ├── Transaction.java             # Immutable transaction record
│   ├── TransactionStatus.java       # SUCCESS, FAILED enum
│   └── TransactionType.java         # DEPOSIT, WITHDRAWAL, TRANSFER enum
└── service/
    ├── Bank.java                    # Main service layer (factory, transfers, statements)
    └── InterestBearing.java         # Interface for interest calculation
```

### ML Features (Frontend)

| Model | Algorithm | Purpose |
|-------|-----------|---------|
| **Fraud Detection** | Neural Network + Z-Score Anomaly Detection | Scores each transaction for fraud risk using a 5-input NN and statistical anomaly scoring |
| **Spending Forecast** | Linear Regression (OLS) | Predicts future balance trends with R² confidence scoring and 5-step forecast |
| **Account Health** | Weighted Multi-Factor Scoring | Rates accounts on 5 factors: balance stability, activity, success rate, growth trend, fee efficiency |

---

## Project 2: Student Gradebook System

An academic grading system that tracks student assignments across weighted categories and calculates final grades and GPAs.

### Features

- **Student Management** — Add students, enroll in courses
- **Assignment Tracking** — Add assignments with points earned/possible across categories
- **Weighted Grading**:
  - Homework: 20%
  - Quizzes: 20%
  - Midterm: 25%
  - Final Exam: 35%
- **Smart Weight Redistribution** — Missing categories are excluded and weights redistributed proportionally
- **GPA Calculation** — Cumulative GPA weighted by credit hours (A=4.0, B=3.0, C=2.0, D=1.0, F=0.0)
- **Formatted Transcripts** — Complete academic transcript generation

### Backend Classes

```
com.gradebook/
├── GradeBookDemo.java               # Demo with 3 students, 8 courses, 40+ assignments
├── model/
│   ├── Assignment.java              # Name, points, category
│   ├── Course.java                  # Weighted grade calculation
│   ├── GradingCategory.java         # HOMEWORK, QUIZZES, MIDTERM, FINAL_EXAM enum
│   └── Student.java                 # Student with course enrollment
└── service/
    └── GradeBook.java               # Service layer (enrollment, grades, GPA, transcripts)
```

### ML Features (Frontend)

| Model | Algorithm | Purpose |
|-------|-----------|---------|
| **Grade Predictor** | Neural Network (4-8-6-1) | Predicts final grades from HW/Quiz/Midterm scores, includes a What-If simulator |
| **At-Risk Detection** | Multi-Factor Risk Scoring + Trend Analysis | Identifies students likely to fail, detects declining performance trends |
| **AI Study Planner** | Gap Analysis + Linear Regression | Analyzes weak categories, calculates improvement potential, generates prioritized study recommendations |

---

## ML Analytics Engine

All ML models are implemented from scratch in vanilla JavaScript — no external libraries.

### Neural Network
- Feedforward architecture with configurable layers
- Backpropagation training with gradient descent
- He weight initialization for stable training
- Sigmoid activation functions

### Linear Regression
- Ordinary Least Squares (OLS)
- R² score for model fit evaluation
- Trend prediction and forecasting

### Anomaly Detector
- Z-score based statistical analysis
- Configurable anomaly threshold
- Real-time transaction scoring

---

## Project Structure

```
.
├── README.md
├── src/
│   └── main/java/
│       ├── com/bank/                # Bank Account Management System (Java)
│       │   ├── BankDemo.java
│       │   ├── model/               # Account, Transaction, CheckingAccount, SavingsAccount
│       │   └── service/             # Bank service, InterestBearing interface
│       └── com/gradebook/           # Student Gradebook System (Java)
│           ├── GradeBookDemo.java
│           ├── model/               # Assignment, Course, Student, GradingCategory
│           └── service/             # GradeBook service
└── frontend/
    ├── index.html                   # Landing page
    ├── bank.html                    # Bank frontend + ML analytics
    └── gradebook.html               # Gradebook frontend + ML analytics
```

---

## How to Run

### Frontend (Web UI + ML)

No build tools, no server, no dependencies needed — just open in a browser:

```bash
open frontend/index.html
```

Or open `frontend/bank.html` or `frontend/gradebook.html` directly.

### Java Backend

Run the demo classes in any Java IDE (IntelliJ, Eclipse, VS Code):

```bash
# Bank demo
javac -d out src/main/java/com/bank/**/*.java src/main/java/com/bank/*.java
java -cp out com.bank.BankDemo

# Gradebook demo
javac -d out src/main/java/com/gradebook/**/*.java src/main/java/com/gradebook/*.java
java -cp out com.gradebook.GradeBookDemo
```

---

## Design Patterns

| Pattern | Usage |
|---------|-------|
| **Abstract Base Class** | `Account` hierarchy with polymorphic validation |
| **Factory Method** | `Bank.openAccount()` creates the correct account type |
| **Strategy Pattern** | Different withdrawal/fee rules per account type |
| **Interface Segregation** | `InterestBearing` interface for savings-specific behavior |
| **Immutable Objects** | `Transaction` records cannot be modified after creation |
| **Single Responsibility** | Each class has one focused purpose |

---

## Tech Stack

| Layer | Technology |
|-------|------------|
| Backend | Java (OOP, Collections, Enums) |
| Frontend | HTML5, CSS3, Vanilla JavaScript |
| ML Engine | Custom Neural Network, Linear Regression, Anomaly Detection (JS) |
| Build | None required (standalone files) |

---

## Author

**Aakarsh Srivastava**

Built with Java, JavaScript, and machine learning from scratch.
