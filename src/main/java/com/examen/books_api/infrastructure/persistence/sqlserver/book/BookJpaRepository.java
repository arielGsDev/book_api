package com.examen.books_api.infrastructure.persistence.sqlserver.book;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examen.books_api.infrastructure.entities.BookEntity;

public interface BookJpaRepository extends JpaRepository<BookEntity, UUID> {

    boolean existsBySku(String sku);

    boolean existsBySkuAndIdNot(String sku, UUID id);

    List<BookEntity> findByNameContainingIgnoreCase(String name);

    List<BookEntity> findByEmailContainingIgnoreCase(String email);

    List<BookEntity> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);
}
