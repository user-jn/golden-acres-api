
# Golden Acres - Capstone Requirements

## Project Overview

Golden Acres is a farmers market e-commerce application built
using the instructor-provided Grocery Store starter project.

The application retains the original database schema and
62 initial products while introducing a personalized storefront
and implementing the required and optional backend features.

## Project Planning

- [x] Initialize the Spring Boot project
- [x] Configure the MySQL database
- [x] Configure database credentials and JWT authentication
- [x] Create a GitHub repository
- [x] Create a GitHub project board
- [x] Organize development using GitHub issues
- [x] Use feature branches and meaningful commits
- [x] Use pull requests to integrate changes
- [x] Create application architecture documentation
- [x] Create UML and entity relationship diagrams

## Phase 1 - Categories (Required)

- [x] Retrieve all categories
- [x] Retrieve a category by ID
- [x] Retrieve products belonging to a category
- [x] Create categories as an administrator
- [x] Update categories as an administrator
- [x] Delete categories as an administrator
- [x] Restrict category modifications to administrators
- [x] Handle nonexistent categories

## Phase 2 - Product Bug Fixes (Required)

### Bug 1: Incomplete Product Search

The original search functionality excluded products that
were not marked as featured.

- [x] Reproduce the issue with a unit test
- [x] Remove the unnecessary featured-product filter
- [x] Verify category filtering
- [x] Verify minimum and maximum price filtering
- [x] Verify subcategory filtering
- [x] Verify combined search filters

### Bug 2: Product Updates

The original update functionality did not persist changes
to the product's stock quantity.

- [x] Reproduce the issue with a unit test
- [x] Correct the product update method
- [x] Verify that stock changes are saved
- [x] Verify that updating a product does not create a duplicate
- [x] Verify administrator-only product modifications

## Phase 3 - Shopping Cart (Optional)

- [x] Retrieve the authenticated customer's shopping cart
- [x] Add products to the shopping cart
- [x] Increase the quantity of existing cart items
- [x] Update cart item quantities
- [x] Clear the shopping cart
- [x] Persist shopping cart information
- [x] Restrict cart access to authenticated users

## Phase 4 - Customer Profile (Optional)

- [x] Retrieve the authenticated customer's profile
- [x] Update customer profile information
- [x] Persist profile changes
- [x] Prevent unauthenticated profile access

## Phase 5 - Checkout (Optional)

- [x] Create an order from the customer's shopping cart
- [x] Save order line items
- [x] Save product quantities and purchase prices
- [x] Save shipping information from the customer's profile
- [x] Clear the shopping cart after successful checkout
- [x] Reject checkout with an empty cart
- [x] Require authentication
- [x] Use transactional checkout operations

## Frontend Customization

- [x] Create Golden Acres branding
- [x] Introduce a farmers market color palette
- [x] Customize the logo and navigation
- [x] Improve product card presentation
- [x] Add an Our Story page
- [x] Connect storefront checkout to the backend
- [x] Verify the customer shopping experience

## Testing

- [x] JUnit unit tests
- [x] Mockito service-layer tests
- [x] Repository testing
- [x] Insomnia REST API testing
- [x] Authentication and authorization testing
- [x] MySQL database verification
- [x] Manual frontend testing

## Final Deliverables

- [x] Backend README
- [x] Application architecture documentation
- [x] UML class diagram
- [x] Entity relationship diagram
- [x] Project screenshots
- [ ] Frontend README
- [ ] Final documentation pull request
- [ ] Verify repository visibility
- [ ] Discuss future improvements with instructor or classmates
- [ ] Prepare and rehearse presentation

## Future Versions

The following improvements are proposed for future releases.
They are outside the current implementation scope.

| Priority | Feature | Proposed Technical Changes |
| --- | --- | --- |
| 1 | Inventory management | Validate available stock during checkout and deduct purchased quantities within the database transaction. |
| 2 | Order history | Add repository queries and authenticated endpoints for retrieving previous customer orders. |
| 3 | Individual cart item removal | Add a service method, DELETE endpoint, and storefront remove button. |
| 4 | Payment processing | Integrate a secure external payment provider and introduce payment status tracking. |
| 5 | Improved product search | Add keyword-based searching, sorting, and pagination. |

### Prioritization

Inventory management is the highest priority because customers
should not be able to purchase more products than are available.

Order history would allow customers to review previous purchases.

Individual cart item removal would improve the shopping experience
without requiring customers to clear their entire cart.

Payment processing would support real commercial transactions,
but would require additional security and external integration.

Improved searching would become increasingly valuable as the
product catalog grows.

### Discussion and Feedback

Future improvements will be reviewed with the instructor
or classmates before determining the final development priorities.

## Current Limitations

- Checkout creates orders but does not process real payments.
- Checkout does not automatically deduct product inventory.
- Advanced concurrent cart and inventory operations are not implemented.
- Customer order history is not currently available.

These limitations represent opportunities for future development
rather than additional requirements for the current capstone.

## Project Repositories

- [Golden Acres Backend](https://github.com/user-jn/golden-acres-api)
- [Golden Acres Frontend](https://github.com/user-jn/golden-acres-client)
- [Golden Acres Project Board](https://github.com/users/user-jn/projects/5/views/1)
