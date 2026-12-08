# Relational Database Management System (RDBMS)

## Introduction

A Relational Database Management System (RDBMS) is a type of database management system that stores and organizes data in the form of tables consisting of rows and columns.

Each table represents an entity, each row represents an individual record, and each column represents an attribute of that entity.

Relationships between tables are established using primary keys and foreign keys.

Relational databases generally use Structured Query Language (SQL) to create, retrieve, update, delete and manage data.

## Examples of Relational Databases

- MySQL
- PostgreSQL
- Oracle Database
- Microsoft SQL Server
- SQLite
- MariaDB

## 1. Structure of a Relational Database

| Component | Description |
|---|---|
| Table | Collection of related records |
| Row | Individual record or tuple |
| Column | Attribute or field |
| Schema | Defines the structure of a database |
| Primary Key | Uniquely identifies each record |
| Foreign Key | Establishes relationships between tables |
| Constraint | Defines rules for maintaining data integrity |

### Example: Employee Table

| Employee_ID | Employee_Name | Department | Salary |
|---|---|---|---|
| 101 | Rahul | IT | 50000 |
| 102 | Priya | HR | 45000 |
| 103 | Arjun | Finance | 60000 |

In this table, Employee_ID acts as the primary key, and each row represents an individual employee.

## 2. Creating a Database

```sql
CREATE DATABASE CompanyDB;
```

Selecting the database:

```sql
USE CompanyDB;
```

Viewing available databases:

```sql
SHOW DATABASES;
```

## 3. Creating Tables

### Department Table

```sql
CREATE TABLE Department (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL
);
```

### Employee Table

```sql
CREATE TABLE Employee (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    salary DECIMAL(10,2),
    department_id INT,
    FOREIGN KEY(department_id)
        REFERENCES Department(department_id)
);
```

The department_id column in the Employee table establishes a relationship with the Department table.

## 4. Inserting Data

### Inserting Department Records

```sql
INSERT INTO Department VALUES
(1, 'IT'),
(2, 'HR'),
(3, 'Finance');
```

### Inserting Employee Records

```sql
INSERT INTO Employee VALUES
(101, 'Rahul', 'rahul@gmail.com', 50000, 1),
(102, 'Priya', 'priya@gmail.com', 45000, 2),
(103, 'Arjun', 'arjun@gmail.com', 60000, 3),
(104, 'Sneha', 'sneha@gmail.com', 55000, 1);
```

## 5. CRUD Operations

CRUD represents the four fundamental operations performed on a database.

| Operation | SQL Command | Description |
|---|---|---|
| Create | INSERT | Adds new records |
| Read | SELECT | Retrieves existing records |
| Update | UPDATE | Modifies existing records |
| Delete | DELETE | Removes records |

### Create Operation

```sql
INSERT INTO Employee VALUES
(105, 'Kiran', 'kiran@gmail.com', 65000, 1);
```

### Read Operation

```sql
SELECT * FROM Employee;
```

### Reading Specific Records

```sql
SELECT employee_name, salary
FROM Employee
WHERE salary > 50000;
```

### Update Operation

```sql
UPDATE Employee
SET salary = 70000
WHERE employee_id = 101;
```

### Delete Operation

```sql
DELETE FROM Employee
WHERE employee_id = 105;
```

## 6. SQL Command Categories

SQL commands are classified into different categories based on their functionality.

### Data Definition Language (DDL)

DDL commands define and modify the database structure.

```sql
CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100)
);
```

```sql
ALTER TABLE Student
ADD email VARCHAR(100);
```

```sql
TRUNCATE TABLE Student;
```

```sql
DROP TABLE Student;
```

### Data Manipulation Language (DML)

DML commands manipulate records stored inside tables.

```sql
INSERT INTO Department VALUES
(4, 'Marketing');
```

```sql
UPDATE Department
SET department_name = 'Human Resources'
WHERE department_id = 2;
```

```sql
DELETE FROM Department
WHERE department_id = 4;
```

### Data Query Language (DQL)

DQL is used to retrieve data.

```sql
SELECT * FROM Employee;
```

### Data Control Language (DCL)

DCL commands manage database access and permissions.

Assuming the database user already exists:

```sql
GRANT SELECT, INSERT
ON CompanyDB.Employee
TO 'employee_user'@'localhost';
```

```sql
REVOKE INSERT
ON CompanyDB.Employee
FROM 'employee_user'@'localhost';
```

### Transaction Control Language (TCL)

TCL commands manage database transactions.

```sql
START TRANSACTION;

UPDATE Employee
SET salary = salary + 5000
WHERE employee_id = 101;

COMMIT;
```

Common TCL commands include COMMIT, ROLLBACK and SAVEPOINT.

## 7. Database Keys

Keys are used to uniquely identify records and establish relationships between tables.

| Key | Description |
|---|---|
| Primary Key | Uniquely identifies a record |
| Foreign Key | References a key in another table |
| Candidate Key | Minimal set of attributes that uniquely identifies a record |
| Alternate Key | Candidate key not selected as the primary key |
| Composite Key | Consists of multiple attributes |
| Super Key | Any set of attributes that uniquely identifies a record |

### Composite Key Example

```sql
CREATE TABLE Enrollment (
    student_id INT,
    course_id INT,
    PRIMARY KEY(student_id, course_id)
);
```

The combination of student_id and course_id uniquely identifies each enrollment.

## 8. Database Constraints

Constraints define rules that maintain the accuracy and integrity of data.

| Constraint | Description |
|---|---|
| PRIMARY KEY | Uniquely identifies records |
| FOREIGN KEY | Maintains referential integrity |
| NOT NULL | Prevents NULL values |
| UNIQUE | Prevents duplicate non-NULL values |
| CHECK | Validates specified conditions |
| DEFAULT | Assigns a default value |

### Example

```sql
CREATE TABLE Product (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    product_code VARCHAR(50) UNIQUE,
    price DECIMAL(10,2) NOT NULL
        CHECK(price >= 0),
    stock INT DEFAULT 0
);
```

```sql
INSERT INTO Product (
    product_id,
    product_name,
    product_code,
    price
)
VALUES (
    1,
    'Laptop',
    'P001',
    50000
);
```

The stock value is automatically assigned as zero.

## 9. Relationships in Relational Databases

### One-to-One Relationship (1:1)

One employee can have one employee profile, and each profile belongs to one employee.

```sql
CREATE TABLE EmployeeProfile (
    profile_id INT PRIMARY KEY,
    employee_id INT NOT NULL UNIQUE,
    phone_number VARCHAR(15),
    address VARCHAR(200),
    FOREIGN KEY(employee_id)
        REFERENCES Employee(employee_id)
);
```

### One-to-Many Relationship (1:N)

One department can contain multiple employees.

```text
Department (1) -------- (N) Employee
```

The foreign key is stored in the Employee table.

### Many-to-One Relationship (N:1)

Multiple employees can belong to a single department.

```text
Employee (N) -------- (1) Department
```

This is the reverse representation of a one-to-many relationship.

### Many-to-Many Relationship (M:N)

Multiple students can enroll in multiple courses.

A junction table is used to establish this relationship.

```sql
CREATE TABLE CollegeStudent (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100)
);
```

```sql
CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100)
);
```

```sql
CREATE TABLE StudentEnrollment (
    student_id INT,
    course_id INT,
    PRIMARY KEY(student_id, course_id),
    FOREIGN KEY(student_id)
        REFERENCES CollegeStudent(student_id),
    FOREIGN KEY(course_id)
        REFERENCES Course(course_id)
);
```

## 10. SQL Joins

Joins retrieve related information from multiple tables.

### INNER JOIN

```sql
SELECT
    e.employee_name,
    d.department_name
FROM Employee e
INNER JOIN Department d
ON e.department_id = d.department_id;
```

### LEFT JOIN

```sql
SELECT
    e.employee_name,
    d.department_name
FROM Employee e
LEFT JOIN Department d
ON e.department_id = d.department_id;
```

### RIGHT JOIN

```sql
SELECT
    e.employee_name,
    d.department_name
FROM Employee e
RIGHT JOIN Department d
ON e.department_id = d.department_id;
```

## 11. Aggregate Functions

Aggregate functions perform calculations on multiple records.

```sql
SELECT COUNT(*) AS total_employees
FROM Employee;
```

```sql
SELECT AVG(salary) AS average_salary
FROM Employee;
```

```sql
SELECT MAX(salary) AS highest_salary
FROM Employee;
```

```sql
SELECT MIN(salary) AS lowest_salary
FROM Employee;
```

```sql
SELECT SUM(salary) AS total_salary
FROM Employee;
```

### GROUP BY

```sql
SELECT
    department_id,
    COUNT(*) AS employee_count
FROM Employee
GROUP BY department_id;
```

### HAVING

```sql
SELECT
    department_id,
    AVG(salary) AS average_salary
FROM Employee
GROUP BY department_id
HAVING AVG(salary) > 50000;
```

## 12. Table Indexing

Indexes improve the performance of data retrieval operations.

```sql
CREATE INDEX idx_employee_name
ON Employee(employee_name);
```

```sql
SELECT *
FROM Employee
WHERE employee_name = 'Rahul';
```

Viewing indexes:

```sql
SHOW INDEX FROM Employee;
```

Analyzing query performance:

```sql
EXPLAIN
SELECT *
FROM Employee
WHERE employee_name = 'Rahul';
```

## 13. Database Normalization

Normalization organizes data into related tables to reduce redundancy and maintain data integrity.

| Normal Form | Purpose |
|---|---|
| 1NF | Eliminates non-atomic values and repeating groups |
| 2NF | Eliminates partial dependencies |
| 3NF | Eliminates problematic transitive dependencies |
| BCNF | Ensures determinants of non-trivial functional dependencies are super keys |
| 4NF | Eliminates problematic multivalued dependencies |
| 5NF | Eliminates problematic join dependencies |

For example, instead of storing the department name repeatedly for every employee, a separate Department table is created and referenced through department_id.

## 14. ACID Properties

Relational databases commonly support ACID properties to ensure reliable transaction processing.

| Property | Description |
|---|---|
| Atomicity | All transaction operations succeed together or are rolled back |
| Consistency | Transactions maintain defined database rules |
| Isolation | Concurrent transactions are isolated according to the configured isolation level |
| Durability | Successfully committed transactions remain stored |

### Transaction Example

```sql
CREATE TABLE BankAccount (
    account_id INT PRIMARY KEY,
    balance DECIMAL(12,2) NOT NULL
        CHECK(balance >= 0)
) ENGINE=InnoDB;
```

```sql
INSERT INTO BankAccount VALUES
(1, 50000),
(2, 30000);
```

### Money Transfer

```sql
START TRANSACTION;

UPDATE BankAccount
SET balance = balance - 5000
WHERE account_id = 1;

UPDATE BankAccount
SET balance = balance + 5000
WHERE account_id = 2;

COMMIT;
```

### Expected Output

| Account_ID | Balance |
|---|---|
| 1 | 45000 |
| 2 | 35000 |

This is a simplified example assuming both accounts exist and sufficient funds are available. Real banking applications must verify these conditions and handle errors before committing.

### Rollback Example

```sql
START TRANSACTION;

UPDATE BankAccount
SET balance = balance - 1000
WHERE account_id = 1;

ROLLBACK;
```

The balance modification is cancelled.

## Advantages of Relational Databases

- Provides a structured data storage model.
- Maintains data integrity using constraints.
- Supports complex queries and joins.
- Reduces redundancy through normalization.
- Supports ACID transactions.
- Provides database access control.
- Supports indexing and query optimization.
- Maintains relationships between tables.
- Suitable for structured business applications.

## Disadvantages of Relational Databases

- Requires predefined table structures.
- Schema modifications may require migrations.
- Complex joins can increase query execution time.
- Horizontal scaling can require additional architecture.
- May not be ideal for rapidly changing data structures.
- Requires careful database design.

## Real-World Use Cases

- Banking and financial applications.
- Employee management systems.
- Student management systems.
- Hospital management systems.
- Inventory management.
- E-commerce order processing.
- Railway and airline reservation systems.
- Payroll management.
- Enterprise resource planning systems.

## Technologies Used

| Technology | Purpose |
|---|---|
| MySQL | Relational database management system |
| SQL | Database query language |
| MySQL Workbench | Database design and query execution |
| JDBC | Connecting Java applications to relational databases |
| Git | Version control |
| GitHub | Source code management |

## Learning Outcomes

- Understanding relational database architecture.
- Creating databases and tables.
- Performing CRUD operations.
- Understanding SQL command categories.
- Implementing primary and foreign keys.
- Understanding database relationships.
- Applying database constraints.
- Implementing SQL joins.
- Understanding normalization and indexing.
- Managing database transactions using ACID properties.
- Developing structured database solutions.

## Conclusion

Relational Database Management Systems provide a structured and reliable approach to storing and managing data. By organizing information into related tables and using SQL, relational databases support efficient querying, data integrity and reliable transaction processing.

RDBMS is widely used in applications that require structured data, consistent relationships and dependable database transactions.