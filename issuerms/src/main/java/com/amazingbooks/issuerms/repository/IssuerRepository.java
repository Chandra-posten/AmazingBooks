package com.amazingbooks.issuerms.repository;
import com.amazingbooks.issuerms.model.Issuer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface IssuerRepository extends JpaRepository<Issuer, Integer> {
    Optional<Issuer> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
    Optional<Issuer> findByCustId(String custId);
    boolean existsByCustId(String custId);
}
