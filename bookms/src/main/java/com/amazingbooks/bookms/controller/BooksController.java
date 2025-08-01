package com.amazingbooks.bookms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.ResponseEntity;
import com.amazingbooks.bookms.service.BookService;
import com.amazingbooks.bookms.model.Book;
import java.util.List;

class IssueRequest {
    public int noOfCopies;
}

@RestController
@RequestMapping("/api/v1/books")
public class BooksController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getBooks() {
        return bookService.getAllBooks();
    }
    
    @GetMapping("/{isbn}")
    public ResponseEntity<Book> getBook(@PathVariable String isbn) {
        return this.bookService.getBook(isbn);
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return this.bookService.addBook(book);
    }

    @PutMapping("/{isbn}")
    public ResponseEntity<Book> editBook(@PathVariable String isbn, @RequestBody Book book) {
        book.setIsbn(isbn);
        return this.bookService.editBook(book);
    }

    @PutMapping("/issue/{isbn}")
    public ResponseEntity<Book> issueBook(@PathVariable String isbn, @RequestBody IssueRequest issueRequest) {
        System.out.println("Issuing book with ISBN: " + isbn);
        return this.bookService.issueBook(isbn, issueRequest.noOfCopies);
    }

    @DeleteMapping("/{isbn}")
    public void deleteBook(@PathVariable String isbn) {
        this.bookService.deleteBook(isbn);
    }
}
