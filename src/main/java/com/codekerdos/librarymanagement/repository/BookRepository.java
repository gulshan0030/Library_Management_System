package com.codekerdos.librarymanagement.repository;

import com.codekerdos.librarymanagement.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * BookRepository is a Spring Data JPA repository interface for managing Book entities.
 * It provides methods for performing CRUD operations and custom queries on the books table.
 */
public interface BookRepository extends JpaRepository<Book, Long> {


        List<Book> findByTitleContainingIgnoreCase(String title);

        List<Book> findByCategoryIgnoreCase(String category);
    }


