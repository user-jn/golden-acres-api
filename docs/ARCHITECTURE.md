# Golden Acres - Application Architecture

Golden Acres is a farmers market e-commerce application
built using the supplied Grocery Store starter project.

The application follows a layered client-server architecture,
with separate frontend and backend GitHub repositories.

## Technology Stack

### Backend

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Security
- JWT Authentication
- MySQL
- Maven

### Frontend

- HTML
- CSS
- JavaScript
- Bootstrap
- Axios
- Mustache

### Development and Testing

- IntelliJ IDEA
- Git and GitHub
- GitHub Projects
- Insomnia
- JUnit
- Mockito
- MySQL Workbench

## Application Architecture

```mermaid
flowchart TD

    A["Golden Acres Client<br/>HTML, CSS, JavaScript"]
    B["Insomnia<br/>REST API Testing"]

    subgraph API["Golden Acres REST API"]

        C["Spring Security<br/>JWT Authentication and Authorization"]

        D["Controller Layer<br/>Authentication, Categories, Products,<br/>Shopping Cart, Profile, Orders"]

        E["Service Layer<br/>Business Logic and Validation"]

        F["Repository Layer<br/>Spring Data JPA and Hibernate"]

        M["Models<br/>JPA Entities and Response Models"]

        C --> D
        D <--> E
        E <--> F
        F -. Entity Mapping .-> M

    end

    G[("MySQL - grocerystore")]

    A <-->|HTTP and JSON| C
    B <-->|HTTP and JSON| C
    F <-->|Database Operations| G

    style A fill:#294C36,color:#FFFFFF,stroke:#D5AD50
    style D fill:#294C36,color:#FFFFFF
    style G fill:#F6F0E3,color:#294C36,stroke:#79553D
```

## Layer Responsibilities

| Layer | Responsibility |
|-------|----------------|
| Frontend | Displays products and handles customer interactions |
| Security | Authentication and role-based authorization |
| Controllers | Receive HTTP requests and return responses |
| Services | Manage business logic and validation |
| Repositories | Perform database operations |
| Models | Represent application data and database entities |
| Database | Persist application information |

## Service Layer Design

The application separates business logic from its
HTTP endpoints.

Services are implemented and tested independently before
being connected to controllers. This helps verify business
logic without requiring a running web server.

Constructor dependency injection is used to provide
services and repositories to the classes that need them.

## Checkout Workflow

```mermaid
sequenceDiagram

    actor Customer
    participant Client as Golden Acres Website
    participant Security as Spring Security
    participant Controller as OrdersController
    participant Service as OrderService
    participant Cart as ShoppingCartService
    participant Profile as ProfileService
    participant Repo as Order Repositories
    participant DB as MySQL

    Customer->>Client: Place Order
    Client->>Security: POST /orders with JWT
    Security->>Controller: Authenticated Request
    Controller->>Service: Checkout Current User

    Service->>Cart: Retrieve Shopping Cart
    Cart-->>Service: Cart Items

    Service->>Profile: Retrieve Customer Profile
    Profile-->>Service: Shipping Information

    Service->>Repo: Save Order
    Repo->>DB: Insert Order

    loop Each Cart Item
        Service->>Repo: Save Order Line Item
        Repo->>DB: Insert Order Line Item
    end

    Service->>Cart: Clear Shopping Cart
    Service-->>Controller: Created Order
    Controller-->>Client: 201 Created
    Client-->>Customer: Order Confirmation
```

Checkout uses transactional service logic to group
the related database operations.

Order line items preserve the product price at the time
of checkout. Orders also preserve the customer's shipping
information.

## Entity Relationship Diagram

```mermaid
erDiagram

    USERS ||--o| PROFILES : owns
    USERS ||--o{ SHOPPING_CART : owns
    USERS ||--o{ ORDERS : places

    CATEGORIES ||--o{ PRODUCTS : contains

    PRODUCTS ||--o{ SHOPPING_CART : appears_in

    ORDERS ||--o{ ORDER_LINE_ITEMS : contains

    PRODUCTS ||--o{ ORDER_LINE_ITEMS : appears_in
```

## Database Design

The application retains the instructor's original
grocerystore database schema and its 62 initial products.

The database contains seven tables:

- users
- profiles
- categories
- products
- shopping_cart
- orders
- order_line_items

The existing database schema supports both the required
functionality and the optional shopping cart, profile
and checkout features.

## Security Design

- Public users can browse products and categories.
- Authenticated customers can manage their own shopping cart.
- Authenticated customers can view and update their profile.
- Authenticated customers can place orders.
- Administrators can create, update and delete products
  and categories.

Database credentials and JWT signing secrets are supplied
through environment variables.

## Development Scope

### Required Features

- Category management
- Product search bug fix
- Product stock update bug fix
- Authorization
- Unit testing
- API testing
- Project documentation

### Optional Features

- Persistent shopping cart
- Shopping cart quantity updates
- Shopping cart clearing
- Customer profile management
- Order checkout
- Golden Acres storefront customization
- Our Story page

## Design Decisions

- Separate frontend and backend repositories.
- Preserve the instructor's existing database schema.
- Use layered architecture to separate responsibilities.
- Use constructor dependency injection.
- Use transactional checkout.
- Test business logic before connecting HTTP endpoints.
- Avoid adding unrelated features outside the capstone scope.