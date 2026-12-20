<p align="center">
  <img src="docs/images/banner.svg" alt="Animation of a sports car driving past a city skyline at night" width="100%">
</p>

<h1 align="center">MotorVault</h1>

<p align="center">
  <b>A car dealership database with a desktop app to manage it.</b><br>
  Oracle SQL | PL/SQL triggers | Java Swing | JDBC
</p>

<p align="center">
  <img src="docs/images/vehicle-search.png" alt="The Vehicle tab showing search results for white cars" width="850">
</p>

---

## What it does

MotorVault keeps track of a dealership with several branches across the UAE. One database holds its vehicles, employees, customers, test drives, sales and service history, and the desktop app lets staff work with all of it without writing SQL.

- **A tab for every table.** Search, insert, update and delete on all 12 tables.
- **Dropdowns instead of IDs.** Branches, employees, customers and vehicles are picked from lists that show their names.
- **Rules the database enforces itself.** 14 triggers block mistakes such as selling the same car twice.
- **Clear error messages.** Wrong formats are caught in the app, and database errors appear as readable messages.
- **Nine built-in queries.** Joins, aggregates and nested subqueries, ready to run from a dropdown.

## Screenshots

| Adding a customer | A trigger blocking a customer under 18 |
|---|---|
| ![A message confirming that the customer was added](docs/images/customer-insert.png) | ![An error saying that the customer must be at least 18 years old](docs/images/age-check.png) |

| Branches | Every vehicle and its sale, if it has one |
|---|---|
| ![The Branch tab listing five branches](docs/images/branch-tab.png) | ![The results of the outer join query](docs/images/query-sales.png) |

## Database design

The database has 12 tables. Vehicles are at the centre: each one belongs to a branch and a manufacturer, and can have features, service records, test drives and a sale.

<p align="center">
  <img src="docs/images/er-diagram.png" alt="Entity relationship diagram of the 12 tables" width="800">
</p>

| Area | Tables |
|---|---|
| Branches and staff | `branch`, `branch_phone_no`, `employee` |
| Vehicles | `manufacturer`, `vehicle`, `vehicle_feature` |
| Servicing | `service_record`, `works_on` |
| Customers and sales | `customer`, `customer_phone_no`, `test_drives`, `sale` |

The [relational schema](docs/images/relational-schema.png) shows every column, data type and key.

### Rules enforced by triggers

| Area | Rule |
|---|---|
| Sales | A vehicle can only be sold once |
| Sales | The employee must work at the branch that stocks the vehicle |
| Test drives | A sold vehicle can't be test driven |
| Customers | Customers must be at least 18 |
| Branches | A manager must work at the branch they manage, and can't be moved while managing it |
| Employees | Nobody can supervise their own supervisor, directly or indirectly |
| Servicing | Every service record needs at least one employee |
| Servicing | A service can't be dated before the vehicle was made |
| Dates | Opening, hire, birth, sale, service and test drive dates can't be in the future |

## Getting started

You need an Oracle database, [SQL Developer](https://www.oracle.com/database/sqldeveloper/), NetBeans and JDK 25 or newer.

### 1. Build the database

Run these in SQL Developer with **Run Script (F5)**, in this order:

| Script | What it does |
|---|---|
| `database/01_create_tables.sql` | Creates the tables, constraints and triggers |
| `database/02_sample_data.sql` | Adds the sample data |
| `database/03_dml_and_queries.sql` | Optional: tests every table, then runs the nine queries |

The first script starts by dropping any existing MotorVault tables. On an empty database, those lines report that the table doesn't exist, which is expected.

### 2. Add your database login

In the `MotorVaultGUI` folder, copy `db.properties.example`, name the copy `db.properties` and fill it in:

```properties
url=jdbc:oracle:thin:@localhost:1521/FREEPDB1
user=your_username
password=your_password
```

Git ignores `db.properties`, so your login stays on your computer.

### 3. Run the app

Open the `MotorVaultGUI` folder in NetBeans with **File > Open Project**, then run it. NetBeans downloads the Oracle driver the first time.

To use an older JDK, lower `maven.compiler.release` in `pom.xml`. The code compiles for Java 21 and newer.

## Using the app

1. Pick a tab, then type in the search box to filter the rows.
2. Click a row to load it into the form.
3. Change the fields and click **Update**, or click **Delete** to remove the row.
4. To add a row, click **Clear**, fill in the form and click **Insert**.

Dates use the `DD-MM-YYYY` format.

## Project structure

```
MotorVault/
├── database/          SQL scripts
├── docs/images/       Screenshots and diagrams
└── MotorVaultGUI/     Java Swing app (Maven project)
```
