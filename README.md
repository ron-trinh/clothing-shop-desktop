# Clothing Shop Management - Desktop Application

A desktop application for managing a clothing shop, built during my college study to practice Object-Oriented Programming (OOP) and database connectivity using JDBC.

# Tech Stack
- Java
- Java Swing (UI)
- JDBC
- SQL Server

# Features
- Manage Products (Add / Update / Delete / Search)
- Manage Customers
- Manage Employees
- Manage Suppliers
- Manage Orders
- Data stored in SQL Server

#  Database
Folder **`/database`** includes:
- `clothing_shop_desktop_schema.sql` → Create tables and insert demo data.

#  How to Run
1. Import project into NetBeans
2. Restore database using `clothing_shop_desktop_schema.sql`
3. Duplicate the file `db.properties.example` and rename the copy to `db.properties`.
4. Open `db.properties` and fill in your own database configuration:
     db.url=jdbc:sqlserver://localhost:1433;databaseName=YOUR_DATABASE_NAME
     db.username=YOUR_USERNAME
     db.password=YOUR_PASSWORD
5. Run project

#  GitHub
https://github.com/trinhtranthinhtai/clothing-shop-desktop

