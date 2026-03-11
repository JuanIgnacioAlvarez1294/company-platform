# 🏗️ Company Platform – Microservices Architecture (B2B)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)

Plataforma empresarial basada en una **arquitectura de microservicios** escalable. Este proyecto demuestra la implementación de patrones de diseño distribuidos, seguridad centralizada y contenedores.

---

## 🚀 Arquitectura del Sistema
El sistema utiliza **Spring Cloud** para gestionar la complejidad de la red y la comunicación entre servicios.

### Componentes de Infraestructura
* **Discovery Server (Eureka):** Registro y localización dinámica de servicios.
* **API Gateway:** Punto de entrada único que gestiona el ruteo y la seguridad con JWT.
* **Auth Service:** Gestión de autenticación y generación de tokens de seguridad.
* **User Service:** Microservicio dedicado a la lógica de usuarios y estadísticas.

---

## 🗺️ Roadmap Profesional

| Fase | Descripción Técnica | Estado |
| :--- | :--- | :--- |
| **Fase 1: Infraestructura** | Configuración de Eureka Server y API Gateway con Spring Cloud. | ✅ Completado |
| **Fase 2: Seguridad** | Implementación de **JWT** y comunicación segura entre servicios. | ✅ Completado |
| **Fase 3: Contenerización** | Creación de imágenes Docker y orquestación con Docker Compose. | ✅ Completado |
| **Fase 4: Frontend** | Desarrollo de interfaz administrativa con **React** y **Tailwind**. | 🛠️ En Proceso |
| **Fase 5: Mensajería** | Integración de **Apache Kafka** para comunicación asíncrona. | 🚀 Próximamente |

> **Autor:** [Juan Ignacio Alvarez](https://www.linkedin.com/in/juanignacio-tech) | *Licenciado en Informática*

---

## 🛠️ Tecnologías y Herramientas
* **Backend:** Java 17, Spring Boot 3, Spring Cloud.
* **Seguridad:** JSON Web Tokens (JWT).
* **Infraestructura:** Docker & Docker Compose.
* **Bases de Datos:** PostgreSQL / MySQL.

---

## 🐳 Ejecución con Docker
Para levantar todo el ecosistema de servicios:
```bash
docker-compose up --build
