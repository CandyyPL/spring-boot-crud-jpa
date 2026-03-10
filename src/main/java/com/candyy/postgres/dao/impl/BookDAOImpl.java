package com.candyy.postgres.dao.impl;

import com.candyy.postgres.dao.BookDAO;
import com.candyy.postgres.domain.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Component
public class BookDAOImpl implements BookDAO {
    private final JdbcTemplate jdbcTemplate;

    public BookDAOImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void create(Book book) {
        jdbcTemplate.update("insert into books (isbn, title, author_id) values (?, ?, ?)",
                book.getIsbn(), book.getTitle(), book.getAuthorId());
    }

    @Override
    public Optional<Book> findOne(String isbn) {
        List<Book> results = jdbcTemplate.query("select isbn, title, author_id from books where isbn = ? limit 1", new BookRowMapper(), isbn);

        return results.stream().findFirst();
    }

    @Override
    public List<Book> findMany() {
        List<Book> results = jdbcTemplate.query("select isbn, title, author_id from books", new BookRowMapper());

        return results.stream().toList();
    }

    @Override
    public void update(String isbn, Book newBook) {
        jdbcTemplate.update("update books set isbn = ?, title = ?, author_id = ? where isbn = ?",
                newBook.getIsbn(), newBook.getTitle(), newBook.getAuthorId(), isbn);
    }

    @Override
    public void delete(String isbn) {
        jdbcTemplate.update("delete from books where isbn = ?", isbn);
    }

    public static class BookRowMapper implements RowMapper<Book> {

        @Override
        public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
            return Book.builder()
                    .isbn(rs.getString("isbn"))
                    .title(rs.getString("title"))
                    .authorId(rs.getInt("author_id"))
                    .build();
        }
    }
}
