package com.candyy.postgres.dao.impl;

import com.candyy.postgres.dao.AuthorDAO;
import com.candyy.postgres.domain.Author;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Component
public class AuthorDAOImpl implements AuthorDAO {
    private final JdbcTemplate jdbcTemplate;

    public AuthorDAOImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void create(Author author) {
        jdbcTemplate.update("insert into authors (id, name, age) values (?, ?, ?)",
                author.getId(), author.getName(), author.getAge());
    }

    @Override
    public Optional<Author> findOne(Integer authorId) {
        List<Author> results = jdbcTemplate.query("select id, name, age from authors where id = ? limit 1",
                new AuthorRowMapper(), authorId);

        return results.stream().findFirst();
    }

    @Override
    public List<Author> findMany() {
        List<Author> results = jdbcTemplate.query("select id, name, age from authors", new AuthorRowMapper());

        return results.stream().toList();
    }

    @Override
    public void update(Integer authorId, Author newAuthor) {
        jdbcTemplate.update("update authors set id = ?, name = ?, age = ? where id = ?",
                newAuthor.getId(), newAuthor.getName(), newAuthor.getAge(), authorId);
    }

    @Override
    public void delete(Integer authorId) {
        jdbcTemplate.update("delete from authors where id = ?", authorId);
    }

    public static class AuthorRowMapper implements RowMapper<Author> {
        @Override
        public Author mapRow(ResultSet rs, int rowNum) throws SQLException {
            return Author.builder()
                    .id(rs.getInt("id"))
                    .name(rs.getString("name"))
                    .age(rs.getInt("age"))
                    .build();
        }
    }
}
