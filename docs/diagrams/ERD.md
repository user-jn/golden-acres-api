# Golden Acres - Entity Relationship Diagram

Golden Acres uses a MySQL relational database named
grocerystore.

The original database schema was retained throughout the
capstone to support both the required and optional features.

## Database ERD

```mermaid
erDiagram

    USERS {
        int user_id PK
        varchar username
        varchar hashed_password
        varchar role
    }

    PROFILES {
        int user_id PK, FK
        varchar first_name
        varchar last_name
        varchar phone
        varchar email
        varchar address
        varchar city
        varchar state
        varchar zip
    }

    CATEGORIES {
        int category_id PK
        varchar name
        text description
    }

    PRODUCTS {
        int product_id PK
        varchar name
        decimal price
        int category_id FK
        text description
        varchar subcategory
        varchar image_url
        int stock
        boolean featured
    }

    SHOPPING_CART {
        int cart_item_id PK
        int user_id FK
        int product_id FK
        int quantity
    }

    ORDERS {
        int order_id PK
        int user_id FK
        datetime date
        varchar address
        varchar city
        varchar state
        varchar zip
        decimal shipping_amount
    }

    ORDER_LINE_ITEMS {
        int order_line_item_id PK
        int order_id FK
        int product_id FK
        decimal sales_price
        int quantity
        decimal discount
    }

    USERS ||--o| PROFILES : owns
    USERS ||--o{ SHOPPING_CART : owns
    USERS ||--o{ ORDERS : places

    CATEGORIES ||--o{ PRODUCTS : contains

    PRODUCTS ||--o{ SHOPPING_CART : appears_in

    ORDERS ||--o{ ORDER_LINE_ITEMS : contains

    PRODUCTS ||--o{ ORDER_LINE_ITEMS : appears_in
```

## Table Responsibilities

| Table | Responsibility |
|-------|----------------|
| users | Stores registered accounts, hashed passwords and roles |
| profiles | Stores customer contact and shipping information |
| categories | Organizes products into categories |
| products | Stores product details, pricing and stock |
| shopping_cart | Persists customer shopping cart items |
| orders | Stores completed orders and shipping information |
| order_line_items | Stores products, quantities and prices for each order |

## Database Relationships

### Users and Profiles

One user can have one profile.

The user_id column in profiles acts as both a primary
key and a foreign key referencing users.

The database allows a user without a profile, but the
application creates a profile during user registration.

### Categories and Products

One category can contain multiple products.

Each product belongs to one category through category_id.

### Users and Shopping Cart

One user can have multiple shopping cart records.

Each shopping cart record references one product and
stores its quantity.

A composite unique constraint on user_id and product_id
prevents duplicate rows for the same product in a
customer's shopping cart.

### Users and Orders

One user can place multiple orders.

Each order belongs to one registered user.

### Orders and Order Line Items

One order can contain multiple order line items.

Every order line item references an order and a product.

Checkout creates an order with its associated line items
before clearing the customer's shopping cart.

## Database Design Decisions

### Persistent Shopping Carts

Shopping cart items are stored in MySQL rather than only
in browser memory. Customers can retrieve their saved
shopping carts when they log in again.

### Historical Order Pricing

The sales_price field in order_line_items preserves
the price recorded at the time of checkout.

Later changes to a product's current price do not change
the saved sales price of an existing order.

### Shipping Information

The orders table stores a copy of the customer's shipping
information at checkout.

Updating a customer profile does not overwrite shipping
information stored on previous orders.

### Monetary Values

Prices, shipping amounts and discounts use the MySQL
DECIMAL(10,2) data type.

Java uses BigDecimal to represent monetary values.

### Authentication

Passwords are stored as hashes rather than plaintext.

The role column distinguishes regular customers from
administrators.

### Original Database Schema

The existing database schema was sufficient for the
required and optional capstone features.

No additional database tables were necessary.