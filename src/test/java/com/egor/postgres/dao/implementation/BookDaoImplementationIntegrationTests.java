package com.egor.postgres.dao.implementation;

import com.egor.postgres.TestDataUtil;
import com.egor.postgres.domain.Author;
import com.egor.postgres.domain.Book;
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
public class BookDaoImplementationIntegrationTests {
    private AuthorDaoImplementation authorDao;
    private BookDaoImplementation sut;

    @Autowired
    public BookDaoImplementationIntegrationTests(BookDaoImplementation sut, AuthorDaoImplementation authorDao) {
        this.sut = sut;
        this.authorDao = authorDao;
    }

    @Test
    public void testThatBookCanBeCreatedAndRecalled() {
        Author author = TestDataUtil.getTestAuthorA();
        authorDao.create(author);

        Book book = TestDataUtil.getTestBookA();
        book.setAuthorId(author.getId());

        sut.create(book);
        Optional<Book> result = sut.findOne(book.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(book);
    }

    @Test
    public void testThatMultipleBooksCanBeCreatedAndRecalled() {
        Author author = TestDataUtil.getTestAuthorA();
        authorDao.create(author);

        Book bookA = TestDataUtil.getTestBookA();
        Book bookB = TestDataUtil.getTestBookB();
        Book bookC = TestDataUtil.getTestBookC();
        bookA.setAuthorId(author.getId());
        bookB.setAuthorId(author.getId());
        bookC.setAuthorId(author.getId());
        sut.create(bookA);
        sut.create(bookB);
        sut.create(bookC);

        List<Book> result = sut.find();

        assertThat(result).hasSize(3).contains(bookA, bookB, bookC);
    }

    @Test
    public void testThatBookCanBeUpdated() {
        Author author = TestDataUtil.getTestAuthorA();
        authorDao.create(author);
        Book book = TestDataUtil.getTestBookA();
        book.setAuthorId(author.getId());
        sut.create(book);
        book.setTitle("UPDATED");
        sut.update(book.getIsbn(), book);

        Optional<Book> result = sut.findOne(book.getIsbn());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(book);
    }

    @Test
    public void testThatBookCanBeDeleted() {
        Author author = TestDataUtil.getTestAuthorA();
        authorDao.create(author);
        Book book = TestDataUtil.getTestBookA();
        book.setAuthorId(author.getId());
        sut.create(book);
        sut.delete(book.getIsbn());

        Optional<Book> result = sut.findOne(book.getIsbn());

        assertThat(result).isEmpty();
    }
}
