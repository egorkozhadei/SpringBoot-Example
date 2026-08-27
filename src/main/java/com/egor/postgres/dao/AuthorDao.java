package com.egor.postgres.dao;

import com.egor.postgres.domain.Author;

import java.util.List;
import java.util.Optional;

public interface AuthorDao {
    void create(Author author);

    Optional<Author> findOne(long id);

    List<Author> find();

    void update(long id, Author author);

    void delete(long id);
}
