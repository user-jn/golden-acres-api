
# Golden Acres Farmers Market

*Fresh from the farm.*

Golden Acres is a full-stack e-commerce application developed
for my Year Up United Java Application Development Capstone 3.

The application allows customers to browse grocery products,
filter search results, manage their shopping carts, update their
profiles, and complete orders. Administrators can manage products
and categories through secured REST API endpoints.

Golden Acres was built using the instructor-provided Grocery Store
starter project and retains its original database schema and
62 initial products.

![Golden Acres Storefront](docs/screenshots/final/home.png.png)

## Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Application Architecture](#application-architecture)
- [Database Design](#database-design)
- [Getting Started](#getting-started)
- [REST API Endpoints](#rest-api-endpoints)
- [Authentication and Authorization](#authentication-and-authorization)
- [Bug Fixes](#bug-fixes)
- [Interesting Code](#interesting-code)
- [Testing](#testing)
- [Screenshots](#screenshots)
- [Project Management](#project-management)
- [Documentation](#documentation)
- [Future Improvements](#future-improvements)
- [Lessons Learned](#lessons-learned)
- [Acknowledgments](#acknowledgments)

## Project Overview

The objective of this project was to complete and improve an
existing Spring Boot REST API while practicing backend development,
database management, testing, security, and version control.

Rather than building an entirely new database, I personalized
the provided Grocery Store application into Golden Acres,
a farmers market-inspired online store.

The project consists of two separate repositories:

- [Golden Acres Backend API](https://github.com/user-jn/golden-acres-api)
- [Golden Acres Frontend](https://github.com/user-jn/golden-acres-client)

## Features

### Customer Features

- Register and log in
- Browse available products
- Browse product categories
- Filter products by category
- Filter products by minimum and maximum price
- Filter products by subcategory
- Add products to a shopping cart
- Update shopping cart quantities
- Clear the shopping cart
- View and update customer profile information
- Complete checkout
- View the Golden Acres Our Story page

### Administrator Features

- Create products
- Update products
- Delete products
- Create categories
- Update categories
- Delete categories

### Security Features

- JWT authentication
- Role-based authorization
- Administrator-only product and category modifications
- Authenticated shopping cart operations
- Authenticated customer profile operations
- Authenticated checkout

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java 17 | Backend programming language |
| Spring Boot | REST API development |
| Spring Data JPA | Database persistence |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| MySQL | Relational database |
| Maven | Dependency management and build automation |
| JUnit | Automated testing |
| Mockito | Service-layer unit testing |
| Insomnia | REST API testing |
| HTML | Website structure |
| CSS | Website styling |
| JavaScript | Frontend functionality |
| Bootstrap | Frontend components |
| Axios | HTTP requests |
| Mustache | Dynamic HTML templates |
| Git and GitHub | Version control and project management |
| IntelliJ IDEA | Development environment |

## Application Architecture

Golden Acres follows a layered architecture that separates
HTTP requests, business logic, database operations, and models.

```mermaid
flowchart TD
    A[Golden Acres Website] --> C[Spring Security]
    B[Insomnia API Client] --> C
    C --> D[Controllers]
    D --> E[Services]
    E --> F[Repositories]
    F --> G[(MySQL Database)]
```

### Layer Responsibilities

| Layer | Responsibility |
| --- | --- |
| Controllers | Handle HTTP requests and responses |
| Services | Implement application business logic |
| Repositories | Retrieve and persist database records |
| Models | Represent application data and entities |
| Security | Handle authentication and authorization |

This separation makes the application easier to maintain,
test, and extend.

## Database Design

The application uses the instructor-provided `grocerystore`
MySQL database.

The original database schema was retained to maintain
compatibility with the starter application.

### Database Tables

| Table | Purpose |
| --- | --- |
| users | Stores customer and administrator accounts |
| profiles | Stores customer contact and shipping information |
| categories | Stores product categories |
| products | Stores product information |
| shopping_cart | Stores customer shopping cart items |
| orders | Stores completed orders |
| order_line_items | Stores individual purchased products |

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

Additional database documentation is available in the
[Entity Relationship Diagram](docs/diagrams/ERD.md).

## Getting Started

### Prerequisites

- Java 17
- MySQL Server
- Git
- IntelliJ IDEA or another Java IDE
- Insomnia
- A web browser

### 1. Clone the Backend

```bash
git clone https://github.com/user-jn/golden-acres-api.git
cd golden-acres-api
```

### 2. Configure the Database

For a new installation, execute the provided SQL script:

```text
database/create_database_grocerystore.sql
```

The script creates the original Grocery Store database and
populates it with starter data.

Warning: The initialization script can recreate the database.
Do not execute it against an existing database containing
information that you want to keep.

### 3. Configure Environment Variables

Configure the environment variables required by
`src/main/resources/application.properties`.

| Variable | Purpose |
| --- | --- |
| DB_NAME | Database name: grocerystore |
| DB_PORT | Local MySQL server port |
| DB_USERNAME | MySQL username |
| DB_PASSWORD | MySQL password |
| JWT_SECRET | Private JWT signing secret |

MySQL credentials and JWT secrets should remain private
and must not be committed to GitHub.

### 4. Run the Backend

Open the project in IntelliJ and run:

```text
ECommerceApplication.java
```

Alternatively, on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The REST API runs at:

```text
http://localhost:8080
```

### 5. Run the Frontend

Clone the frontend repository separately:

```bash
git clone https://github.com/user-jn/golden-acres-client.git
```

Open the frontend project in IntelliJ.

Verify that `js/config.js` points to the running backend API.

Open `index.html` using IntelliJ's browser integration.

Both the backend application and MySQL server must be
running for the website to function correctly.

## REST API Endpoints

### Authentication

| Method | Endpoint | Access |
| --- | --- | --- |
| POST | /register | Public |
| POST | /login | Public |

### Categories

| Method | Endpoint | Access |
| --- | --- | --- |
| GET | /categories | Public |
| GET | /categories/{id} | Public |
| GET | /categories/{id}/products | Public |
| POST | /categories | Admin |
| PUT | /categories/{id} | Admin |
| DELETE | /categories/{id} | Admin |

### Products

| Method | Endpoint | Access |
| --- | --- | --- |
| GET | /products | Public |
| GET | /products/{id} | Public |
| POST | /products | Admin |
| PUT | /products/{id} | Admin |
| DELETE | /products/{id} | Admin |

### Product Search Parameters

| Parameter | Description |
| --- | --- |
| cat | Filter by category ID |
| minPrice | Filter by minimum price |
| maxPrice | Filter by maximum price |
| subCategory | Filter by product subcategory |

Example:

```text
GET /products?cat=1&minPrice=2&maxPrice=10
```

### Shopping Cart

| Method | Endpoint | Access |
| --- | --- | --- |
| GET | /cart | Authenticated |
| POST | /cart/products/{id} | Authenticated |
| PUT | /cart/products/{id} | Authenticated |
| DELETE | /cart | Authenticated |

### Customer Profile

| Method | Endpoint | Access |
| --- | --- | --- |
| GET | /profile | Authenticated |
| PUT | /profile | Authenticated |

### Checkout

| Method | Endpoint | Access |
| --- | --- | --- |
| POST | /orders | Authenticated |

## Authentication and Authorization

Golden Acres uses Spring Security and JSON Web Tokens
to protect application resources.

After logging in, the customer receives a JWT that can
be included in subsequent authenticated requests.

```text
Authorization: Bearer YOUR_TOKEN
```

### HTTP Status Codes

| Status | Meaning |
| --- | --- |
| 200 OK | Request completed successfully |
| 201 Created | Resource created successfully |
| 204 No Content | Successful request without a response body |
| 400 Bad Request | Invalid request |
| 401 Unauthorized | Authentication is required |
| 403 Forbidden | User does not have sufficient permissions |
| 404 Not Found | Requested resource does not exist |

### Authorization Testing

Regular customers are prevented from performing
administrator-only operations.

![Protected Product Creation](docs/screenshots/final/create.protected.png)

![Protected Product Update](docs/screenshots/final/userscantupdate(adminonly).png)

## Bug Fixes

### Bug 1 - Product Search Leaves Products Out

The original product search method included an unnecessary
filter that excluded products that were not marked as featured.

A featured product should be highlighted by the store,
but non-featured products should still appear in search results.

I reproduced the problem using a unit test containing
both a featured and a non-featured product.

After removing the featured filter, the search method
returned products matching the actual search criteria.

### Bug 2 - Product Updates Do Not Fully Save

The original product update method did not copy the new
stock quantity into the existing product.

As a result, an administrator could submit an updated stock
quantity without the change being saved.

The solution was to update the existing product's stock
before saving it through the repository.

```java
existing.setStock(product.getStock());

return productRepository.save(existing);
```

A unit test was created to verify that the stock quantity
changed from 100 to 77 while preserving the original product ID.

#### Before the Fix

![Product Stock Bug](docs/screenshots/final/capstonebugProductStock.png)

#### After the Fix

![Product Stock Fix](docs/screenshots/final/capstonebugupdatestockfix.png)

## Interesting Code

### Dynamic Product Filtering

One of the most interesting parts of the project was
implementing product filtering using Java Streams.

```java
public List<Product> search(
        Integer categoryId,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String subCategory)
{
    List<Product> products = categoryId != null
            ? productRepository.findByCategoryId(categoryId)
            : productRepository.findAll();

    return products.stream()
            .filter(p -> minPrice == null
                    || p.getPrice().compareTo(minPrice) >= 0)
            .filter(p -> maxPrice == null
                    || p.getPrice().compareTo(maxPrice) <= 0)
            .filter(p -> subCategory == null
                    || subCategory.equalsIgnoreCase(p.getSubCategory()))
            .toList();
}
```

This method supports multiple optional search filters.

If a customer does not provide a filter, that condition
does not restrict the search results.

For example, a customer can search by category, price range,
subcategory, or a combination of these options.

I found this interesting because a single method can support
different customer searches without creating a separate
method for every possible combination of filters.

### Transactional Checkout

Checkout was another important part of the project because
it involves multiple related database operations.

The checkout process:

1. Retrieves the authenticated customer's shopping cart.
2. Verifies that the shopping cart is not empty.
3. Retrieves the customer's profile.
4. Creates an order containing shipping information.
5. Saves the individual order line items.
6. Clears the shopping cart.
7. Returns the completed order.

```mermaid
flowchart TD
    A[Customer Checkout] --> B[Retrieve Shopping Cart]
    B --> C{Cart Empty?}
    C -->|Yes| D[Reject Checkout]
    C -->|No| E[Retrieve Customer Profile]
    E --> F[Create Order]
    F --> G[Save Order Line Items]
    G --> H[Clear Shopping Cart]
    H --> I[Return Completed Order]
```

The checkout service uses Spring's transactional support
to keep related database operations together.

Order line items preserve the purchase price, and the order
preserves the customer's shipping information at checkout.

This allows an order to retain its original information
even if products or customer profiles are updated later.

## Testing

Testing was performed throughout development rather than
only after implementing the application.

### Automated Testing

The project uses JUnit and Mockito to test
repository and service behavior.

Tests cover:

- Product search
- Product stock updates
- Category retrieval
- Category management
- Shopping cart retrieval
- Adding shopping cart items
- Updating shopping cart quantities
- Clearing shopping carts
- Customer profile retrieval
- Customer profile updates
- Successful checkout
- Empty cart checkout
- Missing customer profiles
- Checkout save failures

To run the automated tests on Windows:

```powershell
.\mvnw.cmd clean test
```

![Automated Java Tests](docs/screenshots/final/java-test-results.png.png)

### REST API Testing

Insomnia was used to verify HTTP requests, response bodies,
status codes, authentication, and authorization.

Testing included both successful requests and requests
that were expected to fail.

![Get All Categories](docs/screenshots/final/get-all-categories.png)

![Products By Category](docs/screenshots/final/products-by-category.png)

![Category Not Found](docs/screenshots/final/categories-not-found.png)

### Database Verification

MySQL Workbench was used to confirm that application
operations persisted the expected database records.

![Checkout Database Verification](docs/screenshots/final/checkout-database-verification.png)

## Screenshots

### Golden Acres Storefront

![Storefront](docs/screenshots/final/home.png.png)

### Our Story

The Our Story page introduces the Golden Acres brand
and its farmers market theme.

![Our Story](docs/screenshots/final/our-story-1.png.png)

![Our Story Continued](docs/screenshots/final/our-story-2.png.png)

### Shopping Cart

Customers can add products and manage quantities
before completing checkout.

![Shopping Cart](docs/screenshots/final/cart-1.png.png)

![Shopping Cart Continued](docs/screenshots/final/cart-2-.png.png)

### Customer Profile

Customers can manage their personal contact
and shipping information.

![Customer Profile](docs/screenshots/final/profile-1.png.png)

![Customer Profile Continued](docs/screenshots/final/profile-2.png.png)

### Successful Checkout

![Checkout API Success](docs/screenshots/final/checkout-success.png)

![Shopping Cart After Checkout](docs/screenshots/final/cart-success-clear.png.png)

## Project Management

GitHub Projects was used to organize development into
individual tasks, track progress, and manage project issues.

Development followed a feature-branch workflow:

1. Identify the requirement or problem.
2. Create a GitHub issue.
3. Create a dedicated branch.
4. Write tests where appropriate.
5. Implement the functionality.
6. Verify the implementation.
7. Commit and push the changes.
8. Create and merge a pull request.

### Project Issues

| Issue | Task |
| --- | --- |
| #1 | Fix incomplete product search |
| #2 | Fix product stock updates |
| #3 | Initial project setup |
| #4 | Implement category retrieval |
| #5 | Implement administrator category management |
| #6 | Customize Golden Acres branding |
| #7 | Implement shopping cart retrieval and addition |
| #8 | Implement shopping cart updates and clearing |
| #9 | Implement customer profile management |
| #10 | Implement order checkout |
| #11 | Final project documentation |

[View the Golden Acres Project Board](https://github.com/users/user-jn/projects/5/views/1)

![GitHub Project Board](docs/screenshots/final/project-board.png.png)

## Documentation

Additional technical documentation is available below:

- [Application Architecture](docs/ARCHITECTURE.md)
- [UML Class Diagram](docs/diagrams/UML.md)
- [Entity Relationship Diagram](docs/diagrams/ERD.md)
- [Requirements Checklist and Future Improvements](docs/REQUIREMENTS.md)
- [OpenAPI Specification](openapi.yaml)
- [Project Screenshots](docs/screenshots/final)

## Future Improvements

The following features are proposed for future versions
of Golden Acres.

| Priority | Improvement |
| --- | --- |
| 1 | Inventory validation and automatic stock deduction |
| 2 | Customer order history |
| 3 | Individual shopping cart item removal |
| 4 | Payment processing |
| 5 | Keyword searching, sorting, and pagination |

These improvements have not been implemented and are
outside the current project scope.

Additional implementation details and prioritization
are available in the
[Requirements Checklist](docs/REQUIREMENTS.md).

### Current Limitations

- Checkout does not process real payments.
- Inventory is not automatically deducted during checkout.
- Advanced concurrent inventory and cart operations
  are not implemented.
- Customer order history is not currently available.

## Lessons Learned

Throughout this project, I developed a better understanding
of how the different layers of a full-stack application
work together.

One of the most important lessons was building and testing
the service layer before connecting it to the controller.

Since the controller depends on the service, verifying the
business logic first helped me identify problems before
testing the HTTP endpoints.

I also learned how to reproduce bugs using automated tests,
implement targeted fixes, and verify that existing
functionality continued to work.

Using GitHub issues, feature branches, meaningful commits,
and pull requests helped me break a larger application
into smaller and more manageable development tasks.

This project strengthened my understanding of:

- REST API development
- Layered application architecture
- Dependency injection
- Java Streams
- Database relationships
- Spring Data JPA
- Authentication and authorization
- Unit testing
- Transactional database operations
- Git and GitHub workflows

## Acknowledgments

This project was developed as part of the Year Up United
Java Application Development program.

The original Grocery Store starter application, database
scripts, and Insomnia testing collection were provided
by the instructor.

Golden Acres builds upon that foundation through bug fixes,
additional backend functionality, frontend customization,
testing, and project documentation.

---

**Golden Acres Farmers Market**

*Fresh from the farm.*
