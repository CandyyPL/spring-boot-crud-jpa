package com.candyy.postgres.dao.impl;

import com.candyy.postgres.TestDataUtil;
import com.candyy.postgres.domain.Author;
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
public class AuthorDAOImplIntegrationTests {
    private final AuthorDAOImpl underTests;

    @Autowired
    public AuthorDAOImplIntegrationTests(AuthorDAOImpl authorDAOImpl) {
        this.underTests = authorDAOImpl;
    }

    @Test
    public void authorCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthor();

        underTests.create(author);
        Optional<Author> result = underTests.findOne(author.getId());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(author);
    }

    @Test
    public void manyAuthorsCreatedAndRecalled() {
        for (var i = 0; i < 3; i++) {
            Author author = TestDataUtil.createTestAuthor();
            author.setId(i);

            underTests.create(author);
        }

        List<Author> result = underTests.findMany();

        assertThat(result).hasSize(3);
        assertThat(result).containsExactlyElementsOf(result);
    }

    @Test
    public void authorCreatedUpdatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthor();
        underTests.create(author);

        final Integer newId = 2;
        final String newName = "Alice";
        final Integer newAge = 26;

        Author newAuthor = Author.builder().id(newId).name(newName).age(newAge).build();

        underTests.update(author.getId(), newAuthor);

        Optional<Author> result = underTests.findOne(newAuthor.getId());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(newAuthor);
    }

    @Test
    public void authorCreatedAndDeleted() {
        Author author = TestDataUtil.createTestAuthor();
        underTests.create(author);

        underTests.delete(author.getId());

        Optional<Author> result = underTests.findOne(author.getId());

        assertThat(result).isEmpty();
    }
}
