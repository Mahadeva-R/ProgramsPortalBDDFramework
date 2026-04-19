# 📌 Programs Portal BDD Framework

This project is a **Behavior-Driven Development (BDD) automation framework** built using Cucumber, Selenium, and TestNG.

It automates **CRUD operations (Create, Read, Update, Delete)** on the Programs Portal application and validates data across multiple layers:

* 🌐 UI Validation (Selenium WebDriver)
* 🔗 API Validation (REST Assured)

---

## 🛠 Tech Stack

* Java
* Selenium WebDriver
* Cucumber (BDD)
* TestNG
* REST Assured
* MySQL
* WebDriverManager
* Extent Reports
* Maven

---

## 🏗 Framework Architecture

The framework follows best practices:

* Page Object Model (POM)
* BDD with Cucumber Feature files
* TestNG runner for execution
* Data-driven testing using DataTables

### 📁 Project Structure

```
src/
 ├── test/java
 │   ├── stepdefinitions
 │   ├── pageObjects
 │   ├── testrunner
 │   └── utilities
 ├── test/resources
 │   └── Features
 └── testReport
```

---

## 🧪 Test Scenarios Covered

### ✅ Create

* Add new participant
* Validate success message
* Verify data in UI, API

### 🔍 Read

* Search participant by email
* Validate UI data
* Cross-check with API

### ✏️ Update

* Modify participant details
* Validate updated data across all layers

### ❌ Delete

* Delete participant
* Verify deletion in UI, API

---

## 👤 Author

**Mahadeva R**

---
