package com.egor.postgres;

import com.egor.postgres.domain.Author;
import com.egor.postgres.domain.Book;

public final class TestDataUtil {
    private TestDataUtil() {}


    public static Author getTestAuthorA() {
        return Author.builder()
                .name("Abigail Rose")
                .age(80)
                .build();
    }

    public static Author getTestAuthorB() {
        return Author.builder()
                .name("Abigail Rose")
                .age(82)
                .build();
    }

    public static Author getTestAuthorC() {
        return Author.builder()
                .name("Abigail Rose")
                .age(83)
                .build();
    }

    public static Book getTestBookA(final Author author) {
        return Book.builder()
                .isbn("978-1-2345-6789-0")
                .title("The Shadow in the Attic")
                .author(author)
                .build();
    }

    public static Book getTestBookB(final Author author) {
        return Book.builder()
                .isbn("978-1-2345-6789-1")
                .title("The Shadow in the Attic 2")
                .author(author)
                .build();
    }

    public static Book getTestBookC(final Author author) {
        return Book.builder()
                .isbn("978-1-2345-6789-2")
                .title("The Shadow in the Attic 3")
                .author(author)
                .build();
    }
}
