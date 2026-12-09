# bite-builder-app# Bite Builder App

A Java & MySQL backend application for a food delivery platform implementing the Data Access Object (DAO) architectural pattern with JDBC.

## Tech Stack
* **Language:** Java (JDK 17+)
* **Database:** MySQL 8.x (`InnoDB`)
* **Connectivity:** JDBC (`mysql-connector-j`)

## Project Structure
```text
bite-builder-app/
├── schema.sql                  # MySQL database and table definitions
├── src/
│   ├── db.properties.example   # Database configuration template
│   └── com/food/
│       ├── model/              # Domain POJOs & Enums (User, Restaurant, Menu, Order, OrderItem)
│       ├── dao/                # Data Access Object interfaces
│       ├── daoimpl/            # JDBC implementations with try-with-resources
│       └── utility/            # DBConnection & DatabaseTest runner
