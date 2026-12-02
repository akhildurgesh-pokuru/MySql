# MySql

# MySql

# SQL Coding Task – Address Book System

## Project Description

The Address Book System is a database-based application developed using Java and MySQL. It demonstrates how Java applications interact with relational databases using **JDBC (Java Database Connectivity)**.

The application manages address book information by storing and retrieving details such as first name, last name, address, city, state, ZIP code, phone number, and email address.

It performs various SQL operations, including creating databases and tables, inserting records, updating existing information, deleting records, retrieving specific records, and grouping data based on state.

## Objectives

- Understand the fundamentals of SQL and relational databases.
- Establish a connection between Java and MySQL using JDBC.
- Perform database operations using SQL queries.
- Insert, update, delete, and retrieve records.
- Apply filtering and grouping operations using SQL.
- Understand how Java communicates with a MySQL database.

## Features

1. **Database Creation:** Creates the AddressBookService database if it does not already exist.

2. **Table Creation:** Creates an AddressBooks table to store customer information.

3. **Insert Records:** Adds multiple address book entries into the database.

4. **Update Records:** Updates existing customer information, such as phone numbers, using SQL UPDATE statements.

5. **Delete Records:** Removes specific records from the address book using SQL DELETE statements.

6. **Retrieve Records:** Fetches customer information using SELECT queries and filters records based on conditions.

7. **Group By Operation:** Groups address book records based on state and calculates the number of entries in each state using the COUNT() aggregate function.

## Database Structure

**Database Name:** AddressBookService

**Table Name:** AddressBooks

| Column Name | Data Type | Description |
|---|---|---|
| First | VARCHAR(20) | First name |
| LastName | VARCHAR(20) | Last name |
| Address | VARCHAR(30) | Complete address |
| City | VARCHAR(20) | City name |
| State | VARCHAR(30) | State name |
| ZipCode | INT | ZIP code |
| PhoneNumber | INT | Phone number |
| Email | VARCHAR(20) | Email address |

## SQL Concepts Covered

- CREATE DATABASE
- CREATE TABLE
- INSERT INTO
- UPDATE
- DELETE
- SELECT
- WHERE clause
- GROUP BY
- COUNT() aggregate function

## Technologies Used

- **Programming Language:** Java
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **JDBC Driver:** MySQL Connector/J
- **IDE:** IntelliJ IDEA

## JDBC Implementation

The project uses JDBC to establish communication between Java and MySQL.

The following JDBC components are used:

- **DriverManager:** Establishes a connection with the MySQL database.
- **Connection:** Represents the connection between Java and MySQL.
- **Statement:** Executes SQL queries.
- **ResultSet:** Stores and processes the records returned by SELECT queries.
- **Class.forName():** Loads the MySQL JDBC driver.

## Expected Outcome

The application successfully demonstrates database connectivity and execution of different SQL operations through Java. It helps manage address book records and retrieve meaningful information using SQL queries.

## Conclusion

This project provides practical experience in working with MySQL databases and connecting them with Java applications using JDBC. It strengthens the understanding of SQL commands, database management, and retrieving data through Java programs.
