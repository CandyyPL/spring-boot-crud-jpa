package com.candyy.postgres;

import com.candyy.postgres.domain.Author;
import com.candyy.postgres.domain.Book;

public final class TestDataUtil {

    public static final Integer authorId = 1;
    public static final String authorName = "John";
    public static final Integer authorAge = 21;

    public static final String bookIsbn = "1";
    public static final String bookTitle = "Witcher";

    private TestDataUtil() {}

    public static Author createTestAuthor() {
        return Author.builder()
                .id(authorId)
                .name(authorName)
                .age(authorAge)
                .build();
    }

    public static Book createTestBook(final Integer authorId) {
        return Book.builder()
                .isbn(bookIsbn)
                .title(bookTitle)
                .authorId(authorId)
                .build();
    }
}
