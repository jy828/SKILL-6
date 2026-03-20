package com.klu;


import java.util.*;

import org.springframework.web.bind.annotation.*;


@RestController
public class LibraryController {

    private List<Book> bookList = new ArrayList<>();

    // 1. Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 2. Total book count
    @GetMapping("/count")
    public int count() {
        return 100;
    }

    // 3. Sample price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4. List of book titles
    @GetMapping("/books")
    public List<String> books() {
        return Arrays.asList("Java", "Spring Boot", "Python", "Data Structures");
    }

    // 5. Book details by ID
    @GetMapping("/books/{id}")
    public String bookById(@PathVariable int id) {
        return "Book details for ID: " + id;
    }

    // 6. Search by title (RequestParam)
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for book: " + title;
    }

    // 7. Author path variable
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by: " + name;
    }

    // 8. Add book (POST JSON)
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully";
    }

    // 9. View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}
