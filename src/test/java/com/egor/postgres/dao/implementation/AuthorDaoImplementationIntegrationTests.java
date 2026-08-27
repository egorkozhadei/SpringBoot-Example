package com.egor.postgres.dao.implementation;

import com.egor.postgres.TestDataUtil;
import com.egor.postgres.domain.Author;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class AuthorDaoImplementationIntegrationTests {
    private AuthorDaoImplementation sut;

    @Autowired
    public AuthorDaoImplementationIntegrationTests(AuthorDaoImplementation sut) {
        this.sut = sut;
    }

    @Test
    public void testThatAuthorCanBeCreatedAndRecalled() {
        Author author = TestDataUtil.getTestAuthorA();
        sut.create(author);
        Optional<Author> result = sut.findOne(author.getId());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(author);
    }

    @Test
    public void testThatMultipleAuthorsCanBeCreatedAndRecalled() {
        Author authorA = TestDataUtil.getTestAuthorA();
        Author authorB = TestDataUtil.getTestAuthorB();
        Author authorC = TestDataUtil.getTestAuthorC();
        sut.create(authorA);
        sut.create(authorB);
        sut.create(authorC);

        List<Author> result = sut.find();
        assertThat(result).hasSize(3).contains(authorA, authorB, authorC);
    }

    @Test
    public void testThatAuthorCanBeUpdated() {
        Author authorA = TestDataUtil.getTestAuthorA();
        sut.create(authorA);
        authorA.setName("UPDATED");
        sut.update(authorA.getId(), authorA);
        Optional<Author> result = sut.findOne(authorA.getId());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(authorA);
    }

    @Test
    public void testThatAuthorCanBeDeleted() {
        Author author = TestDataUtil.getTestAuthorA();
        sut.create(author);
        sut.delete(author.getId());

        Optional<Author> result = sut.findOne(author.getId());

        assertThat(result).isEmpty();
    }
}
