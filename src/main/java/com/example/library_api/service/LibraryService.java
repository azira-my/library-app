package com.example.library_api.service;

import com.example.library_api.model.Book;
import com.example.library_api.model.Borrower;
import com.example.library_api.repository.BookRepository;
import com.example.library_api.repository.BorrowerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {

    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;

    public LibraryService(BookRepository bookRepository, BorrowerRepository borrowerRepository) {
        this.bookRepository = bookRepository;
        this.borrowerRepository = borrowerRepository;
    }
    
    //Registerbook

    public Book registerBook(Book book) {
        List<Book> existingBooks = bookRepository.findByIsbn(book.getIsbn());

        if (!existingBooks.isEmpty()) {
            Book existing = existingBooks.get(0);
            if (!existing.getTitle().equals(book.getTitle()) || !existing.getAuthor().equals(book.getAuthor())) {
                throw new IllegalArgumentException("A book with this ISBN already exists with a different title/author.");
            }
        }

        return bookRepository.save(book);
    }


    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Register borrower
    public Borrower registerBorrower(Borrower borrower) {
        Optional<Borrower> existing = borrowerRepository.findByEmail(borrower.getEmail());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Email is already registered.");
        }
        return borrowerRepository.save(borrower);
    }


    // Borrow book
    public String borrowBook(Long borrowerId, Long bookId) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        Optional<Borrower> borrowerOpt = borrowerRepository.findById(borrowerId);

        if (bookOpt.isEmpty()) return "Book not found.";
        if (borrowerOpt.isEmpty()) return "Borrower not found.";

        Book book = bookOpt.get();

        if (book.isBorrowed()) return "Book is already borrowed.";

        book.setBorrowed(true);
        bookRepository.save(book);

        return "Book borrowed successfully.";
    }

    // Return book
    public String returnBook(Long borrowerId, Long bookId) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        Optional<Borrower> borrowerOpt = borrowerRepository.findById(borrowerId);

        if (bookOpt.isEmpty()) return "Book not found.";
        if (borrowerOpt.isEmpty()) return "Borrower not found.";

        Book book = bookOpt.get();

        if (!book.isBorrowed()) return "Book is not currently borrowed.";

        book.setBorrowed(false);
        bookRepository.save(book);

        return "Book returned successfully.";
    }
    
    
}
