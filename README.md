# 🚀 Sporty Group Aviation API (Basic Auth + Feign + Rate Limiting + Swagger)

This project is a **secure and scalable Spring Boot REST API** that includes:

✅ Basic Authentication (Spring Security)  
✅ Feign Client for inter-service communication  
✅ Rate Limiting (Resilience4j)  
✅ Swagger / OpenAPI Documentation

---

## 📦 Tech Stack

| Feature         | Technology |
|----------------|---------|
| Framework      | Spring Boot |
| Security       | Spring Security (Basic Auth) |
| HTTP Client    | OpenFeign |
| Rate Limiting  | Resilience4j |
| Documentation  | Swagger UI |
| Build Tool     | Maven |

---

## 🔐 Authentication

The API is protected with **Basic Authentication**.

| Username | Password |
|----------|----------|
| `SportyGroupAdmin`  | `password123` |

Example authenticated request:

```bash
curl -u SportyGroupAdmin:password123 http://localhost:8080/api/v1/airport?airportCode=KATL
```

## Swagger UI

The swagger ui and url's are kept unprotected, so that developers will be able to test api's without any issue now.
Later swagger ui will also be authenticated.

URL:
http://localhost:8080/swagger-ui/index.html

## Application run instructions

1) Go to the project folder
2) Build the project using : mvn clean install
3) Run the application using: java -jar ./target/SportyGroupAviation-0.0.1-SNAPSHOT.jar
4) Go to http://localhost:8080/swagger-ui/index.html to execute apis. OR
5) In CMD, Trigger the following command:  curl -u SportyGroupAdmin:password123 http://localhost:8080/api/v1/airport?airportCode=KATL



