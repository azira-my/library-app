package com.example.library_api.repository;

import com.example.library_api.model.Book;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // Add custom queries

	List<Book> findByIsbn(String isbn);
}


