# Golden Acres Farmers Market

> Fresh from the farm.

![Golden Acres Storefront](docs/screenshots/final/home.png.png)

## About the Project

Golden Acres is a farmers market e-commerce application
developed for my Year Up United Capstone 3 project.

The application was built by extending the supplied Grocery
Store starter project. The original database and product
catalog were retained, while the backend functionality
was improved and the frontend was customized with the
Golden Acres brand.

Customers can browse products, filter by category and price,
manage their shopping carts, update their profiles and
place orders.

Administrators can manage product and category information
through secured REST API endpoints.

## Project Repositories

| Repository | Description |
|------------|-------------|
| [Golden Acres API](https://github.com/user-jn/golden-acres-api) | Spring Boot REST API and database integration |
| [Golden Acres Client](https://github.com/user-jn/golden-acres-client) | HTML, CSS and JavaScript storefront |
| [Project Board](https://github.com/users/user-jn/projects/5/views/1) | Project planning, issues and progress tracking |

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
- MySQL Workbench
- Insomnia
- JUnit
- Mockito
- Git and GitHub
- Mermaid

## Features

### Required Features

- Retrieve all product categories.
- Retrieve individual categories.
- Retrieve products by category.
- Administrator-only category creation, updates and deletion.
- Corrected incomplete product search results.
- Corrected product stock update persistence.
- Role-based authorization.
- Automated unit testing and manual API testing.

### Optional Features

- Persistent shopping carts.
- Add products to a shopping cart.
- Increment existing product quantities.
- Update shopping cart quantities.
- Clear a shopping cart.
- View and update customer profiles.
- Create orders from shopping carts.
- Persist order line items.
- Clear the cart after successful checkout.
- Golden Acres storefront customization.
- Our Story page.

## Application Architecture

Golden Acres follows a layered client-server architecture.

```mermaid
flowchart TD
    A[Golden Acres Client] --> C[Spring Security and JWT]
    B[Insomnia API Tests] --> C
    C --> D[Controllers]
    D <--> E[Services]
    E <--> F[Spring Data JPA Repositories]
    F <--> G[(MySQL grocerystore)]
```

The frontend communicates with the backend through HTTP
requests and JSON responses.

Controllers handle incoming requests and delegate business
logic to service classes. Services work with repositories
to retrieve and persist data.

Separating these responsibilities makes the application
easier to understand, test and maintain.

### Design Documentation

- [Application Architecture and Checkout Workflow](docs/ARCHITECTURE.md)
- [UML Class Diagrams](docs/diagrams/UML.md)
- [Database Entity Relationship Diagram](docs/diagrams/ERD.md)

## Database

The application uses the original grocerystore MySQL
database with 62 initial products across three categories:

- Fresh Produce
- Dairy & Eggs
- Pantry Staples

The database contains seven tables:

| Table | Purpose |
|-------|---------|
| users | User accounts and roles |
| profiles | Customer contact and shipping information |
| categories | Product categories |
| products | Product details, pricing and inventory |
| shopping_cart | Persistent shopping cart items |
| orders | Completed customer orders |
| order_line_items | Individual products within an order |

The original database schema was retained to support
the required and optional capstone functionality.

## API Endpoints

Base URL:

```text
http://localhost:8080
```

### Authentication

| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /register | Public |
| POST | /login | Public |

### Categories

| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /categories | Public |
| GET | /categories/{id} | Public |
| GET | /categories/{id}/products | Public |
| POST | /categories | Admin |
| PUT | /categories/{id} | Admin |
| DELETE | /categories/{id} | Admin |

### Products

| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /products | Public |
| GET | /products/{id} | Public |
| POST | /products | Admin |
| PUT | /products/{id} | Admin |
| DELETE | /products/{id} | Admin |

### Product Search Parameters

| Parameter | Purpose |
|-----------|---------|
| cat | Filter by category ID |
| minPrice | Minimum product price |
| maxPrice | Maximum product price |
| subCategory | Filter by product subcategory |

Example:

```http
GET /products?cat=1&minPrice=2&maxPrice=5
```

### Shopping Cart

| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /cart | Authenticated |
| POST | /cart/products/{id} | Authenticated |
| PUT | /cart/products/{id} | Authenticated |
| DELETE | /cart | Authenticated |

### Customer Profile

| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /profile | Authenticated |
| PUT | /profile | Authenticated |

### Checkout

| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /orders | Authenticated |

The checkout endpoint creates an order using the
authenticated customer's shopping cart and profile.

It saves the order and its line items before clearing
the customer's shopping cart.

## Security

Golden Acres uses Spring Security and JWT authentication
to protect application endpoints.

Public users can browse products and categories.

Authenticated customers can manage their own shopping
carts, view and update their profiles, and place orders.

Administrators have permission to create, update and
delete products and categories.

Database credentials and JWT signing secrets are
configured through environment variables rather than
published in the repository.

## Application Screenshots

### Storefront

![Storefront](docs/screenshots/final/home.png.png)

The Golden Acres storefront allows customers to browse
the product catalog and filter products by category,
price and subcategory.

### Our Story

![Our Story](docs/screenshots/final/our-story-1.png.png)

A customized page introducing the Golden Acres
farmers market concept.

### Shopping Cart

![Shopping Cart](docs/screenshots/final/cart-1.png.png)

Customers can view products in their shopping cart
and proceed to checkout.

### Customer Profile

![Customer Profile](docs/screenshots/final/profile-1.png.png)

Authenticated customers can manage their contact
and shipping information.

## Bug Fixes

### Bug 1 - Incomplete Product Search Results

The original search implementation incorrectly filtered
products based on whether they were featured.

This caused non-featured products to be excluded from
otherwise valid search results.

I removed the unnecessary featured-product filter while
preserving category, price and subcategory filtering.

I also created a regression test using featured and
non-featured products to verify that both could be returned.

### Bug 2 - Product Stock Updates Not Persisting

The original product update method did not copy the
updated stock value onto the existing product entity.

The request appeared successful, but the stock value
stored in the database remained unchanged.

I reproduced the issue using a unit test and corrected
the update method to include the new stock quantity.

![Product Stock Bug Fix](docs/screenshots/final/capstonebugupdatestockfix.png)

## Interesting Piece of Code

One of the most interesting parts of this project was
identifying and fixing the product stock update bug.

Inside ProductService.java, the following logic ensures
that the updated stock quantity is saved:

```java
existing.setStock(product.getStock());

return productRepository.save(existing);
```

The first statement copies the updated stock quantity
from the incoming product into the existing entity.

The second statement saves the updated entity through
the ProductRepository.

Although the change was small, it demonstrated how an
API can return a successful response while still failing
to persist all submitted information.

I used a unit test to reproduce the incorrect behavior
before implementing the fix and verifying the corrected
result.

This helped me understand the importance of testing the
actual persisted data rather than relying only on HTTP
status codes.

### Another Interesting Implementation - Checkout

The checkout service coordinates multiple parts of
the application:

1. Retrieves the authenticated customer's shopping cart.
2. Retrieves the customer's shipping profile.
3. Creates an order.
4. Saves an order line item for each cart product.
5. Clears the shopping cart after successful checkout.

The checkout operation uses transactional service logic
to group related database operations.

This also preserves historical product prices and shipping
information rather than depending only on the customer's
current profile or the product's current price.

![Checkout Verification](docs/screenshots/final/checkout-success.png)

![Database Verification](docs/screenshots/final/checkout-database-verification.png)

## Testing

Testing was performed throughout development rather
than only after the application was completed.

### Automated Java Tests

The test suite covers the following areas:

| Test Class | Purpose |
|------------|---------|
| ProductRepositoryTest | Repository data retrieval |
| ProductSearchTest | Product search regression testing |
| ProductUpdateTest | Product stock update regression testing |
| CategoryServiceTest | Category retrieval and management |
| ShoppingCartServiceTest | Cart retrieval, addition, updates and clearing |
| ProfileServiceTest | Customer profile retrieval and updates |
| OrderServiceTest | Checkout and error handling |

Run all Java tests on Windows:

```powershell
.\mvnw.cmd clean test
```

![Java Test Results](docs/screenshots/final/java-test-results.png.png)

### Insomnia Testing

The supplied Insomnia collection was used to verify:

- User registration and authentication.
- Category retrieval and management.
- Product search and filtering.
- Product stock persistence.
- Administrator permissions.
- Shopping cart persistence and updates.
- Customer profile management.
- Order checkout.

Expected authorization failures were also tested
to confirm that protected operations could not be
performed by unauthorized users.

Additional screenshots are available in the
[testing evidence folder](docs/screenshots/final).

## Getting Started

### Prerequisites

- Java 17 or a compatible supported JDK
- MySQL Server
- MySQL Workbench
- IntelliJ IDEA
- Git
- Insomnia
- A web browser

### 1. Clone the Backend Repository

```bash
git clone https://github.com/user-jn/golden-acres-api.git
cd golden-acres-api
```

### 2. Initialize the Database

Open the following SQL script in MySQL Workbench:

```text
database/create_database_grocerystore.sql
```

Execute the script to create the grocerystore database.

**Warning:** This initialization script drops and recreates
the database. Only run it when setting up a fresh database
or intentionally resetting existing data.

### 3. Configure Environment Variables

Configure the following environment variables for
the Spring Boot application.

| Variable | Example or Purpose |
|----------|--------------------|
| DB_NAME | grocerystore |
| DB_PORT | Your MySQL server port |
| DB_USERNAME | Your MySQL username |
| DB_PASSWORD | Your MySQL password |
| JWT_SECRET | A securely generated Base64 signing secret |

Use your own database credentials and a private signing
secret. Do not commit actual secrets to GitHub.

### 4. Run the Backend

Open the project in IntelliJ IDEA and run:

```text
ECommerceApplication.java
```

The application is available at:

```text
http://localhost:8080
```

### 5. Clone the Frontend

```bash
git clone https://github.com/user-jn/golden-acres-client.git
```

Open the frontend project separately in IntelliJ.

Verify that js/config.js points to:

```javascript
const config = {
    baseUrl: 'http://localhost:8080'
}
```

Open index.html using IntelliJ's local web server.

Alternatively, if Python is installed, run the following
command inside the frontend directory:

```powershell
py -m http.server 5500
```

Open http://localhost:5500 in your browser.

The Spring Boot backend must remain running while
using the storefront.

## Development Process

The project was managed using GitHub Projects,
feature issues, branches, meaningful commits and
pull requests.

My development process followed these steps:

1. Review and understand the requirements.
2. Plan the feature using the project board.
3. Create a dedicated Git branch.
4. Write tests where appropriate.
5. Implement the service-layer logic.
6. Run automated tests.
7. Connect the service to the controller.
8. Verify API behavior using Insomnia.
9. Commit the changes.
10. Push the branch and merge through a pull request.

This process helped me work on individual features
while maintaining a stable main development branch.

![Project Board](docs/screenshots/final/project-board.png.png)

## What I Learned

During this capstone, I improved my understanding of:

- Layered Spring Boot application architecture.
- REST API development.
- Dependency injection.
- Spring Data JPA repositories.
- Database relationships.
- Authentication and authorization.
- Unit testing using JUnit and Mockito.
- API testing using Insomnia.
- Debugging and regression testing.
- Transactional database operations.
- Git branching and pull requests.
- Frontend and backend integration.

One of my biggest takeaways was understanding
why services should be implemented and tested
independently before connecting them to controllers.

This makes it easier to identify problems in business
logic before introducing HTTP requests and frontend
behavior.

## Future Improvements

Potential improvements for future versions include:

1. Inventory validation and stock management.
2. Customer order history.
3. Individual shopping cart item removal.
4. Payment processing.
5. Improved product search and product recommendations.

These features are outside the scope of the current
implementation and have not been presented as completed
functionality.

## Acknowledgments

This project was developed as part of the Year Up United
Software Application Development program.

The original e-commerce starter code, database scripts
and frontend templates were provided through the program.

Golden Acres was developed by extending the supplied
application, implementing the capstone requirements,
fixing existing bugs and personalizing the storefront.