package com.examen.books_api.domain.repositories;

import com.examen.books_api.domain.entities.Book;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookRepository {

    Book save(Book book);

    Optional<Book> findById(UUID id);

    List<Book> findAll();

    Book update(Book book);

    void deleteById(UUID id);

    boolean existsById(UUID id);

    boolean existsBySku(String sku);

    boolean existsBySkuAndIdNot(String sku, UUID id);

    List<Book> findByNameContainingIgnoreCase(String name);

    List<Book> findByEmailContainingIgnoreCase(String email);

    List<Book> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);
}
