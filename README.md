#  MiniRDBMS — Pesapal Junior Developer Challenge 2026

## Overview
This project is a **minimal relational database management system (RDBMS)** implemented from scratch in Java as part of the **Pesapal Junior Developer Challenge 2026**.

The goal of the project is to demonstrate a strong understanding of **core database concepts and internals**, including schema definition, constraints, indexing, query execution, and basic joins — without relying on existing database engines or ORMs.

The system is intentionally **simple, explicit, and readable**, prioritizing clarity of thought over feature completeness.

---

## Key Features

### Core Database Engine
- In-memory relational database
- Table creation with defined schemas
- Supported data types:
  - `INT`
  - `VARCHAR`
  - `BOOLEAN`
- Row-based storage model

### Constraints & Indexing
- Primary key enforcement
- Unique constraints
- Hash-based indexes for fast lookups
- Automatic index maintenance on insert and delete operations

### Supported Operations
- `CREATE TABLE`
- `INSERT INTO`
- `SELECT * FROM`
- `DELETE WHERE`

### SQL-like Interface
- Interactive command-line REPL
- SQL-inspired syntax
- Immediate validation and feedback

### Web Demonstration (CRUD App)
- Lightweight web interface built using Java’s built-in `HttpServer`
- Exposes CRUD operations over HTTP
- Uses the same custom RDBMS engine (no external database)
- Zero external dependencies

This satisfies the requirement to **demonstrate the RDBMS in use within a trivial web application**.

---

## Project Structure

```
mini-rdbms-web/
├── README.md
├── src/
│   ├── DataType.java
│   ├── Column.java
│   ├── Table.java
│   ├── Database.java
│   └── Main.java        # Interactive SQL-like REPL
└── web/
    └── WebApp.java     # HTTP-based CRUD demo
```

---

## Running the Project

### Compile
```bash
javac src/*.java web/WebApp.java
```

---

### Run the CLI (REPL)
```bash
java -cp src Main
```

Example usage:
```sql
CREATE TABLE users (id INT PRIMARY, name VARCHAR UNIQUE)
INSERT INTO users VALUES (1, 'Alice')
INSERT INTO users VALUES (2, 'Bob')
SELECT * FROM users
DELETE FROM users WHERE id = 1
```

Type `exit` to quit.

---

### Run the Web App
```bash
java -cp ".;src;web" WebApp
```

Server starts at:
```
http://localhost:8080
```

Available endpoints:
- Create user  
  `/users/create?id=1&name=Alice`
- List users  
  `/users`
- Delete user  
  `/users/delete?id=1`

---

## Design Decisions & Tradeoffs

### In-Memory Storage
The database operates entirely in memory.

**Why:**
- Keeps focus on relational concepts rather than file I/O
- Simplifies debugging and reasoning
- Aligns with the challenge’s emphasis on understanding over completeness

Persistence is a natural extension but was deliberately excluded to maintain scope.

---

### Minimal SQL Support
The SQL-like syntax is intentionally limited.

**Why:**
- Demonstrates core CRUD functionality clearly
- Avoids overengineering a full SQL parser
- Keeps logic explicit and easy to follow

---

### Simple Indexing Strategy
Indexes are implemented using hash maps.

**Why:**
- Clearly illustrates how indexes improve lookup performance
- Keeps implementation transparent
- Avoids unnecessary complexity

---

### No External Frameworks
The web layer uses Java’s built-in HTTP server.

**Why:**
- Zero external dependencies
- Keeps attention on the database engine
- Makes the CRUD demo easy to run and inspect

---

## Limitations & Possible Extensions
Given more time, the system could be extended with:
- Persistent storage
- UPDATE queries
- JOIN operations
- Transaction support
- Concurrency control
- More expressive WHERE clauses

These were intentionally scoped out to deliver a clean, focused solution within the challenge timeframe.

---

## Use of AI Tools

This project was developed by **Vincent Olukoye**.

AI tools (including ChatGPT) were used **as development aids**, primarily for:
- Clarifying requirements
- Reviewing design decisions
- Speeding up boilerplate generation
- Identifying and fixing bugs during iteration

All **architectural decisions, implementation logic, debugging, testing, and integration** were done by me.  
No third-party RDBMS code or external database frameworks were reused.

I fully understand the system and can explain:
- The data model
- Constraint enforcement
- Indexing logic
- Query execution flow
- Design tradeoffs and limitations

AI was used to **augment productivity**, not to replace understanding — consistent with modern software engineering practice.

---

## Author
**Vincent Olukoye**

---
