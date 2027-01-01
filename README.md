<div align="center">

# 📦 JavaFX Stock Management

**Desktop inventory management with Java, JDBC and MySQL**

An academic project focused on object-oriented programming, relational databases and clean separation of application layers.

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![JavaFX](https://img.shields.io/badge/JavaFX-2563EB?style=for-the-badge)](https://openjfx.io/)
[![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
![JDBC](https://img.shields.io/badge/JDBC-475569?style=for-the-badge)
![Architecture](https://img.shields.io/badge/Architecture-MVC%20%2B%20DAO-7C3AED?style=for-the-badge)

[Features](#-features) · [Architecture](#-architecture) · [Database](#-database-design) · [Getting started](#-getting-started)

</div>

---

## Overview

JavaFX Stock Management is a lightweight desktop application developed as an academic Java project at EMSI Casablanca. It provides a graphical interface for managing inventory products and their categories, with user registration, login and logout backed by MySQL.

The project emphasizes understandable code, encapsulation, SQL CRUD operations and separation of responsibilities rather than enterprise-level complexity.

## ✨ Features

| Module | Capabilities |
|---|---|
| 🔐 Authentication | Register an account, log in with email and password, log out |
| 📦 Products | Create, read, update and delete products; manage prices and quantities |
| 🗂️ Categories | Create, read, update and delete categories |
| 🔗 Relationships | Assign each product to a category and display category names using a SQL JOIN |
| ✅ Validation | Required-field checks, business rules in services and error handling |
| 💾 Persistence | MySQL storage, JDBC prepared statements and foreign keys |

A single user type is supported; there is no role-based authorization system.

## 🛠️ Technology stack

| Technology | Purpose |
|---|---|
| Java | Object-oriented programming and application logic |
| JavaFX | Programmatic desktop interfaces and event handling |
| JDBC / MySQL Connector/J | Database connectivity and SQL execution |
| MySQL | Relational data storage |
| Maven | Dependency management and compilation in the local development project |
| IntelliJ IDEA | Development environment |
| Git / GitHub | Version control and source hosting |

## 🏗️ Architecture

The project uses an MVC-inspired layered architecture, with dedicated service and DAO packages.

```mermaid
flowchart TD
    U[User] <--> V[JavaFX Views]
    V <--> C[Controllers]
    C <--> S[Services]
    S <--> D[DAO]
    D <--> J[DatabaseConnection / JDBC]
    J <--> DB[(MySQL)]
    M[Models] -.- V
    M -.- C
    M -.- S
    M -.- D
```

| Layer | Responsibility |
|---|---|
| Model | Represents users, products and categories as Java objects |
| View | Renders graphical components and collects input |
| Controller | Receives UI requests and delegates them to services |
| Service | Applies validation and business rules |
| DAO | Executes parameterized SQL queries and maps results to objects |
| Config | Establishes database connections |

### Example: adding a product

```mermaid
sequenceDiagram
    actor User
    participant View as StockView
    participant Controller as ProduitController
    participant Service as ProduitService
    participant DAO as ProduitDAO
    participant DB as MySQL
    User->>View: Enter product information
    View->>Controller: ajouter(produit)
    Controller->>Service: ajouter(produit)
    Service->>Service: Validate input
    Service->>DAO: ajouter(produit)
    DAO->>DB: INSERT INTO produits
    DB-->>DAO: Execution result
    DAO-->>Service: Return or exception
    Service-->>Controller: Return or exception
    Controller-->>View: Return or exception
    View->>View: Refresh table / show message
```

## 📁 Project structure

```text
Projet_java_lite/
├── README.md
└── src/main/
    ├── java/jdbcfirstclass/projet/
    │   ├── Application.java
    │   ├── Launcher.java
    │   ├── config/
    │   │   ├── DatabaseConnection.java
    │   │   └── TestConnection.java
    │   ├── controller/
    │   │   ├── CategorieController.java
    │   │   ├── LoginController.java
    │   │   ├── ProduitController.java
    │   │   └── RegisterController.java
    │   ├── dao/
    │   │   ├── CategorieDAO.java
    │   │   ├── ProduitDAO.java
    │   │   └── utilisateurDAO.java
    │   ├── model/
    │   │   ├── Categorie.java
    │   │   ├── Produit.java
    │   │   └── utilisateur.java
    │   ├── service/
    │   │   ├── CategorieService.java
    │   │   ├── ProduitService.java
    │   │   └── UtilisateurService.java
    │   └── view/
    │       ├── CategorieView.java
    │       ├── LoginView.java
    │       ├── StockView.java
    │       └── registerview.java
    └── resources/jdbcfirstclass/projet/
        └── hello-view.fxml
```

The main screens are created programmatically in JavaFX. The file names above retain the original Java class naming used by the project.

## 🗄️ Database design

The database is named `gestion_stock`. Each product belongs to one category; a category can contain zero or more products. User accounts are independent of the inventory tables.

```mermaid
erDiagram
    CATEGORIES ||--o{ PRODUITS : contains
    CATEGORIES {
        INT id PK
        VARCHAR nom
    }
    PRODUITS {
        INT id PK
        VARCHAR nom
        DOUBLE prix
        INT quantite
        INT categorie_id FK
    }
    UTILISATEUR {
        INT id PK
        VARCHAR email UK
        VARCHAR mdp
    }
```

The user DAO in this repository uses the table name `utilisateur` and password column `mdp`.

### CRUD operations

| Operation | SQL | Java method |
|---|---|---|
| Create | INSERT | ajouter() |
| Read | SELECT | afficher() |
| Update | UPDATE | modifier() |
| Delete | DELETE | supprimer() |

Product category names are retrieved using a join:

```sql
SELECT p.*, c.nom AS categorie_nom
FROM produits p
JOIN categories c ON p.categorie_id = c.id;
```

The category ID is retained for database operations, while the category name is displayed in the JavaFX table.

## 🚀 Getting started

### 1. Clone the repository

```bash
git clone https://github.com/admoujta/Projet_java_lite.git
cd Projet_java_lite
```

### 2. Configure the development environment

Install a compatible Java JDK (Java 23 was used during development), JavaFX, MySQL Server and IntelliJ IDEA.

> The local project was developed with Maven, but the current repository does not yet contain the Maven build descriptor (`pom.xml`) or wrapper. Restore those files from the local project to use Maven, or configure JavaFX and MySQL Connector/J manually in IntelliJ. A clean-clone build has not been verified.

### 3. Initialize MySQL

Run the following schema in your local MySQL server. It matches the table and column names used by the published DAO classes.

```sql
CREATE DATABASE IF NOT EXISTS gestion_stock;
USE gestion_stock;

CREATE TABLE IF NOT EXISTS categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS produits (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prix DOUBLE NOT NULL,
    quantite INT NOT NULL,
    categorie_id INT NOT NULL,
    CONSTRAINT fk_categorie
        FOREIGN KEY (categorie_id) REFERENCES categories(id)
);

CREATE TABLE IF NOT EXISTS utilisateur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(150) NOT NULL UNIQUE,
    mdp VARCHAR(255) NOT NULL
);
```

You can create sample categories from the application after login.

### 4. Configure JDBC

Open [DatabaseConnection.java](src/main/java/jdbcfirstclass/projet/config/DatabaseConnection.java) and set your local database URL, username and password.

Use a dedicated local database account and never publish real credentials. Run `TestConnection.java` to verify connectivity.

### 5. Start the application

Open the project in IntelliJ IDEA, configure the dependencies and run [Launcher.java](src/main/java/jdbcfirstclass/projet/Launcher.java).

Create a test account from the registration screen, then log in to access the stock management interface.

## 🖥️ Application workflow

```mermaid
flowchart TD
    L[LoginView] -->|Create account| R[registerview]
    R -->|Return| L
    L -->|Valid credentials| P[StockView]
    L -->|Invalid credentials| L
    P -->|Manage categories| C[CategorieView]
    C -->|Return to products| P
    P -->|Logout| L
```

| Screen | Purpose |
|---|---|
| Login | Access the application with an existing account |
| Registration | Create a new account |
| Stock management | Manage products and view their category names |
| Category management | Manage the category catalog |

## 🧪 Manual test checklist

- Register a new test account and verify its database record.
- Log in with valid credentials and reject incorrect passwords.
- Add, display, edit and delete a test product.
- Add, display, edit and delete an unused category.
- Verify that a category referenced by a product cannot be deleted.
- Verify logout and navigation between screens.

No automated test pass count is claimed for the current repository.

## 🔒 Scope and limitations

This project is an **educational prototype**, not a production authentication system.

- Passwords are currently stored and compared in plaintext; use test credentials only.
- Email format validation is drafted in the service but not connected to the registration or login flow in the published version.
- The application does not verify ownership of Gmail addresses.
- Future improvements include password hashing, environment-based database configuration, stronger validation, search and filtering, automated tests and improved JavaFX styling.

## 🎓 Academic context

| | |
|---|---|
| Institution | EMSI Casablanca |
| Field | Computer Science and Networks |
| Project | Java desktop inventory management |
| Academic year | 2026–2027 |

Learning outcomes: object-oriented programming, encapsulation, separation of concerns, relational modeling, CRUD operations, JDBC, exception handling and JavaFX event-driven programming.

---

<div align="center">

**Developed by Adam Moujtahid**

[![GitHub](https://img.shields.io/badge/GitHub-admoujta-181717?style=for-the-badge&logo=github)](https://github.com/admoujta)

EMSI Casablanca · Academic Project · 2026–2027

</div>
