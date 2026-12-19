# Product Management System

A beginner-friendly full-stack inventory CRUD project using Java, Spring Boot, Thymeleaf, Spring Data JPA, and MySQL.

## Features
- Add, view, edit, and delete products
- Search by product name or category (case-insensitive)
- Stock status: in stock, low stock (quantity <= 5), out of stock
- Dashboard counts for total products and low-stock products
- Form validation for required fields, positive prices, and non-negative quantities
- Responsive UI and delete confirmation

## Requirements
- Java 17 or later (Java 17 is configured in `pom.xml`; Java 25 can compile Java 17-targeted code)
- Maven 3.6+ (or use your IDE's Maven integration)
- MySQL Server and MySQL Workbench (optional)

## 1. Create database
In MySQL Workbench run:
```sql
CREATE DATABASE product_management;
```
The application can also create the database on connection if the MySQL user has permission, because `createDatabaseIfNotExist=true` is set. Creating it manually is recommended.

## 2. Configure credentials
Edit `src/main/resources/application.properties` and set the database username/password, or use environment variables:
- `DB_URL` (default `jdbc:mysql://localhost:3306/product_management?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC`)
- `DB_USERNAME` (default `root`)
- `DB_PASSWORD` (default empty)

Example for PowerShell (only for the current terminal session):
```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```
Do not commit real passwords to GitHub.

## 3. Run the project
Open a terminal in the folder containing `pom.xml`:
```bash
mvn spring-boot:run
```
Or open the folder in IntelliJ IDEA / Eclipse as an existing Maven project and run `ProductManagementApplication.java`.

Visit: http://localhost:8080

## How it works (simple Hinglish)
1. **Product.java**: Product ka model/entity hai. Iske fields MySQL ke `products` table ke columns se map hote hain.
2. **ProductRepository.java**: `JpaRepository` CRUD methods deta hai. Search query name/category mein keyword find karti hai.
3. **ProductService.java**: Controller aur database ke beech business logic rakhta hai.
4. **ProductController.java**: Browser ke URLs handle karta hai, form data leta hai, validation errors bhejta hai, aur HTML page return karta hai.
5. **Thymeleaf templates**: `th:each` products ki list banata hai; `th:field` form fields ko Java object se connect karta hai; `th:action` form submit URL set karta hai.
6. **application.properties**: Spring Boot ko MySQL connection details batata hai.

## Main routes
- `GET /` — dashboard and product list
- `GET /?keyword=mouse` — search
- `GET /products/new` — add form
- `POST /products/save` — create/update
- `GET /products/edit/{id}` — edit form
- `POST /products/delete/{id}` — delete product

## Notes
- Hibernate `ddl-auto=update` creates/updates the table structure for development. For production, use database migrations (e.g. Flyway) rather than relying on automatic schema updates.
- This is a local learning project, not a production-hardened system. Add authentication/authorization, CSRF review, logging, tests, and migration strategy before deploying publicly.
