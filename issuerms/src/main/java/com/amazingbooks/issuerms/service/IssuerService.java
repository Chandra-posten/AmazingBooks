package com.amazingbooks.issuerms.service;

import com.amazingbooks.issuerms.model.Issuer;
import com.amazingbooks.issuerms.model.IssueCopies;
import com.amazingbooks.issuerms.repository.IssuerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.amazingbooks.issuerms.bookClient.BookmsClientResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.reactive.function.client.WebClient;
import java.net.URI;


@Service
public class IssuerService {

    private final IssuerRepository issuerRepository;
    private final WebClient webClient;

    @Autowired
    public IssuerService(IssuerRepository issuerRepository, WebClient.Builder webClientBuilder) {
        this.issuerRepository = issuerRepository;
        this.webClient = webClientBuilder.build();
    }

    public List<Issuer> getAllIssuerDetails() {
        return issuerRepository.findAll();
    }

    public ResponseEntity<Issuer> getIssuerById(int id) {
        Optional<Issuer> issuer = issuerRepository.findById(id);
        if (issuer.isPresent()) {
            return ResponseEntity.ok(issuer.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    public ResponseEntity<Issuer> issueBookToCustomer(Issuer issuer) {
        try {
            if (issuer.getIsbn() == null || issuer.getIsbn().isEmpty() || !issuerRepository.existsByIsbn(issuer.getIsbn())) {
                throw new IllegalArgumentException("Issuer ISBN "+ issuer.getIsbn() + " not found");
            }
            if (issuer.getCustId() == null || issuer.getCustId().isEmpty()) {
                throw new IllegalArgumentException("CustId " + issuer.getCustId() + " not found");
            }
            if (issuer.getNoOfCopies() <= 0) {
                throw new IllegalArgumentException("Number of copies must be greater than zero");
            }
            Issuer newIssue = issuerRepository.save(issuer);
            BookmsClientResource bookmsClient = new BookmsClientResource(webClient);
            IssueCopies issueCopies = new IssueCopies();
            issueCopies.setNoOfCopies(issuer.getNoOfCopies());
            bookmsClient.updateBookIssue(issuer.getIsbn(), issueCopies);
            return ResponseEntity.created(URI.create(String.valueOf(newIssue.getId()))).build();
        } catch (IllegalArgumentException e) {
            System.err.println("Error issuing book: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    public void deleteIssuer(int id) {
        issuerRepository.deleteById(id);
    }
}
