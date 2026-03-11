# Spring Boot CRUD JPA Application

This is a simple CRUD application made in Spring Boot.

It uses **Java Persistence API (JPA)** as interface with database communication, which were used intentionally for learning purpose.

Application uses PostgreSQL running on Docker as main database and H2 Memory Database for tests.

## Project Structure

There are 2 **entities** and 2 **repositories** implemented with **CrudRepository** class.

Entities are placed in `src/java/com.candyy.postgres/entities` directory, while repositories live under `repositories` directory.

## Tests

Both **Author** and **Book** *repositories* have comprehensive integration tests for *CRUD* operations.

Tests are placed in `src/test/java/com.candyy.postgres/repositories` directory.

There are a total of 11 unit tests, 6 for _AuthorRepository_ and 5 for _BookRepository_.

_AuthorRepository_ has 1 additional test which uses custom query implemented by Spring Data JPA query derivation.

## Dependencies

Project uses Spring Data JPA, PostgreSQL and Lombok.
