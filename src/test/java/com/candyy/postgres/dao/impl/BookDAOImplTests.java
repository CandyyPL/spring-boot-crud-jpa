package com.candyy.postgres.dao.impl;

import com.candyy.postgres.TestDataUtil;
import com.candyy.postgres.domain.Book;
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
public class BookDAOImplTests {
    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private BookDAOImpl underTests;

    @Test
    public void createBookGeneratesCorrectSQL() {
        final Integer author_id = 1;

        Book book = TestDataUtil.createTestBook(author_id);
        underTests.create(book);

        verify(jdbcTemplate).update(
                eq("insert into books (isbn, title, author_id) values (?, ?, ?)"),
                eq(book.getIsbn()),
                eq(book.getTitle()),
                eq(author_id)
        );
    }

    @Test
    public void findOneGeneratesCorrectSql() {
        final String isbn = "1";

        underTests.findOne(isbn);

        verify(jdbcTemplate).query(
                eq("select isbn, title, author_id from books where isbn = ? limit 1"),
                ArgumentMatchers.<BookDAOImpl.BookRowMapper>any(),
                eq(isbn)
        );
    }

    @Test
    public void findManyGeneratesCorrectSql() {
        underTests.findMany();

        verify(jdbcTemplate).query(
                eq("select isbn, title, author_id from books"),
                ArgumentMatchers.<BookDAOImpl.BookRowMapper>any()
        );
    }

    @Test
    public void updateGeneratesCorrectSql() {
        final Integer authorId = 1;

        Book book = TestDataUtil.createTestBook(authorId);
        underTests.create(book);

        final String newIsbn = "2";
        final String newTitle = "LoTR";
        final Integer newAuthorId = 2;

        Book newBook = Book.builder().isbn(newIsbn).title(newTitle).authorId(newAuthorId).build();

        underTests.update(book.getIsbn(), newBook);

        verify(jdbcTemplate).update(
                eq("update books set isbn = ?, title = ?, author_id = ? where isbn = ?"),
                eq(newBook.getIsbn()),
                eq(newBook.getTitle()),
                eq(newBook.getAuthorId()),
                eq(book.getIsbn())
        );
    }

    @Test
    public void deleteGeneratesCorrectSql() {
        final String bookIsbn = "1";

        underTests.delete(bookIsbn);

        verify(jdbcTemplate).update(
                eq("delete from books where isbn = ?"),
                eq(bookIsbn)
        );
    }
}
