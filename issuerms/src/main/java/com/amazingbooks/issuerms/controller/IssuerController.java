package com.amazingbooks.issuerms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.ResponseEntity;
import com.amazingbooks.issuerms.model.Issuer;
import com.amazingbooks.issuerms.service.IssuerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;
import com.amazingbooks.issuerms.model.BookDetails;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Optional;


@RestController
@RequestMapping("/api/v1/issuers")
public class IssuerController {

    private final IssuerService issuerService;
    
    @Autowired
    public IssuerController(IssuerService issuerService) {
        this.issuerService = issuerService;
    }

    @GetMapping
    public List<Issuer> getAllIssuerDetails() {
        return issuerService.getAllIssuerDetails();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Issuer> getIssuerById(@PathVariable int id) {
        return issuerService.getIssuerById(id);
    }

    @PostMapping("/issue")
    public ResponseEntity<Issuer> issueBookToCustomer(@RequestBody Issuer issuer) {
        return issuerService.issueBookToCustomer(issuer);
    }

}