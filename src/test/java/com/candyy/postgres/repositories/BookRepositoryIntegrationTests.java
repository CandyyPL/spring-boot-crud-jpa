package com.candyy.postgres.repositories;

import com.candyy.postgres.TestDataUtil;
import com.candyy.postgres.entities.Author;
import com.candyy.postgres.entities.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookRepositoryIntegrationTests {
    private final BookRepository underTests;
    private final AuthorRepository authorRepository;

    @Autowired
    public BookRepositoryIntegrationTests(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.underTests = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Test
    public void bookCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthor();
        Book book = TestDataUtil.createTestBook(author);

        Book savedBook = underTests.save(book);

        Optional<Book> result = underTests.findById(book.getIsbn());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(savedBook);
    }

    @Test
    public void manyBooksCreatedAndRecalled() {
        List<Book> books = new ArrayList<>();

        for (var i = 0; i < 3; i++) {
            Author author = TestDataUtil.createTestAuthor();
            Book book = TestDataUtil.createTestBook(author);
            book.setIsbn(Integer.toString(i));

            Book savedBook = underTests.save(book);
            books.add(savedBook);
        }

        Iterable<Book> result = underTests.findAll();

        assertThat(result).hasSize(3);
        assertThat(result).containsExactlyElementsOf(books);
    }

    @Test
    public void bookCreatedUpdatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthor();

        Book book = TestDataUtil.createTestBook(author);
        Book savedBook = underTests.save(book);

        final String newTitle = "LoTR";

        savedBook.setTitle(newTitle);

        savedBook = underTests.save(savedBook);

        Optional<Book> result = underTests.findById(savedBook.getIsbn());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(savedBook);
    }

    @Test
    public void bookCreatedAndDeleted() {
        Author author = TestDataUtil.createTestAuthor();

        Book book = TestDataUtil.createTestBook(author);
        Book savedBook = underTests.save(book);

        underTests.deleteById(savedBook.getIsbn());

        Optional<Book> result = underTests.findById(savedBook.getIsbn());

        assertThat(result).isEmpty();
    }
}
