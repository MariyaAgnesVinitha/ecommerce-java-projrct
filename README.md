# 🛒 E-Commerce Management System

A Java-based console application that simulates a real-world e-commerce platform with user authentication, product management, cart functionality, and order processing using a layered architecture connected to MySQL.

---

## 🚀 Project Overview

This project is designed using a modular and scalable architecture to simulate a simplified online shopping system. It follows the MVC-inspired structure to separate business logic, data handling, and user interaction.

The system supports:
- Secure user authentication
- Product browsing and selection
- Cart management
- Order placement and tracking

---

## 🏗️ System Architecture

The system is built using a layered approach:

- **Presentation Layer** – Handles user input/output (Console UI)
- **Controller Layer** – Processes user requests and coordinates operations
- **Service Layer** – Contains business logic
- **Data Access Layer** – Manages database operations using JDBC
- **Database Layer** – MySQL database for persistent storage

---

## 📊 Architecture Diagram

![System Architecture](assets/ecommerce-diagram.png)

---

## ⚙️ Tech Stack

- **Programming Language:** Java
- **Database:** MySQL
- **Connectivity:** JDBC
- **Architecture Style:** Layered / MVC-inspired
- **IDE:** VS Code / IntelliJ IDEA

---

## ✨ Key Features

- User Registration & Login System
- Role-based Access (Admin / User)
- Product Catalog Management
- Add to Cart & Quantity Update
- Order Placement System
- Database-driven persistence

---

## 🧩 Modules Breakdown

### 👤 User Module
Handles user registration, login authentication, and session flow.

### 📦 Product Module
Manages product listing, retrieval, and display.

### 🛒 Cart Module
Allows users to add, update, and remove products.

### 📑 Order Module
Processes final orders and stores transaction details.

### 🗄️ Database Module
Handles all CRUD operations using JDBC connection to MySQL.

---

## 🗃️ Database Schema

- users (id, username, password, role)
- products (product_id, name, price, stock)
- cart (cart_id, user_id, product_id, quantity)
- orders (order_id, user_id, total_price, status)

---

## ▶️ How to Run the Project

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/ECommerceSystem.git