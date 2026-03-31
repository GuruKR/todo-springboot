# 📝 Todo Spring Boot Application

A simple **CRUD (Create, Read, Update, Delete)** Todo application built using **Spring Boot, Thymeleaf, and MySQL**.

---

## 🚀 Features

* ➕ Add new Todo
* 📋 View all Todos
* ✏️ Update existing Todo
* ❌ Delete Todo
* 💾 Data stored in MySQL database

---

## 🛠️ Tech Stack

* **Java 21**
* **Spring Boot**
* **Spring Data JPA**
* **Thymeleaf**
* **MySQL**
* **Maven**

---

## 📂 Project Structure

```
src/
 ├── main/
 │   ├── java/com/crud/todo/
 │   │   ├── controller
 │   │   ├── service
 │   │   ├── repository
 │   │   ├── model
 │   │   └── exception
 │   └── resources/
 │       ├── templates
 │       └── application.properties
```

---

## ⚙️ Setup Instructions

### 1. Clone the repository

```
git clone https://github.com/GuruKR/todo-springboot.git
```

---

### 2. Configure Database

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/todo
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3. Run the Application

Run this file:

```
ToDoApplication.java
```

---

### 4. Open in Browser

```
http://localhost:8080/
```

---

## 📸 Screenshots
<img width="1092" height="574" alt="Screenshot 2026-03-31 170007" src="https://github.com/user-attachments/assets/18a0e457-f604-4a8b-8e65-691219433ed8" />

<img width="1799" height="897" alt="Screenshot 2026-03-31 170923 - Copy" src="https://github.com/user-attachments/assets/c6c7400b-2bbc-4809-9fd9-59bb6fdcad6e" />
<img width="1799" height="897" alt="Screenshot 2026-03-31 170923 - Copy" src="https://github.com/user-attachments/assets/c6c7400b-2bbc-4809-9fd9-59bb6fdcad6e" />





---

## 💡 Future Improvements

* 🔐 User authentication (login/signup)
* 🔍 Search and filter Todos
* 📱 REST API version
* 🌐 Deploy to cloud (AWS / Render)

---

## 👨‍💻 Author

**Guru**

---

## ⭐ If you like this project

Give it a ⭐ on GitHub!
