package com.MahBookStore.backend.controller;


import com.MahBookStore.backend.dto.BookDTO;
import com.MahBookStore.backend.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Book Management", description = "Endpoints for managing books in the store")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    @Operation(summary = "Add a new book", description = "Stores a new book in the database")
    public ResponseEntity<BookDTO> createBook(@RequestBody BookDTO bookDTO) {
        return ResponseEntity.ok(bookService.createBook(bookDTO));
    }

    @GetMapping
    @Operation(summary = "Get all books", description = "Returns a list of all available books")
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/filter")
    @Operation(summary = "Filter books by price", description = "Returns books within a specific price range")
    public ResponseEntity<List<BookDTO>> getBooksByPrice(@RequestParam Double min, @RequestParam Double max) {
        return ResponseEntity.ok(bookService.getBooksByPriceRange(min, max));
    }
    @GetMapping("/{id}")
public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
    return ResponseEntity.ok(bookService.getBookById(id));
}

}