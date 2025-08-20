package com.example.library_api.controller;

import com.example.library_api.model.Borrower;
import com.example.library_api.service.LibraryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Borrower", description = "Operations related to books")
@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {

    private final LibraryService libraryService;

    public BorrowerController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @Operation(summary = "Register a new borrower to the library")
    @ApiResponse(responseCode = "200", description = "Borrower registered successfully")
    @PostMapping
    public ResponseEntity<Borrower> registerBorrower(@Valid @RequestBody Borrower borrower) {
        Borrower saved = libraryService.registerBorrower(borrower);
        return ResponseEntity.ok(saved);
    }
}
