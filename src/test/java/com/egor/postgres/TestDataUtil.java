package com.egor.postgres;

import com.egor.postgres.domain.Author;
import com.egor.postgres.domain.Book;

public final class TestDataUtil {
    private TestDataUtil() {}


    public static Author getTestAuthorA() {
        return Author.builder()
                .id(1L)
                .name("Abigail Rose")
                .age(80)
                .build();
    }

    public static Author getTestAuthorB() {
        return Author.builder()
                .id(2L)
                .name("Abigail Rose")
                .age(82)
                .build();
    }

    public static Author getTestAuthorC() {
        return Author.builder()
                .id(3L)
                .name("Abigail Rose")
                .age(83)
                .build();
    }

    public static Book getTestBookA() {
        return Book.builder()
                .isbn("978-1-2345-6789-0")
                .title("The Shadow in the Attic")
                .authorId(1L)
                .build();
    }

    public static Book getTestBookB() {
        return Book.builder()
                .isbn("978-1-2345-6789-1")
                .title("The Shadow in the Attic 2")
                .authorId(1L)
                .build();
    }

    public static Book getTestBookC() {
        return Book.builder()
                .isbn("978-1-2345-6789-2")
                .title("The Shadow in the Attic 3")
                .authorId(1L)
                .build();
    }
}
