package com.example.library_api.repository;

import com.example.library_api.model.Borrower;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BorrowerRepository extends JpaRepository<Borrower, Long> {

	Optional<Borrower> findByEmail(String email);
    // Add custom queries
}
