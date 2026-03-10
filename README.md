# Spring Boot CRUD Application

This is a simple CRUD application made in Spring Boot.

It uses **Data Access Objects (DAOs)** as interface with database communication, which were used intentionally for learning purpose.

Application uses PostgreSQL running on Docker as main Database and H2 Memory Database for tests.

## Project Structure

There are 2 *DAOs* implemented each with separate interface - **Author** and **Book**.

Interfaces are placed in `src/java/com.candyy.postgres/dao` directory, while their implementations live one level deeper in the `impl` directory.

## Tests

Both **Author** and **Book** *DAOs* have comprehensive unit and integration tests for *CRUD* operations.

Tests are placed in `src/test/java/com.candyy.postgres/dao.impl` directory.

There are a total of 10 unit tests, 5 for each *DAO*, and 8 integrations tests, 4 for each *DAO*.

## Dependencies

Project uses JDBC API, PostgreSQL and Lombok.
