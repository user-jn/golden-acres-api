# Golden Acres - UML Class Diagrams

The application uses a layered Spring Boot architecture
with controllers, services, repositories and models.

These diagrams focus on the core application classes,
selected methods and important class relationships.

## 1. Layered Class Diagram

```mermaid
classDiagram
    direction TB

    class AuthenticationController {
        +login()
        +register()
    }

    class CategoriesController {
        +getAll()
        +getById()
        +getProductsById()
        +addCategory()
        +updateCategory()
        +deleteCategory()
    }

    class ProductsController {
        +search()
        +getById()
        +addProduct()
        +updateProduct()
        +deleteProduct()
    }

    class ShoppingCartController {
        +getCart()
    }

    class ProfileController {
        +getProfile()
        +updateProfile()
    }

    class OrdersController {
        +checkout()
    }

    class CategoryService {
        +getAllCategories()
        +getById()
        +create()
        +update()
        +delete()
    }

    class ProductService {
        +search()
        +listByCategoryId()
        +getById()
        +create()
        +update()
        +delete()
    }

    class ShoppingCartService {
        +getByUserId()
        +addProduct()
        +updateQuantity()
        +clearCart()
    }

    class ProfileService {
        +create()
        +getByUserId()
        +update()
    }

    class OrderService {
        +checkout()
    }

    class UserService {
        +getByUserName()
        +getUserById()
        +exists()
        +create()
    }

    class CategoryRepository {
        <<interface>>
    }

    class ProductRepository {
        <<interface>>
    }

    class ShoppingCartRepository {
        <<interface>>
    }

    class ProfileRepository {
        <<interface>>
    }

    class OrderRepository {
        <<interface>>
    }

    class OrderLineItemRepository {
        <<interface>>
    }

    class UserRepository {
        <<interface>>
    }

    AuthenticationController --> UserService
    AuthenticationController --> ProfileService

    CategoriesController --> CategoryService
    CategoriesController --> ProductService

    ProductsController --> ProductService

    ShoppingCartController --> ShoppingCartService
    ShoppingCartController --> UserService

    ProfileController --> ProfileService
    ProfileController --> UserService

    OrdersController --> OrderService
    OrdersController --> UserService

    CategoryService --> CategoryRepository
    ProductService --> ProductRepository

    ShoppingCartService --> ShoppingCartRepository
    ShoppingCartService --> ProductService

    ProfileService --> ProfileRepository
    UserService --> UserRepository

    OrderService --> OrderRepository
    OrderService --> OrderLineItemRepository
    OrderService --> ShoppingCartService
    OrderService --> ProfileService
```

## 2. Domain Class Diagram

```mermaid
classDiagram
    direction TB

    class Category {
        -int categoryId
        -String name
        -String description
    }

    class Product {
        -int productId
        -String name
        -BigDecimal price
        -int categoryId
        -String description
        -String subCategory
        -int stock
        -boolean isFeatured
        -String imageUrl
    }

    class User {
        -int id
        -String username
        -String password
        -String role
        +getId()
        +getUsername()
    }

    class Profile {
        -int userId
        -String firstName
        -String lastName
        -String phone
        -String email
        -String address
        -String city
        -String state
        -String zip
    }

    class CartItem {
        -int cartItemId
        -int userId
        -int productId
        -int quantity
    }

    class ShoppingCart {
        -Map items
        +getItems()
        +contains()
        +add()
        +get()
        +getTotal()
    }

    class ShoppingCartItem {
        -Product product
        -int quantity
        -BigDecimal discountPercent
        +getProductId()
        +getLineTotal()
    }

    class Order {
        +getOrderId()
        +getUserId()
        +getAddress()
        +getLineItems()
        +addLineItem()
    }

    class OrderLineItem {
        +getProductId()
        +getQuantity()
        +getSalesPrice()
    }

    Product ..> Category : categoryId

    Profile ..> User : userId

    CartItem ..> User : userId
    CartItem ..> Product : productId

    ShoppingCart "1" *-- "0..*" ShoppingCartItem : contains
    ShoppingCartItem --> Product : references

    Order ..> User : userId
    Order "1" o-- "0..*" OrderLineItem : contains
    OrderLineItem ..> Product : productId
```

## 3. Security Class Relationships

```mermaid
classDiagram
    direction TB

    class WebSecurityConfig
    class JWTFilter
    class TokenProvider
    class UserModelDetailsService
    class JwtAuthenticationEntryPoint
    class JwtAccessDeniedHandler
    class AuthenticationController
    class UserRepository

    WebSecurityConfig --> TokenProvider
    WebSecurityConfig --> JWTFilter
    WebSecurityConfig --> JwtAuthenticationEntryPoint
    WebSecurityConfig --> JwtAccessDeniedHandler

    JWTFilter --> TokenProvider

    AuthenticationController --> TokenProvider

    UserModelDetailsService --> UserRepository
```

## Design Explanation

### Controllers

Controllers expose REST endpoints and delegate
operations to the appropriate service.

### Services

Services implement business logic and coordinate
repository operations.

OrderService also depends on ShoppingCartService
and ProfileService to complete checkout.

### Repositories

Repository interfaces extend Spring Data JPA functionality
to retrieve and persist database entities.

### Models

The domain includes both persistent entities and
application response models.

CartItem represents a persisted shopping cart row,
while ShoppingCart and ShoppingCartItem represent
the shopping cart returned by the API.

### Security

The security classes support JWT authentication,
user identity retrieval and authorization error handling.

### Relationships

- Solid arrows represent class-level associations
  or dependencies.
- Dashed arrows in the domain diagram represent
  logical relationships through identifiers rather
  than direct Java object references.
- Diamonds represent whole-part relationships.

The diagrams intentionally omit constructors, standard
getters and setters, inherited repository methods,
authentication DTOs and other supporting implementation
details to remain readable.