package com.examen.books_api.infrastructure.persistence.sqlserver.book;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.examen.books_api.domain.entities.Book;
import com.examen.books_api.domain.repositories.BookRepository;
import com.examen.books_api.infrastructure.entities.BookEntity;
import com.examen.books_api.infrastructure.persistence.mapper.BookInfraMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class BookRepositoryImpl implements BookRepository {

    private final BookJpaRepository jpaRepository;
    private final BookInfraMapper mapper;

    @Override
    public Book save(Book book) {
        BookEntity entity = mapper.toEntity(book);
        BookEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Book> findById(UUID id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Book> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Book update(Book book) {
        BookEntity entity = mapper.toEntity(book);
        BookEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public boolean existsBySku(String sku) {
        return jpaRepository.existsBySku(sku);
    }

    @Override
    public boolean existsBySkuAndIdNot(String sku, UUID id) {
        return jpaRepository.existsBySkuAndIdNot(sku, id);
    }

    @Override
    public List<Book> findByNameContainingIgnoreCase(String name) {
        return jpaRepository.findByNameContainingIgnoreCase(name).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Book> findByEmailContainingIgnoreCase(String email) {
        return jpaRepository.findByEmailContainingIgnoreCase(email).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Book> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email) {
        return jpaRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(name, email)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
