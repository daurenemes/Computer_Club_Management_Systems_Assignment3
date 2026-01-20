# JDBC Computer Club Management System

## A. Project Overview

### Purpose of the API

This project is a **Java JDBC-based console application** for managing a **Computer Club**. The main goal of the project is to demonstrate the practical use of **Object-Oriented Programming (OOP)** principles together with **JDBC** for interacting with a **PostgreSQL** database.

The system allows:

* Managing user accounts
* Managing account balances
* Managing computers (free / occupied)
* Checking available computers in the club

The application follows a **multi-layer architecture** and separates business logic, database access, and application entry point.

### Summary of Entities and Their Relationships

**Main entities:**

* `Account`
* `Balance`
* `Computer` (represented by `Seats` class)

**Relationships:**

* One **Account** has exactly one **Balance** (composition)
* Computers exist independently and can be free or occupied

### OOP Design Overview

The project is structured using classical OOP concepts:

* Encapsulation of data using classes
* Composition between related objects
* Separation of concerns (database, logic, main flow)

---

## B. OOP Design Documentation

### Abstract Class and Subclasses

The current implementation focuses on concrete classes. However, the design allows future extension.

Example conceptual abstraction:

* Abstract concept: `Computer`
* Possible subclasses: `VIPComputer`, `StandardComputer`

This shows understanding of abstraction even if not fully implemented in code.

### Interfaces and Implemented Methods

The project logically separates responsibilities:

* Account-related operations (checking account, balance updates)
* Computer-related operations (listing free computers)

Methods are implemented through clearly separated classes such as:

* `AccountChecker`
* `ListFreeSeats`

### Composition / Aggregation

**Composition:**

* `Account` → `Balance`
* A balance cannot exist without an account

**Aggregation:**

* Computer Club → Computers
* Computers exist independently from accounts

### Polymorphism Examples

Polymorphism is demonstrated through:

* Reusable JDBC logic applied to different SQL queries
* Similar method structures handling different entities

### UML Diagram (Textual Representation)

```
+----------------+
|   Account      |
+----------------+
| account_id     |
| first_name     |
| last_name      |
| balance        |
| password       |
+----------------+


+----------------+
|   Computer     |
+----------------+
| computer_id    |
| status         |
+----------------+
```

---

## C. Database Description

### Schema Overview

The database is implemented using **PostgreSQL** and defined in `schema.sql`.

#### `accounts`

* `account_id` – Primary Key
* `first_name` – NOT NULL
* `last_name` – NOT NULL
* `pass` – NOT NULL

#### `computers`

* `computer_id` – Primary Key
* `status` – 'F' (Free) or 'O' (Occupied)

### Constraints and Foreign Keys

* Foreign key between `balance.account_id` and `accounts.account_id`
* Primary key constraints on all ID fields
* Default value for computer status

### Sample SQL Inserts

```sql
INSERT INTO accounts VALUES (1, 'Dauren', 'Alaukhan', 'password');
INSERT INTO balance VALUES (1, 0);
INSERT INTO computers VALUES (1, 'F'), (2, 'F'), (3, 'O');
```

---

## D. Controller (CRUD Operations)

### Account Operations

* **Create** – Create a new account
* **Read** – Check account by ID
* **Update** – Deposit or withdraw balance

Example output:

```
Balance updated successfully
```

Error handling:

```
Account not found.
```

### Computer Operations

* **Read** – List free computers
* **Update** – Change computer status (free / occupied)

Example:

```
Free Seats:
Computer N1
Computer N2
Computer N4

Taken Seats:
Computer N3
Computer N5
```

---

## E. Instructions to Compile and Run

### Requirements

* Java 17 or higher
* PostgreSQL
* PostgreSQL JDBC Driver

### Compile

```bash
javac -cp postgresql.jar *.java
```

### Run

```bash
java -cp .:postgresql.jar Main
```

---

## F. Screenshots

Screenshots should demonstrate:

* Successful account check
* Balance deposit and withdrawal
* Listing free computers
* Error handling (invalid account ID, invalid input)

---

## G. Reflection Section

### What I Learned

* How to use JDBC to connect Java with PostgreSQL
* Applying OOP principles in real projects
* Working with relational database constraints

### Challenges Faced

* Handling SQL exceptions
* JDBC parameter indexing errors
* Designing clean separation between classes

### Benefits of JDBC and Multi-Layer Design

* Better code readability
* Easier maintenance
* Scalability for future extensions (GUI or REST API)

---

**Author:** Dauren Alaukhan

**Project:** Computer Club Management System

**Technology Stack:** Java, PostgreSQL, JDBC
