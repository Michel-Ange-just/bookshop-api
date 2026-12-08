package com.michel.bookshopapi.service;

import com.michel.bookshopapi.domain.Book;
import com.michel.bookshopapi.exception.BookNotFoundException;
import com.michel.bookshopapi.repository.BookRepository;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BookService {
  private BookRepository bookRepository;

  public static final String BOOK_NOT_FOUND = "Book not found: ";

  public List<Book> findAllBooks() {
    return bookRepository.findAll();
  }

  public Book findBookById(@NotNull UUID id) {
    return bookRepository
        .findById(id)
        .orElseThrow(() -> new BookNotFoundException(BOOK_NOT_FOUND + id));
  }
}
