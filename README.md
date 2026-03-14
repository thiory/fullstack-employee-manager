# Fullstack Employee Manager

**Spring Boot + Angular**

This project is a simple **full-stack employee management application** built with:

* **Backend:** Spring Boot (REST API)
* **Frontend:** Angular
* **Database:** MySQL

The application allows basic **CRUD operations** on employees:

* Create an employee
* Read employees
* Update employee information
* Delete employees

The goal of this project is to practice building a **full-stack architecture** with a REST API and a modern frontend.

---

# Project Structure

```
FullstackEmployeeManager
│
├── EmployeeManager            # Spring Boot backend
│
└── EmployeeManagerFrontApp    # Angular frontend
```

---

# Backend – Spring Boot

The backend exposes a **REST API** for managing employees.

Default server URL:

```
http://localhost:8080
```

Controller base path:

```java
@RequestMapping("/api/employee")
```

Available endpoints:

```
GET    /api/employee/all
GET    /api/employee/find/{id}
POST   /api/employee/add
PUT    /api/employee/update
DELETE /api/employee/delete/{id}
```

Example:

```
http://localhost:8080/api/employee/all
```

Returns a **JSON list of employees**.

---

# Running the Backend

Go to the backend folder:

```bash
cd EmployeeManager
```

Run the Spring Boot application:

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

The API will start on:

```
http://localhost:8080
```

---

# Frontend – Angular

The Angular application provides the **user interface** for interacting with the backend API.

Angular runs on:

```
http://localhost:4200
```

---

# Running the Frontend

Go to the frontend folder:

```bash
cd EmployeeManagerFrontApp
```

Install dependencies:

```bash
npm install
```

Start the Angular development server:

```bash
ng serve
```

Open the application in your browser:

```
http://localhost:4200
```

---

# Communication Between Frontend and Backend

Angular communicates with the backend using **HTTP requests**.

Example from the Angular service:

```ts
private apiServerUrl = 'http://localhost:8080';

this.http.get<Employee[]>(`${this.apiServerUrl}/api/employee/all`)
```

This retrieves the list of employees from the backend API.

---

# CORS Configuration

In the Spring Boot controller:

```java
@CrossOrigin(origins = "http://localhost:4200")
```

This is necessary because:

```
Angular → localhost:4200
Spring Boot → localhost:8080
```

Since they run on **different origins**, the browser blocks requests without CORS configuration.

---

# Development Stack

* Spring Boot
* Angular
* REST API
* MySQL
* Maven
* Node.js

---
