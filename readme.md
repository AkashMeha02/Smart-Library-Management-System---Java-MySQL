# 📚 Smart Library Management System (Java + MySQL + JDBC)

## 🚀 Overview
The Smart Library Management System is a console-based application built using **Java, JDBC, and MySQL**. It provides a role-based system for **Admin and Students** to manage library operations efficiently such as book management, issue/return tracking, search functionality, and fine calculation.

---

## 🛠️ Tech Stack
- Java (Core Java)
- JDBC (Java Database Connectivity)
- MySQL Database
- OOP Concepts

---

## 🎯 Features

### 👨‍💼 Admin Features
- Admin Login
- Add Books
- View All Books
- Issue Books to Students
- Return Books
- Manage Inventory

### 👨‍🎓 Student Features
- Student Registration
- Student Login
- Search Books by Title/Author

### 📚 System Features
- Book availability tracking
- Automatic quantity update
- Fine calculation for late returns
- Database integration using MySQL

---

## 🗄️ Database Structure

### Books Table
- book_id (Primary Key)
- title
- author
- quantity

### Students Table
- student_id (Primary Key)
- name
- email
- password

### Issued Books Table
- issue_id (Primary Key)
- student_id
- book_id
- issue_date
- return_date

### Admin Table
- admin_id
- username
- password

---

## ⚙️ Setup Instructions

### 1. Clone Repository
```bash
git clone https://github.com/AkashMeha02/Smart-Library-Management-System---Java-MySQL.git