package com.example.bookapi.service;

import com.example.bookapi.model.Book;

import java.util.List;

/** Logic layer contract: business rules and validation. */
public interface BookService {
    List<Book> getAllBooks();

    /** @throws com.example.bookapi.exception.InvalidBookException if title or author is blank */
    Book addBook(Book book);

    /** @throws com.example.bookapi.exception.BookNotFoundException if the id does not exist */
    void deleteBook(Long id);
}
