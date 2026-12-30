# CarteraContenta

[Español](README.md) · **English**

CarteraContenta is a desktop application for managing personal expenses and income. I developed it as the final project of my Multiplatform Application Development studies (DAM, Spain) with Java, JavaFX, Maven and MySQL.

The goal is a simple tool to record transactions, sort them by category, look through past entries, apply filters and see a basic summary of your finances. The interface is in Spanish.

![Expense form and history in CarteraContenta](docs/capturas/readme-gastos.png)

<details>
<summary>See the financial summary</summary>

![Summary with income, expenses and balance](docs/capturas/readme-resumen.png)

</details>

## Features

- Expense entries with description, amount, date and category.
- Income entries with description, amount, date and category.
- Separate tables for expenses and income.
- Filters by category and date range.
- Deletion of selected entries.
- Financial summary with income, expenses and balance.
- Form validation and warning messages.
- MySQL connection test from the interface.

## Technologies

- Java
- JavaFX
- FXML
- CSS
- Maven
- JDBC
- MySQL

## Architecture

The application is organised in layers:

- `view`: JavaFX interface defined with FXML and CSS styles.
- `controller`: event handling and validation in `MainController`.
- `model`: domain classes `Gasto` (expense), `Ingreso` (income) and `Categoria` (category).
- `dao`: data access with the DAO pattern.
- `connection`: central handling of the JDBC connection to MySQL.
- `database`: SQL script that creates the database and its tables.

Main flow:

```text
User -> JavaFX/FXML -> MainController -> DAO -> DBConnection -> MySQL
```

## Requirements

- A Java version compatible with the one set in `pom.xml`.
- Maven.
- MySQL Server.
- MySQL Workbench or a similar SQL client.

## Setting up the database

1. Open MySQL Workbench or another SQL client.
2. Run the `database/schema.sql` script.
3. Check that the `carteracontenta` database has been created.
4. Check that the `categoria`, `gasto` and `ingreso` tables exist.

## Setting up the connection

The application can read the connection from `config/database.properties`, from environment variables or from default values.

To use a local file:

1. Copy `config/database.example.properties`.
2. Rename the copy to `config/database.properties`.
3. Set your user and password:

```properties
db.url=jdbc:mysql://localhost:3306/carteracontenta?serverTimezone=UTC
db.user=root
db.password=YOUR_PASSWORD
```

The real `config/database.properties` file is excluded from the repository so that no personal credentials are published.

## Build and run

```powershell
mvn compile
mvn javafx:run
```

On Windows you can also run `EJECUTAR_DEMO_APP.bat` if Java, Maven and MySQL are set up.

## Documentation

The `docs` folder has the technical documentation, in Spanish: requirements, use cases, diagrams, installation and user manuals, test matrix and screenshots.

## Scope

The project is a local, single-user application for basic personal finances. Login, multiple users, bank synchronisation, advanced export, charts and a mobile version are outside the initial scope and are listed as possible improvements.

## Author

Juan Manuel Camacho de la Torre  
Final project, Multiplatform Application Development (DAM).
