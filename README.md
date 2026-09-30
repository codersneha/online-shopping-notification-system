# 🔔 Online Shopping Notification System

A Spring Boot backend where customers subscribe to product categories and get emailed when a product's price changes. It's built around the **Observer design pattern**.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat&logo=springboot&logoColor=white)

## How it works
- `Product` is the **observable** (`IObservable`) and `Customer` is the **observer** (`IObserver`)
- A customer subscribes to a `CategoryType`
- When a product's price is updated, every subscriber to that category is notified through `EmailService` (Spring Mail)

## API
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/customers` | Register a customer |
| `GET` | `/customers`, `/customers/{id}` | List / get customers |
| `POST` | `/customers/subscribe` | Subscribe to a category |
| `POST` | `/customers/unsubscribe` | Unsubscribe from a category |
| `POST` | `/products` | Add a product |
| `GET` | `/products`, `/products/{id}` | List / get products |
| `PATCH` | `/products/{id}` | Update price → triggers notifications |

## Tech
Spring Boot · Spring Mail · Lombok · Maven · Repository + Service layering

## Run locally
```bash
# configure SMTP settings in src/main/resources/application.yml
./mvnw spring-boot:run
```
