# 🌐 Microservices — Spring Boot Projects Collection

This repository contains a collection of **Spring Boot Microservices projects** designed to help you understand, build, and scale distributed backend systems.  
Each project inside this repository demonstrates a specific **microservice architecture concept**, such as **service discovery**, **inter-service communication**, **load balancing**, and **scalability** using **Spring Boot 3** and **Spring Cloud Netflix**.

---

## 🧩 What Are Microservices?

**Microservices** are a software architecture pattern in which an application is built as a collection of small, independent services that communicate over APIs.

Each service:
- Is responsible for a specific business capability.
- Can be developed, deployed, and scaled **independently**.
- Interacts with other services via lightweight protocols like **HTTP (REST)** or **messaging queues (Kafka, RabbitMQ)**.

This approach replaces **monolithic architectures**, where all features are tightly coupled in one large codebase.

---

## 🧠 Why Microservices?

| Advantage | Description |
|------------|--------------|
| **Independent Deployment** | Each service can be deployed or updated without affecting others. |
| **Scalability** | Services can scale individually based on their load. |
| **Technology Diversity** | Each service can use a different tech stack if needed. |
| **Fault Isolation** | Failures in one service don’t crash the entire application. |
| **Faster Development** | Teams can work on different services simultaneously. |

Microservices are the foundation of **modern cloud-native applications** used by companies like **Netflix**, **Amazon**, and **Uber**.

---

## ⚙️ Tech Stack Used Across Projects

- ☕ **Java 17+**
- 🧩 **Spring Boot 3+**
- 🌩 **Spring Cloud Netflix (Eureka, Config, Gateway)**
- 🌐 **Spring Web (REST APIs)**
- 📊 **Spring Boot Actuator (Monitoring)**
- 🔁 **Spring Cloud LoadBalancer**
- 🧱 **Maven (Build & Dependency Management)**
- 🧰 **Lombok (Code Simplification)**

---

## 📁 Repository Structure

Each subfolder contains an independent microservices project.

