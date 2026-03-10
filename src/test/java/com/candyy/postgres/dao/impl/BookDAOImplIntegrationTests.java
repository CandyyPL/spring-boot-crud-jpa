package com.candyy.postgres.dao.impl;

import com.candyy.postgres.TestDataUtil;
import com.candyy.postgres.domain.Author;
import com.candyy.postgres.domain.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookDAOImplIntegrationTests {
    private final BookDAOImpl underTests;
    private final AuthorDAOImpl authorDAOImpl;

    @Autowired
    public BookDAOImplIntegrationTests(BookDAOImpl bookDAOImpl, AuthorDAOImpl authorDAOImpl) {
        this.underTests = bookDAOImpl;
        this.authorDAOImpl = authorDAOImpl;
    }

    @Test
    public void bookCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthor();
        Book book = TestDataUtil.createTestBook(author.getId());

        authorDAOImpl.create(author);
        underTests.create(book);
        Optional<Book> result = underTests.findOne(book.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(book);
    }

    @Test
    public void manyBooksCreatedAndRecalled() {
        for (var i = 0; i < 3; i++) {
            Author author = TestDataUtil.createTestAuthor();
            author.setId(i);

            authorDAOImpl.create(author);

            Book book = TestDataUtil.createTestBook(author.getId());
            book.setIsbn(Integer.toString(i));

            underTests.create(book);
        }

        List<Book> result = underTests.findMany();

        assertThat(result).hasSize(3);
        assertThat(result).containsExactlyElementsOf(result);
    }

    @Test
    public void bookCreatedUpdatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthor();
        authorDAOImpl.create(author);

        Author newAuthor = TestDataUtil.createTestAuthor();
        newAuthor.setId(2);
        authorDAOImpl.create(newAuthor);

        Book book = TestDataUtil.createTestBook(author.getId());
        underTests.create(book);

        final String newIsbn = "2";
        final String newTitle = "LoTR";
        final Integer newAuthorId = 2;

        Book newBook = Book.builder().isbn(newIsbn).title(newTitle).authorId(newAuthorId).build();

        underTests.update(book.getIsbn(), newBook);

        Optional<Book> result = underTests.findOne(newBook.getIsbn());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(newBook);
    }

    @Test
    public void bookCreatedAndDeleted() {
        Author author = TestDataUtil.createTestAuthor();
        authorDAOImpl.create(author);

        Book book = TestDataUtil.createTestBook(author.getId());
        underTests.create(book);

        underTests.delete(book.getIsbn());

        Optional<Book> result = underTests.findOne(book.getIsbn());

        assertThat(result).isEmpty();
    }
}
