# ⚡ ElectroCat – Electricity Billing System

ElectroCat is a **Spring Boot–based Electricity Billing System** designed to manage customers, generate bills, track bill history, and handle payments through a simple web interface.

---

## 🚀 Features

- Add new customers
- View customer details
- Generate and pay electricity bills
- View bill history
- Delete customers
- Clean UI with HTML, CSS, and JavaScript
- REST-based backend using Spring Boot

---

## 🛠 Tech Stack

### Backend
- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Maven

### Frontend
- HTML
- CSS
- JavaScript

### Database
- PostgreSQL / H2 (configurable)

---

## 📁 Project Structure

electricity-billing-system

├── src/main/java/com/electricity/billing

│   ├── controller

│   ├── service

│   ├── repository

│   ├── model

│   └── config

├── src/main/resources

│   ├── static

│   │   ├── add-customer.html

│   │   ├── bill-history.html

│   │   ├── customer-details.html

│   │   ├── dashboard.html

│   │   ├── delete-customer.html

│   │   ├── pay-bill.html

│   │   ├── index.html
│   │   ├── style.css

│   │   └── script.js

│   └── application.properties

├── pom.xml

└── README.md


---

## ▶️ How to Run the Project

1. Clone the repository:
   ```bash
   git clone https://github.com/vidya-manti23/ElectroCat.git

2. Open the project in Spring Tool Suite / IntelliJ
3. Configure database in application.properties
4. Run:
mvn spring-boot:run
5. Open browser:
http://localhost:8080


