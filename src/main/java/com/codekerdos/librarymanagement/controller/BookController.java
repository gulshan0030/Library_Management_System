package com.codekerdos.librarymanagement.controller;


import com.codekerdos.librarymanagement.entity.Book;
import com.codekerdos.librarymanagement.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * BookController handles all web requests related to book management, including
 * listing, adding, editing, deleting, and searching for books.
 */
@Controller
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Home Page
    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("pageTitle", "Home");
        return "home";
    }

    // List All Books
    @GetMapping("/books")
    public String listBooks(Model model) {
        List<Book> allBooks = bookService.getAllBooks();
        model.addAttribute("books", allBooks);
        model.addAttribute("pageTitle", "All Books");
        return "books";
    }

    // View Book Details
    @GetMapping("/books/view/{id}")
    public String viewBook(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Book book = bookService.getBookById(id);
            model.addAttribute("book", book);
            model.addAttribute("pageTitle", "Book Details");
            return "view-book";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Book not found with ID: " + id);
            return "redirect:/books";
        }
    }

    // Show Add Book Form
    @GetMapping("/books/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("pageTitle", "Add Book");
        return "add-book";
    }

    // Save Book
    @PostMapping("/books/save")
    public String saveBook(@Valid @ModelAttribute("book") Book book,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes,
                           Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Add Book");
            return "add-book";
        }

        bookService.addBook(book);
        redirectAttributes.addFlashAttribute("successMessage", "Book added successfully.");
        return "redirect:/books";
    }

    // Show Edit Book Form
    @GetMapping("/books/edit/{id}")
    public String showEditBookForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Book book = bookService.getBookById(id);
            model.addAttribute("book", book);
            model.addAttribute("pageTitle", "Edit Book");
            return "edit-book";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Book not found with ID: " + id);
            return "redirect:/books";
        }
    }

    // Update Book
    @PostMapping("/books/update/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes,
                             Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Book");
            return "edit-book";
        }

        bookService.updateBook(id, book);
        redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully.");
        return "redirect:/books";
    }

    // Delete Book
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            bookService.deleteBook(id);
            redirectAttributes.addFlashAttribute("successMessage", "Book deleted successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Unable to delete. Book ID not found: " + id);
        }
        return "redirect:/books";
    }

    // Search Books by Title
    @GetMapping("/books/search")
    public String searchBooks(@RequestParam String title, Model model) {
        List<Book> results = bookService.searchByTitle(title);
        model.addAttribute("books", results);
        model.addAttribute("pageTitle", "Search Results");
        model.addAttribute("searchQuery", title);
        return "books";
    }

    // Filter Books by Category
    @GetMapping("/books/category")
    public String filterByCategory(@RequestParam String name, Model model) {
        List<Book> results = bookService.getBooksByCategory(name);
        model.addAttribute("books", results);
        model.addAttribute("pageTitle", "Category: " + name);
        model.addAttribute("categoryQuery", name);
        return "books";
    }
}
