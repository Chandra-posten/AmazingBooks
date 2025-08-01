package com.amazingbooks.bookms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.amazingbooks.bookms.model.Book;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, String> {
}