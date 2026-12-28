# Golden Acres — Application Architecture

Golden Acres is a farmers market e-commerce application
built using the supplied Grocery Store starter project.

## Technology Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT Authentication
- MySQL
- HTML, CSS, and JavaScript
- Insomnia
- JUnit
- Maven

## Application Architecture

```mermaid
flowchart TD
    A[Golden Acres Website] --> C[Spring Security]
    B[Insomnia API Client] --> C
    C --> D[Controllers]
    D --> E[Services]
    E --> F[Repositories]
    F --> G[(MySQL grocerystore)]
```

## Layer Responsibilities

- Controllers handle HTTP requests and responses.
- Services contain application business logic.
- Repositories communicate with the database.
- Models represent application data and database entities.
- Security handles authentication and authorization.

## Entity Relationship Diagram

```mermaid
erDiagram
    USERS ||--o| PROFILES : owns
    USERS ||--o{ SHOPPING_CART : contains
    USERS ||--o{ ORDERS : places
    CATEGORIES ||--o{ PRODUCTS : contains
    PRODUCTS ||--o{ SHOPPING_CART : references
    ORDERS ||--o{ ORDER_LINE_ITEMS : contains
    PRODUCTS ||--o{ ORDER_LINE_ITEMS : references
```

## Database Design

The application retains the instructor's original
grocerystore database schema and its 62 initial products.

## Development Scope

The required scope includes category management,
product bug fixes, authorization, testing, and
documentation.

Optional enhancements include shopping cart management,
customer profiles, checkout, and storefront customization.