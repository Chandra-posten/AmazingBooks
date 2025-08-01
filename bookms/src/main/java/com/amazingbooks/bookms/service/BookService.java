package com.amazingbooks.bookms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.amazingbooks.bookms.repository.BookRepository;
import com.amazingbooks.bookms.model.Book;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return this.bookRepository.findAll();
    }

    public ResponseEntity<Book> getBook(String isbn) {
        try {
            Optional<Book> book = bookRepository.findById(isbn);
            if (book.isPresent()) {
                return ResponseEntity.ok(book.get());
            } else {
                throw new Exception("Book not found with ISBN: " + isbn);
            }
        } catch (Exception e) {
            System.err.println("Error retrieving book: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        } 
    }

    public ResponseEntity<Book> addBook(Book book) {
        try {
            if (book.getIsbn() == null || book.getIsbn().isEmpty()) {
                throw new IllegalArgumentException("ISBN cannot be null or empty");
            } else if (this.bookRepository.existsById(book.getIsbn())) {
                throw new IllegalArgumentException("Book with this ISBN already exists");
            } else {
                Book newBook = bookRepository.save(book);
                return ResponseEntity.created(URI.create(newBook.getIsbn().toString())).build();
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Error adding book: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
        
    }

    public ResponseEntity<Book> editBook(Book book) {
        try {
            Optional<Book> existingBook = bookRepository.findById(book.getIsbn());
            if (existingBook.isPresent()) {
                Book updatedBook = bookRepository.save(book);
                return ResponseEntity.ok(updatedBook);
            } else {
                throw new Exception("Book not found with ISBN: " + book.getIsbn());
            }
        } catch (Exception e) {
            System.err.println("Error updating book: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<Book> issueBook(String isbn, Integer noOfCopies) {
        try {
            Optional<Book> existingBook = bookRepository.findById(isbn);
            if (existingBook.isPresent()) {
                Book updatedBook = existingBook.get();
                if (updatedBook.getIssuedCopies() + noOfCopies > updatedBook.getTotalCopies()) {
                    throw new Exception("Not enough copies available to issue");
                }
                updatedBook.setIssuedCopies(updatedBook.getIssuedCopies() + noOfCopies);
                bookRepository.save(updatedBook);
                return ResponseEntity.ok(updatedBook);
            } else {
                throw new Exception("Book not found with ISBN: " + isbn);
            }
        } catch (Exception e) {
            System.err.println("Error issuing book: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    public void deleteBook(String isbn) {
        try {
            if (!bookRepository.existsById(isbn)) {
                throw new Exception("Book not found with isbn: " + isbn);
            }
            bookRepository.deleteById(isbn);
            System.out.println("Book with isbn " + isbn + " deleted successfully");
        } catch (Exception e) {
            System.err.println("Error deleting book: " + e.getMessage());
        }
    }

}