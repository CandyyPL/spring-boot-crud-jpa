package com.candyy.postgres.repositories;

import com.candyy.postgres.TestDataUtil;
import com.candyy.postgres.entities.Author;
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
public class AuthorRepositoryIntegrationTests {
    private final AuthorRepository underTests;

    @Autowired
    public AuthorRepositoryIntegrationTests(AuthorRepository authorRepository) {
        this.underTests = authorRepository;
    }

    @Test
    public void authorCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthor();

        underTests.save(author);
        Optional<Author> result = underTests.findById(author.getId());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(author);
    }

    @Test
    public void manyAuthorsCreatedAndRecalled() {
        List<Author> authors = new ArrayList<>();

        for (var i = 0; i < 3; i++) {
            Author author = TestDataUtil.createTestAuthor();

            Author savedAuthor = underTests.save(author);
            authors.add(savedAuthor);
        }

        Iterable<Author> result = underTests.findAll();

        assertThat(result).hasSize(3);
        assertThat(result).containsExactlyElementsOf(authors);
    }

    @Test
    public void authorCreatedUpdatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthor();
        Author savedAuthor = underTests.save(author);

        final String newName = "Alice";
        final Integer newAge = 26;

        savedAuthor.setName(newName);
        savedAuthor.setAge(newAge);

        savedAuthor = underTests.save(savedAuthor);

        Optional<Author> result = underTests.findById(savedAuthor.getId());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(savedAuthor);
    }

    @Test
    public void authorCreatedAndDeleted() {
        Author author = TestDataUtil.createTestAuthor();
        Author savedAuthor = underTests.save(author);

        underTests.deleteById(savedAuthor.getId());

        Optional<Author> result = underTests.findById(savedAuthor.getId());

        assertThat(result).isEmpty();
    }

    @Test
    public void authorsWithAgeLessThanRecalled() {
        Author authorA = TestDataUtil.createTestAuthor();
        authorA.setName("Robert");
        authorA.setAge(20);
        underTests.save(authorA);

        Author authorB = TestDataUtil.createTestAuthor();
        authorB.setName("William");
        authorB.setAge(30);
        underTests.save(authorB);

        Author authorC = TestDataUtil.createTestAuthor();
        authorC.setName("Leonardo");
        authorC.setAge(40);
        underTests.save(authorC);

        Iterable<Author> result = underTests.ageLessThan(35);

        assertThat(result).containsExactly(authorA, authorB);
    }

    @Test
    public void authorsWithAgeGreaterThanRecalled() {
        Author authorA = TestDataUtil.createTestAuthor();
        authorA.setName("Robert");
        authorA.setAge(20);
        underTests.save(authorA);

        Author authorB = TestDataUtil.createTestAuthor();
        authorB.setName("William");
        authorB.setAge(30);
        underTests.save(authorB);

        Author authorC = TestDataUtil.createTestAuthor();
        authorC.setName("Leonardo");
        authorC.setAge(40);
        underTests.save(authorC);

        Iterable<Author> result = underTests.findWithAgeGreaterThan(25);

        assertThat(result).containsExactly(authorB, authorC);
    }
}
