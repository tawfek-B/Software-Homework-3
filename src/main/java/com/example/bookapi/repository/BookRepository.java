package com.example.bookapi.repository;

import com.example.bookapi.model.Book;

import java.util.List;

/** Data layer contract: storage only, no business rules. */
public interface BookRepository {
    List<Book> findAll();

    Book save(Book book);

    /** @return true if a book was removed, false if no book had this id */
    boolean deleteById(Long id);
}
