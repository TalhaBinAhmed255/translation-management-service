[README.md](https://github.com/user-attachments/files/23217570/README.md)
#Translation Management Service

A lightweight, API-driven service built to manage and deliver translations for multiple locales with high performance and scalability.


#Objective
This project was developed as part of a coding assessment to evaluate the ability to write *clean, scalable, and secure code* with a focus on *performance* and *best practices*.


# Key Features

- **Multi-Locale Support** — Manage translations for multiple languages (e.g., `en`, `fr`, `es`) and easily extend to new locales.
- **Tag-Based Organization** — Tag translations for contextual grouping such as `mobile`, `desktop`, etc.
- **CRUD Endpoints** — Create, update, view, and search translations by **tag**, **key**, or **content**.
- **JSON Export API** — Provides up-to-date translations for frontend frameworks (e.g., Vue.js, React) through a JSON endpoint.
- **Performance Optimized** — All endpoints respond within *<200ms*, and the JSON export endpoint handles *100k+ records* efficiently in *<500ms*. (Without Authentication)
- **Token-Based Authentication** — Secure all API endpoints using a token mechanism.
- **Bulk Data Dumper** — Easily populate the database with *100k+ test records* for scalability testing.


#Design & Architecture

- **Clean Architecture** with layered design (Controller → Service → Repository).
- Follows **SOLID** design principles.
- Adheres to **PSR-12** coding standards (for PHP equivalent) or **Spring Boot Java best practices**.
- Uses **optimized SQL queries** and indexes for efficient lookups.
- Stateless REST APIs for scalability and performance.


#Tech Stack

| Layer | Technology                             |
|-------|----------------------------------------|
| Backend | Spring Boot (Java)                     |
| Database | SQL                                    |
| Authentication | Token-Based Auth (JWT or Custom Token) |
| Data Access | JPA / Hibernate                        |
| Build Tool | Maven                                  |
| API Testing | Postman / Swagger UI                   |

#For Database Optimization .I have created below indexes
- CREATE INDEX idx_locale_tag ON translations (locale, tags);
- CREATE INDEX idx_translation_locale ON translations (locale);
- CREATE INDEX idx_translation_tag ON translations (tags);
- CREATE INDEX idx_translation_key ON translations (translation_key);
- CREATE INDEX idx_translation_text ON translations (text);
- CREATE INDEX idx_translations_export ON translations (locale, translation_key, text);


#Getting Started

#Clone the repository
```bash
git clone https://github.com/TalhaBinAhmed255/translation-management-service/.git
cd translation-management-service
