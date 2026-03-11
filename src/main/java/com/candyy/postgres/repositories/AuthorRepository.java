package com.candyy.postgres.repositories;

import com.candyy.postgres.entities.Author;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends CrudRepository<Author, Integer> {
    Iterable<Author> ageLessThan(int age);

    @Query("select a from Author a where a.age > ?1")
    Iterable<Author> findWithAgeGreaterThan(int age);
}
