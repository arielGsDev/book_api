package com.examen.books_api.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.examen.books_api.domain.entities.Book;
import com.examen.books_api.infrastructure.entities.BookEntity;

@Component
public class BookInfraMapper {

    public BookEntity toEntity(Book book) {
        BookEntity entity = new BookEntity();
        entity.setId(book.getId());
        entity.setName(book.getName());
        entity.setDescription(book.getDescription());
        entity.setSku(book.getSku());
        entity.setPrice(book.getPrice());
        entity.setStock(book.getStock());
        entity.setCategory(book.getCategory());
        entity.setActive(book.isActive());
        entity.setEmail(book.getEmail());
        entity.setCreatedAt(book.getCreatedAt());
        entity.setUpdatedAt(book.getUpdatedAt());
        return entity;
    }

    public Book toDomain(BookEntity entity) {
        Book book = new Book();
        book.setId(entity.getId());
        book.setName(entity.getName());
        book.setDescription(entity.getDescription());
        book.setSku(entity.getSku());
        book.setPrice(entity.getPrice());
        book.setStock(entity.getStock());
        book.setCategory(entity.getCategory());
        book.setActive(entity.isActive());
        book.setEmail(entity.getEmail());
        book.setCreatedAt(entity.getCreatedAt());
        book.setUpdatedAt(entity.getUpdatedAt());
        return book;
    }
}
