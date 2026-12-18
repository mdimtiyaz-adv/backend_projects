# Bank Management System

## Overview

This project is a console-based Bank Management System developed using Java, JDBC, and PostgreSQL.

The main objective of this project is to understand how Java applications interact with relational databases using JDBC and how a backend application can be organized into different layers such as Domain, Repository, Services, and Database Configuration.

The project follows a modular structure to separate business logic, database operations, and application functionality.

## Technologies Used

- **Java 21** – Core programming language.
- **JDBC** – Database connectivity and SQL execution.
- **PostgreSQL** – Relational database management system.
- **PostgreSQL JDBC Driver** – Connects the Java application with PostgreSQL.
- **Git & GitHub** – Version control and source code management.

## Project Architecture

The project is organized into multiple packages, each responsible for a specific part of the application.

### 1. Config

Responsible for database configuration and establishing connections between Java and PostgreSQL.

### 2. Domain

Contains the main domain models representing banking-related entities:

- Account
- Card
- Costumer
- Transaction

### 3. Repository

Contains repository abstractions responsible for defining data access operations.

### 4. Services

Contains service-layer components responsible for application and business logic.

### 5. jdbcRepository

Contains JDBC-based repository implementations that interact directly with the PostgreSQL database.

### 6. util

Contains utility classes, including validation functionality.

### 7. Main.java

The application entry point used to start the console-based application.

## Project Structure

```text
bank-management-system/
│
├── .gitignore
│
├── lib/
│   └── postgresql-42.7.14.jar
│
├── src/
│   ├── Config/
│   │
│   ├── Domain/
│   │   ├── Account.java
│   │   ├── Card.java
│   │   ├── Costumer.java
│   │   └── Transaction.java
│   │
│   ├── Repository/
│   │
│   ├── Services/
│   │
│   ├── jdbcRepository/
│   │
│   ├── util/
│   │   └── Validation.java
│   │
│   └── Main.java
│
└── README.md
```

## Database Configuration

The application uses PostgreSQL as its relational database.

Database connection configuration uses environment variables instead of hardcoded credentials.

Required environment variables:

- `DB_URL` – PostgreSQL database connection URL.
- `DB_USER` – Database username.
- `DB_PASSWORD` – Database password.

Example database URL:

```text
jdbc:postgresql://localhost:5433/banking_system
```

Do not commit actual database passwords or credentials to GitHub.

## JDBC Concepts Practiced

- Establishing database connections using JDBC.
- Using `DriverManager` to connect to PostgreSQL.
- Executing SQL queries.
- Working with PreparedStatement.
- Handling database exceptions.
- Separating database operations from business logic.
- Organizing JDBC code using repository patterns.
- Managing database configuration securely.

## How to Run

### Prerequisites

- Java JDK 21 or later.
- PostgreSQL.
- PostgreSQL JDBC Driver.
- Git.

### Step 1: Clone the repository

```bash
git clone https://github.com/mdimtiyaz-adv/backend_projects.git
```

### Step 2: Navigate to the project

```bash
cd backend_projects/bank-management-system
```

### Step 3: Configure environment variables

Set the following environment variables according to your PostgreSQL configuration:

```text
DB_URL
DB_USER
DB_PASSWORD
```

### Step 4: Configure the database

Create the PostgreSQL database and configure the required database schema before running the application.

### Step 5: Compile and run

Configure the PostgreSQL JDBC driver from the `lib/` directory in your IDE or Java classpath.

Compile and execute the application using your IDE or the appropriate Java classpath commands.

## Learning Objectives

The primary learning objectives of this project are:

- Understanding JDBC and relational database connectivity.
- Learning how to structure a Java backend application.
- Understanding separation of concerns.
- Practicing repository and service-layer organization.
- Working with PostgreSQL.
- Improving exception handling and input validation.
- Understanding secure database configuration.

## Future Improvements

- Complete and expand banking operations.
- Implement account management functionality.
- Add deposit and withdrawal operations.
- Implement fund transfers between accounts.
- Add transaction history.
- Improve validation and exception handling.
- Introduce database transaction management.
- Add unit and integration testing.
- Migrate the application to Spring Boot in a future version.
  
## License

This project is licensed under the MIT License.
See the [LICENSE](LICENSE) file for details.

## Author

**MD Imtiyaz Ansari**

GitHub: [@mdimtiyaz-adv](https://github.com/mdimtiyaz-adv)
