package com.examen.books_api.api.controllers;

import com.examen.books_api.application.dtos.CreateBookRequest;
import com.examen.books_api.application.dtos.BookResponse;
import com.examen.books_api.application.dtos.UpdateBookRequest;
import com.examen.books_api.application.services.BookService;

import lombok.RequiredArgsConstructor;

import com.examen.books_api.api.shared.response.ApiResponse;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    
    @PostMapping
    public ResponseEntity<ApiResponse<BookResponse>> create(@RequestBody CreateBookRequest request) {
        BookResponse data = bookService.create(request);
        ApiResponse<BookResponse> response = ApiResponse.success("Book created successfully", data);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponse>> findById(@PathVariable UUID id) {
        BookResponse data = bookService.findById(id);
        return ResponseEntity.ok(ApiResponse.success("Book found successfully", data));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BookResponse>>> findAll() {
        List<BookResponse> data = bookService.findAll();
        return ResponseEntity.ok(ApiResponse.success("Books retrieved successfully", data));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<BookResponse>>> findByNameOrEmail(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email) {
        List<BookResponse> data = bookService.findByNameOrEmail(name, email);
        return ResponseEntity.ok(ApiResponse.success("Books retrieved successfully", data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponse>> update(@PathVariable UUID id, @RequestBody UpdateBookRequest request) {
        BookResponse data = bookService.update(id, request);
        return ResponseEntity.ok(ApiResponse.success("Book updated successfully", data));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponse>> patch(@PathVariable UUID id, @RequestBody UpdateBookRequest request) {
        BookResponse data = bookService.patch(id, request);
        return ResponseEntity.ok(ApiResponse.success("Book updated successfully", data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable UUID id) {
        bookService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Book deleted successfully", null));
    }
}
