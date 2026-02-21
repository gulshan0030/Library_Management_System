package com.codekerdos.librarymanagement.service;


import com.codekerdos.librarymanagement.entity.Book;

import java.util.List;

/**
 * BookService defines the business logic for managing books in the library.
 * It provides methods for adding, retrieving, updating, deleting, and searching for books.
 */
public interface BookService {
    Book addBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book updateBook(Long id, Book updatedBook);
    boolean deleteBook(Long id);
    List<Book> searchByTitle(String title);
    List<Book> getBooksByCategory(String category);
}
