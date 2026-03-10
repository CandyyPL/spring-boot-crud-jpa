package com.candyy.postgres.dao;

import com.candyy.postgres.domain.Author;

import java.util.List;
import java.util.Optional;

public interface AuthorDAO {
    void create(Author author);

    Optional<Author> findOne(Integer authorId);

    List<Author> findMany();

    void update(Integer authorId, Author newAuthor);

    void delete(Integer authorId);
}
