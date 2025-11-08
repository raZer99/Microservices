# 🌍 Spring Boot Microservices Demo

This repository demonstrates a **basic Spring Boot Microservices architecture** using:
- **Eureka Server** (Service Registry)
- **User Service** (User data provider)
- **Order Service** (Order data + REST call to User Service)

It’s a hands-on beginner-friendly setup that helps you understand **how independent microservices discover, communicate, and scale** dynamically — similar to real-world systems used by **Netflix, Uber, and Amazon**.

---

## 🧩 Project Overview

### 🏗️ Architecture Components

| Service | Port | Role | Description |
|----------|------|------|-------------|
| **Eureka Server** | `8761` | Service Registry | Centralized registry where all services register themselves for discovery |
| **User Service** | `8081` | Provider | Provides static user information |
| **Order Service** | `8082` | Consumer | Fetches order data and communicates with User Service using REST |

---

### 🔁 How It Works

1. **Eureka Server** starts first — acts as the central registry.
2. **User Service** registers itself with Eureka.
3. **Order Service** registers itself with Eureka.
4. When a user requests `/orders/{id}`:
    - The **Order Service** calls the **User Service** via REST API (either by host or via Eureka discovery).
    - Combines both **Order + User** data into one response.

---

## 🧠 Why This Project Matters

| Concept | Real-World Value |
|----------|------------------|
| **Service Discovery** | Dynamic scaling without hardcoded IPs |
| **Independent Services** | Easier deployment, fault isolation |
| **REST Communication** | Lightweight, stateless microservice interaction |
| **Load Balancing (optional)** | Distributed traffic between instances |
| **Scalability** | Easily extendable for new microservices or events |

---

## ⚙️ Tech Stack

- **Java 17+**
- **Spring Boot 3+**
- **Spring Cloud Netflix Eureka**
- **Spring Web**
- **Spring Boot Actuator**
- **Spring Cloud LoadBalancer** (optional)
- **Lombok**
- **Maven**

---

## 🏗️ Project Structure

