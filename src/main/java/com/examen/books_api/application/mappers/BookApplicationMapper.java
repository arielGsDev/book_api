package com.examen.books_api.application.mappers;

import com.examen.books_api.application.dtos.CreateBookRequest;
import com.examen.books_api.application.dtos.BookResponse;
import com.examen.books_api.application.dtos.UpdateBookRequest;
import com.examen.books_api.domain.entities.Book;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class BookApplicationMapper {

    public Book toDomain(CreateBookRequest request) {
        Book book = new Book();
        book.setId(UUID.randomUUID());
        book.setName(request.getName());
        book.setDescription(request.getDescription());
        book.setSku(request.getSku());
        book.setPrice(request.getPrice());
        book.setStock(request.getStock());
        book.setCategory(request.getCategory());
        book.setActive(request.isActive());
        book.setEmail(request.getEmail());
        book.setCreatedAt(LocalDateTime.now());
        book.setUpdatedAt(LocalDateTime.now());
        return book;
    }

    public void applyUpdate(Book book, UpdateBookRequest request) {
        book.setName(request.getName());
        book.setDescription(request.getDescription());
        book.setSku(request.getSku());
        book.setPrice(request.getPrice());
        book.setStock(request.getStock());
        book.setCategory(request.getCategory());
        if (request.getActive() != null) {
            book.setActive(request.getActive());
        }
        book.setEmail(request.getEmail());
        book.setUpdatedAt(LocalDateTime.now());
    }

    public void applyPatch(Book book, UpdateBookRequest request) {
        if (request.getName() != null) {
            book.setName(request.getName());
        }
        if (request.getDescription() != null) {
            book.setDescription(request.getDescription());
        }
        if (request.getSku() != null) {
            book.setSku(request.getSku());
        }
        if (request.getPrice() != null) {
            book.setPrice(request.getPrice());
        }
        if (request.getStock() != null) {
            book.setStock(request.getStock());
        }
        if (request.getCategory() != null) {
            book.setCategory(request.getCategory());
        }
        if (request.getActive() != null) {
            book.setActive(request.getActive());
        }
        if (request.getEmail() != null) {
            book.setEmail(request.getEmail());
        }
        book.setUpdatedAt(LocalDateTime.now());
    }

    public BookResponse toResponse(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setName(book.getName());
        response.setDescription(book.getDescription());
        response.setSku(book.getSku());
        response.setPrice(book.getPrice());
        response.setStock(book.getStock());
        response.setCategory(book.getCategory());
        response.setActive(book.isActive());
        response.setEmail(book.getEmail());
        response.setCreatedAt(book.getCreatedAt());
        response.setUpdatedAt(book.getUpdatedAt());
        return response;
    }
}
