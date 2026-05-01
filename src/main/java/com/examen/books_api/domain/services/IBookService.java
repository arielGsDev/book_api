package com.examen.books_api.domain.services;

import java.util.List;
import java.util.UUID;

import com.examen.books_api.application.dtos.CreateBookRequest;
import com.examen.books_api.application.dtos.BookResponse;
import com.examen.books_api.application.dtos.UpdateBookRequest;

public interface IBookService {

    BookResponse create(CreateBookRequest request);

    BookResponse findById(UUID id);

    List<BookResponse> findAll();

    List<BookResponse> findByNameOrEmail(String name, String email);

    BookResponse update(UUID id, UpdateBookRequest request);

    BookResponse patch(UUID id, UpdateBookRequest request);

    void delete(UUID id);
}
