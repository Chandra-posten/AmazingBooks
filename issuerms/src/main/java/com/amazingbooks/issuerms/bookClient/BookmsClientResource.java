package com.amazingbooks.issuerms.bookClient;

import com.amazingbooks.issuerms.model.BookDetails;
import com.amazingbooks.issuerms.model.Issuer;
import com.amazingbooks.issuerms.model.IssueCopies;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.web.reactive.function.client.WebClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import reactor.core.publisher.Mono;
import java.util.List;

@RestController
@RequestMapping("/api/v1/issuers/books")
public class BookmsClientResource {

    private WebClient webClient;
    
    @Autowired
    public BookmsClientResource(WebClient webClient) {
        this.webClient = webClient;
    }

    @GetMapping("/{isbn}")
    @CircuitBreaker(name = "book-ms-client", fallbackMethod = "getBookFallback")
    public Mono<BookDetails> getBookByIsbn(@PathVariable("isbn") String isbn) {
        return webClient.get()
                .uri("/api/v1/books/{isbn}", isbn)
                .retrieve()
                .bodyToMono(BookDetails.class)
                .map(book -> {
                    book.setAvailableCopies(book.getTotalCopies() - book.getIssuedCopies());
                    return book;
                });
    }
    
    @PutMapping("/issue/{isbn}")
    @CircuitBreaker(name = "book-ms-client", fallbackMethod = "getBookIssueFallback")
    public Mono<Object> updateBookIssue(@PathVariable String isbn, @RequestBody IssueCopies issueCopies) {
        return webClient.put()
                .uri("/api/v1/books/issue/{isbn}", isbn)
                .bodyValue(issueCopies)
                .retrieve()
                .bodyToMono(Object.class);
    }

    public Mono getBookFallback(String isbn, Throwable e) {
        System.err.println("Circuit breaker is open, returning fallback response for ISBN: " + isbn);
        return Mono.just("Fallback Book");
    }

    public Mono<Object> getBookIssueFallback(String isbn, Integer noOfCopies, Throwable e) {
        System.err.println("Circuit breaker is open, returning fallback response for book issue with ISBN: " + isbn + " and copies: " + noOfCopies);
        System.err.println("Error message --------: " + e.getMessage());
        return Mono.just("Fallback response: Unable to issue book at this time.");
    }
}
