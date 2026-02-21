package com.codekerdos.librarymanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;


/**
 * Book entity represents a book in the library management system.
 * It contains fields for book details such as title, author, category, price, and cover image path.
 */
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String author;

    private String category;

    private Double price;

    // store file path of uploaded cover image
    private String coverImagePath;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Book() {}

    public Book(String title, String author, String category, Double price) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
    }

    // Getters and Setters (generate using IDE)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getCoverImagePath() { return coverImagePath; }
    public void setCoverImagePath(String coverImagePath) { this.coverImagePath = coverImagePath; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

