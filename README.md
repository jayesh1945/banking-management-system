# 🏦 Banking Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-Database-blue?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![Status](https://img.shields.io/badge/Project-Completed-success?style=for-the-badge)

---

## 📌 About the Project

A **console-based banking system** built using **Java and JDBC** that simulates real-world banking operations such as account creation, transactions, and user authentication.

This project focuses on **transaction safety using commit & rollback**, **database interaction using JDBC**, and **structured exception handling with logging**, making it a strong foundation for backend development.

---

## ✨ Features

- 👤 User Registration & Login
- 🏦 Open Bank Account
- 💰 Credit Money
- 💸 Debit Money
- 🔁 Transfer Money between accounts
- 📊 Balance Inquiry
- 🔒 Security PIN verification
- 🔄 Transaction handling using commit & rollback
- ⚠️ Exception handling with logging  


---

## 🛠️ Tech Stack

- Java
- JDBC (Java Database Connectivity)
- MySQL
- Console-based UI

---

## 🧠 Key Concepts Used

- Object-Oriented Programming (OOP)
- JDBC API (database connectivity)
- PreparedStatement (prevents SQL injection)
- Transaction Management (commit & rollback)
- Exception Handling & Logging

---

## 🗂️ Project Structure

```
Banking-System/
│
├── BankingApp.java        # Entry point (main class)
├── User.java              # Handles user registration & login
├── Accounts.java          # Manages account creation
├── AccountManager.java    # Handles transactions (credit, debit, transfer)
├── README.md
└── .gitignore
```

---

---

## ⚙️ Setup & Installation

### 1️⃣ Clone the Repository

```
git clone https://github.com/jayesh1945/banking-management-system.git
```

---

### 2️⃣ Create MySQL Database

```sql
CREATE DATABASE banking_system;
```

---

### 3️⃣ Create Tables

#### Users Table
```sql
CREATE TABLE users (
    full_name VARCHAR(100),
    email VARCHAR(100) PRIMARY KEY,
    password VARCHAR(100)
);
```

#### Accounts Table
```sql
CREATE TABLE accounts (
    account_number BIGINT PRIMARY KEY,
    full_name VARCHAR(100),
    email VARCHAR(100),
    balance DOUBLE,
    security_pin VARCHAR(10)
);
```

---

### 4️⃣ Configure Database

Update credentials in `BankingApp.java`:

```java
private static final String url ="jdbc:mysql://localhost:3306/banking_system";
private static final String username = "root";
private static final String password ="YOUR_PASSWORD";
```

---

### 5️⃣ Run the Application

```
javac BankingApp.java
java BankingApp
```

---

## 👨‍💻 Author

**Jayesh Jadhav**

---