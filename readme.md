# Library API - Assumptions

This document outlines the assumptions made during the development of the Library API, as some requirements were open to interpretation.

---

## Functional Assumptions

1. **Borrowing Rules**
   - A borrower can borrow **multiple books**.
   - A **single book (by ID)** can only be borrowed by **one borrower at a time**.
   - When a book is returned, it becomes available to any borrower.

2. **ISBN Logic**
   - **Multiple copies** of books with the same ISBN are allowed (each has a unique ID).
   - If the same ISBN is used, the **title and author must match**.
   - ISBN is used to group book types but not to uniquely identify a copy.

3. **Book Identification**
   - The system distinguishes books using a **unique `id`** (primary key), not ISBN.
   - Each book entry is treated as an individual physical copy.

4. **Borrower**
   - Email is treated as **unique**.
   - Validation is applied to enforce valid email formats and non-empty names.

5. **Database**
   - **H2 in-memory database** is used for simplicity and fast testing.
   - No external database setup required.
   - Suitable for demonstration and development, not for production.

6. **Security / Authentication**
   - No authentication or authorization is implemented — the API is open.
   - Assumed out of scope for this task.

7. **Time Constraints**
   - No support for borrow durations, due dates, or overdue logic.
   - No reservation or waitlisting mechanism.

8. **DTOs**
   - DTOs are not used in this implementation.
   - Entities are used directly in request/response bodies for simplicity.

---

## Technical Stack

- Java 17
- Spring Boot 3.2.4
- Spring Data JPA
- H2 Database
- Swagger (springdoc-openapi)
- Maven

---

## API Endpoints (Summary)

| Endpoint                          | Description                    |
|----------------------------------|--------------------------------|
| POST `/api/borrowers`            | Register new borrower          |
| POST `/api/books`                | Register new book              |
| GET `/api/books`                 | List all books                 |
| POST `/api/books/{id}/borrow`    | Borrow a book by ID            |
| POST `/api/books/{id}/return`    | Return a borrowed book         |

---

## Testing

Use Swagger UI at:  
`http://localhost:8080/swagger-ui.html` or  
`http://localhost:8080/swagger-ui/index.html`

---

