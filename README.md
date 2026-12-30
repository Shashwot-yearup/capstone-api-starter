# Capstone API

A RESTful backend API developed as part of the Year Up Capstone Project. This application provides backend functionality for an e-commerce platform, including user authentication, product management, categories, shopping carts, user profiles, and orders.

## Technologies Used

- **Java 17** – Programming language
- **Spring Boot 4.0.2** – Backend framework
- **Spring Security** – Application security
- **Spring Data JPA** – Database access and persistence
- **MySQL** – Relational database
- **JWT (JSON Web Token)** – Authentication and authorization
- **Maven** – Dependency management and build automation
- **OpenAPI 3.0** – API documentation
- **Springdoc OpenAPI** – API documentation interface

## Features

### Authentication and Authorization
- User registration
- User login
- JWT-based authentication
- Role-based access control
- Two user roles:
  - `ROLE_USER`
  - `ROLE_ADMIN`
- JWT tokens expire after 30 hours.

### Product Management
- Retrieve all products
- Search and filter products
- Filter products by category
- Filter products by minimum and maximum price
- Retrieve individual products
- Create, update, and delete products (Admin only)

### Category Management
- Retrieve product categories
- Create new categories
- Update existing categories
- Delete categories
- Retrieve products by category

### Shopping Cart
- View shopping cart
- Add products to cart
- Update product quantities
- Remove or clear cart items

### User Profile
- Retrieve user profile
- Update user profile

### Orders
- Checkout and create orders
- Save order information
- Track order line items

**Note:** Some features are still marked as TODO in the API specification and require implementation.

## Getting Started

Follow these instructions to set up and run the project locally.

### Prerequisites

Make sure you have installed:

- Java JDK 17 or higher
- MySQL Server
- Git
- An IDE such as IntelliJ IDEA or VS Code

### 1. Clone the Repository

```bash
git clone https://github.com/Shashwot-yearup/capstone-api-starter.git
```

### 2. Navigate to the Project

```bash
cd capstone-api-starter
```

### 3. Set Up the Database

1. Start your MySQL server.
2. Create a database for the application.
3. Configure your database connection in the Spring Boot application configuration.

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/capstone
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the database name, username, and password with your local MySQL credentials.

**Important:** Never commit database passwords or other sensitive credentials to GitHub.

### 4. Build the Project

Using Maven:

```bash
./mvnw clean install
```

On Windows:

```bash
mvnw.cmd clean install
```

### 5. Run the Application

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The application runs locally at:

```text
http://localhost:8080
```

## API Documentation

The project includes an OpenAPI specification.

You can find it here:

[OpenAPI Specification](./openapi.yaml)

The interactive Swagger UI is available at:

```text
http://localhost:8080/swagger-ui/index.html
```

## API Endpoints

Base URL:

```text
http://localhost:8080
```

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/register` | Register a new user |
| POST | `/login` | Authenticate a user |

### Products

| Method | Endpoint | Description |
|---|---|---|
| GET | `/products` | Retrieve and search products |
| POST | `/products` | Add a product (Admin) |
| GET | `/products/{id}` | Retrieve a product |
| PUT | `/products/{id}` | Update a product (Admin) |
| DELETE | `/products/{id}` | Delete a product (Admin) |

Product filtering supports:
- `cat` – Category ID
- `minPrice` – Minimum price
- `maxPrice` – Maximum price
- `subCategory` – Subcategory name

### Categories

| Method | Endpoint | Description |
|---|---|---|
| GET | `/categories` | Retrieve categories |
| POST | `/categories` | Create a category |
| GET | `/categories/{id}` | Retrieve a category |
| PUT | `/categories/{id}` | Update a category |
| DELETE | `/categories/{id}` | Delete a category |
| GET | `/categories/{categoryId}/products` | Retrieve category products |

### Shopping Cart

| Method | Endpoint | Description |
|---|---|---|
| GET | `/cart` | Retrieve current user's cart |
| DELETE | `/cart` | Clear shopping cart |
| POST | `/cart/products/{productId}` | Add a product |
| PUT | `/cart/products/{productId}` | Update item quantity |

### Profile

| Method | Endpoint | Description |
|---|---|---|
| GET | `/profile` | Retrieve user profile |
| PUT | `/profile` | Update user profile |

### Orders

| Method | Endpoint | Description |
|---|---|---|
| POST | `/orders` | Checkout and create an order |

**Implementation status:** Refer to `openapi.yaml` for endpoints marked TODO. Their presence in the API specification does not necessarily mean they are fully implemented.

## Authentication

This API uses JWT authentication.

To access protected endpoints:

1. Register an account using `/register`.
2. Log in using `/login`.
3. Retrieve the JWT token from the response.
4. Include the token in the Authorization header for protected requests.

Example:

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

Admin-only endpoints require the `ROLE_ADMIN` role.

## Project Structure

```text
capstone-api-starter/
│
├── .github/
│
├── .mvn/
│   └── wrapper/
│
├── database/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   │
│   └── test/
│
├── mvnw
├── mvnw.cmd
├── openapi.yaml
├── pom.xml
└── README.md
```

## Testing

Run the project's test suite using:

```bash
./mvnw test
```

On Windows:

```bash
mvnw.cmd test
```

## Security

- Password-based authentication
- JWT token authentication
- Role-based authorization
- Protected administrative endpoints
- Validation of incoming requests

Keep all database credentials and JWT secrets private.

## Future Improvements

- Complete remaining TODO endpoints.
- Expand automated unit and integration tests.
- Improve API error handling.
- Add additional validation and security checks.
- Improve shopping cart and checkout functionality.

## Contributors

Year Up Capstone Project.

## License

This project was developed for educational purposes as part of the Year Up Capstone Program.
