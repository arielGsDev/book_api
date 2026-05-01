package com.examen.books_api.application.services;

import com.examen.books_api.application.dtos.CreateBookRequest;
import com.examen.books_api.application.dtos.BookResponse;
import com.examen.books_api.application.dtos.UpdateBookRequest;
import com.examen.books_api.application.exception.BadRequestException;
import com.examen.books_api.application.exception.ConflictException;
import com.examen.books_api.application.exception.NotFoundException;
import com.examen.books_api.application.mappers.BookApplicationMapper;
import com.examen.books_api.domain.entities.Book;
import com.examen.books_api.domain.repositories.BookRepository;
import com.examen.books_api.domain.services.IBookService;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService implements IBookService {

    private final BookRepository bookRepository;
    private final BookApplicationMapper bookApplicationMapper;

    @Override
    public BookResponse create(CreateBookRequest request) {
        validateRequiredFields(request.getName(), request.getSku(), request.getPrice(), request.getStock());
        validatePriceAndStock(request.getPrice(), request.getStock());
        validateEmail(request.getEmail());
        if (bookRepository.existsBySku(request.getSku())) {
            throw new ConflictException("SKU already exists: " + request.getSku());
        }

        Book book = bookApplicationMapper.toDomain(request);
        Book savedBook = bookRepository.save(book);
        return bookApplicationMapper.toResponse(savedBook);
    }

    @Override
    public BookResponse findById(UUID id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));
        return bookApplicationMapper.toResponse(book);
    }

    @Override
    public List<BookResponse> findAll() {
        return bookRepository.findAll()
                .stream()
                .map(bookApplicationMapper::toResponse)
                .toList();
    }

    @Override
    public BookResponse update(UUID id, UpdateBookRequest request) {
        Book currentBook = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));

        validateRequiredFields(request.getName(), request.getSku(), request.getPrice(), request.getStock());
        validatePriceAndStock(request.getPrice(), request.getStock());
        validateEmail(request.getEmail());

        if (bookRepository.existsBySkuAndIdNot(request.getSku(), id)) {
            throw new ConflictException("SKU already exists: " + request.getSku());
        }

        bookApplicationMapper.applyUpdate(currentBook, request);
        Book updatedBook = bookRepository.update(currentBook);
        return bookApplicationMapper.toResponse(updatedBook);
    }

    @Override
    public BookResponse patch(UUID id, UpdateBookRequest request) {
        Book currentBook = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));

        validatePartialRequest(request);
        if (request.getSku() != null && bookRepository.existsBySkuAndIdNot(request.getSku(), id)) {
            throw new ConflictException("SKU already exists: " + request.getSku());
        }

        bookApplicationMapper.applyPatch(currentBook, request);
        Book updatedBook = bookRepository.update(currentBook);
        return bookApplicationMapper.toResponse(updatedBook);
    }

    @Override
    public List<BookResponse> findByNameOrEmail(String name, String email) {
        if (isBlank(name) && isBlank(email)) {
            throw new BadRequestException("name or email is required");
        }

        List<Book> books;
        if (!isBlank(name) && !isBlank(email)) {
            books = bookRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(name, email);
        } else if (!isBlank(name)) {
            books = bookRepository.findByNameContainingIgnoreCase(name);
        } else {
            books = bookRepository.findByEmailContainingIgnoreCase(email);
        }

        return books.stream().map(bookApplicationMapper::toResponse).toList();
    }

    @Override
    public void delete(UUID id) {
        if (!bookRepository.existsById(id)) {
            throw new NotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }

    private void validateRequiredFields(String name, String sku, BigDecimal price, Integer stock) {
        if (isBlank(name)) {
            throw new BadRequestException("name is required");
        }
        if (isBlank(sku)) {
            throw new BadRequestException("sku is required");
        }
        if (price == null) {
            throw new BadRequestException("price is required");
        }
        if (stock == null) {
            throw new BadRequestException("stock is required");
        }
    }

    private void validatePriceAndStock(BigDecimal price, Integer stock) {
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("price must be greater than zero");
        }
        if (stock < 0) {
            throw new BadRequestException("stock must be greater than or equal to zero");
        }
    }

    private void validatePartialRequest(UpdateBookRequest request) {
        if (request.getName() != null && isBlank(request.getName())) {
            throw new BadRequestException("name must not be blank");
        }
        if (request.getSku() != null && isBlank(request.getSku())) {
            throw new BadRequestException("sku must not be blank");
        }
        if (request.getPrice() != null && request.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("price must be greater than zero");
        }
        if (request.getStock() != null && request.getStock() < 0) {
            throw new BadRequestException("stock must be greater than or equal to zero");
        }
        if (request.getEmail() != null && isBlank(request.getEmail())) {
            throw new BadRequestException("email must not be blank");
        }
    }

    private void validateEmail(String email) {
        if (isBlank(email)) {
            throw new BadRequestException("email is required");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
