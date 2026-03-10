package com.candyy.postgres.dao.impl;

import com.candyy.postgres.TestDataUtil;
import com.candyy.postgres.domain.Author;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AuthorDAOImplTests {
    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private AuthorDAOImpl underTests;

    @Test
    public void createAuthorGeneratesCorrectSQL() {
        Author author = TestDataUtil.createTestAuthor();
        underTests.create(author);

        verify(jdbcTemplate).update(
                eq("insert into authors (id, name, age) values (?, ?, ?)"),
                eq(author.getId()),
                eq(author.getName()),
                eq(author.getAge())
        );
    }

    @Test
    public void findOneGeneratesCorrectSql() {
        final Integer id = 1;

        underTests.findOne(id);

        verify(jdbcTemplate).query(
                eq("select id, name, age from authors where id = ? limit 1"),
                ArgumentMatchers.<AuthorDAOImpl.AuthorRowMapper>any(),
                eq(id)
        );
    }

    @Test
    public void findManyGeneratesCorrectSql() {
        underTests.findMany();

        verify(jdbcTemplate).query(
                eq("select id, name, age from authors"),
                ArgumentMatchers.<AuthorDAOImpl.AuthorRowMapper>any()
        );
    }

    @Test
    public void updateGeneratesCorrectSql() {
        Author author = TestDataUtil.createTestAuthor();
        underTests.create(author);

        final Integer newId = 2;
        final String newName = "Alice";
        final Integer newAge = 26;

        Author newAuthor = Author.builder().id(newId).name(newName).age(newAge).build();

        underTests.update(author.getId(), newAuthor);

        verify(jdbcTemplate).update(
                eq("update authors set id = ?, name = ?, age = ? where id = ?"),
                eq(newAuthor.getId()),
                eq(newAuthor.getName()),
                eq(newAuthor.getAge()),
                eq(author.getId())
        );
    }

    @Test
    public void deleteGeneratesCorrectSql() {
        final Integer authorId = 1;

        underTests.delete(authorId);

        verify(jdbcTemplate).update(
                eq("delete from authors where id = ?"),
                eq(authorId)
        );
    }
}
