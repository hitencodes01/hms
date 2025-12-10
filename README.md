# Hotel Management System

## Prerequisites
1.  **Java Development Kit (JDK)** installed.
2.  **MySQL Database** installed and running.
3.  **MySQL JDBC Driver** (e.g., `mysql-connector-java-8.0.xx.jar`) added to the classpath.
4.  **rs2xml.jar** (for `DbUtils` in tables) added to the classpath.

## Setup
1.  **Database Creation**:
    Run the SQL commands in `schema.sql` in your MySQL Workbench or Command Line to create the database and tables.
    ```sql
    source d:/HMS/schema.sql
    ```
    *Note: Check `Conn.java` and update the username (`root`) and password (`12345678`) if yours are different.*

2.  **Compilation**:
    Compile all java files from the project root. Ensure the `mysql-connector.jar` is in the root directory.
    ```bash
    javac -cp ".;mysql-connector.jar" src/*.java
    ```

3.  **Running**:
    Run the `Login` class, including the `src` directory in the classpath.
    ```bash
    java -cp ".;mysql-connector.jar;src" Login
    ```

## Features
-   **Login**: Admin and Receptionist roles.
-   **Admin**:
    -   Add Staff
    -   View Staff
    -   Add Rooms
-   **Receptionist**:
    -   New Customer (Check-in)
    -   Checkout
    -   View/Search Rooms
    -   Room Status Updates
