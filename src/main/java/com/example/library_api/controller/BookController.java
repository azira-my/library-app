package com.example.library_api.controller;

import com.example.library_api.model.Book;
import com.example.library_api.service.LibraryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Books", description = "Operations related to books")
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final LibraryService libraryService;

    public BookController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    // Register a new book
    @Operation(summary = "Register a new book to the library")
    @ApiResponse(responseCode = "200", description = "Book registered successfully")
    @PostMapping
    public ResponseEntity<Book> registerBook(@Valid @RequestBody Book book) {
        book.setBorrowed(false); // Ensure it's available when created
        Book saved = libraryService.registerBook(book);
        return ResponseEntity.ok(saved);
    }

    // Get all books
    @Operation(summary = "Get a list of all books in the library")
    @ApiResponse(responseCode = "200", description = "Books retrieved successfully")
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(libraryService.getAllBooks());
    }

    // Borrow a book
    @Operation(summary = "Borrow a book by its ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Book borrowed successfully"),
        @ApiResponse(responseCode = "400", description = "Book is already borrowed"),
        @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PostMapping("/{bookId}/borrow")
    public ResponseEntity<String> borrowBook(@PathVariable Long bookId, @RequestParam Long borrowerId) {
        String message = libraryService.borrowBook(borrowerId, bookId);
        return message.contains("successfully")
                ? ResponseEntity.ok(message)
                : ResponseEntity.badRequest().body(message);
    }

    // Return a book
    @Operation(summary = "Return a borrowed book by its ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Book returned successfully"),
        @ApiResponse(responseCode = "400", description = "Book is not currently borrowed"),
        @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PostMapping("/{bookId}/return")
    public ResponseEntity<String> returnBook(@PathVariable Long bookId, @RequestParam Long borrowerId) {
        String message = libraryService.returnBook(borrowerId, bookId);
        return message.contains("successfully")
                ? ResponseEntity.ok(message)
                : ResponseEntity.badRequest().body(message);
    }
}
