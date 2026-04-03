# 🏥 Hospital Management System

A backend application built using Spring Boot to manage hospital operations including user authentication, patient profiles, and doctor management with role-based access.

---

## 🚀 Features

* 🔐 JWT-based Authentication (Signup & Login)
* 👤 User → Patient auto-creation
* 🩺 Admin can promote a User to Doctor
* ✏️ Patient profile update system
* 🧾 Clean layered architecture (Controller → Service → Repository)
* 🛡️ Spring Security integration

---

## 🔄 System Flow

1. **User Signup**

   * A new user registers
   * Automatically a **Patient profile is created**

2. **Admin Role**

   * Admin can convert any user into a **Doctor**

3. **Patient**

   * Can update personal details
   * Linked with User account

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Security
* JPA / Hibernate
* MySQL
* Maven

---

## 📁 Project Structure

```text
com.example.hospitalManagementSystem
│
├── controllers      # REST APIs
├── services         # Business logic
├── repository       # Database access
├── entity           # JPA entities
├── DTO              # Request/Response objects
├── security         # JWT & authentication
```

---

## 🔑 Authentication APIs

### Signup

POST /auth/signup

### Login

POST /auth/login

---

## 👤 Patient APIs

* GET /patients
* GET /patients/{id}
* PUT /patients/{id}

---

## 🩺 Doctor APIs

* POST /doctors (Admin only)
* GET /doctors

---

## ⚙️ Setup

```bash
git clone https://github.com/Prathamesh-kadam-0705/Hospital-Management-System.git
cd Hospital-Management-System
mvn spring-boot:run
```

---

## 📌 Current Status

✅ User Authentication
✅ Patient Module
✅ Doctor Module (Admin controlled)
🚧 Appointment System (Pending)
🚧 Role-based Authorization Improvements (Pending)

---

## 🔮 Future Enhancements

* 📅 Appointment booking system
* 🔐 Strict role-based access (ADMIN / DOCTOR / PATIENT)
* 📊 Admin dashboard
* 📄 Swagger API documentation
* 🧪 Unit testing

---

## 👨‍💻 Author

**Prathamesh Kadam**

---

## ⭐ Note

This project is under active development. New features and improvements are being added continuously.
