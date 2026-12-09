package com.michel.bookshopapi.service;

import com.michel.bookshopapi.controller.BookRequest;
import com.michel.bookshopapi.domain.Book;
import com.michel.bookshopapi.exception.BookNotFoundException;
import com.michel.bookshopapi.repository.BookRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {
  private BookRepository bookRepository;

  public static final String BOOK_NOT_FOUND = "Book not found: ";

  public List<Book> findAllBooks() {
    return bookRepository.findAll();
  }

  public Book findBookById(@NotNull @Valid UUID id) {
    return bookRepository
        .findById(id)
        .orElseThrow(() -> new BookNotFoundException(BOOK_NOT_FOUND + id));
  }

  public Book updateBook(@NotNull @Valid UUID id, @NotNull BookRequest book) {
    final Book stored = bookRepository.findBookById(id);
    if (book.title() != null && !book.title().isEmpty()) {
      stored.setTitle(book.title());
    }
    if (book.isbn() != null && !book.isbn().isEmpty()) {
      stored.setIsbn(book.isbn());
    }
    if (book.author() != null && !book.author().isEmpty()) {
      stored.setAuthor(book.author());
    }
    if (book.description() != null && !book.description().isEmpty()) {
      stored.setDescription(book.description());
    }
    if (book.category() != null && !book.category().isEmpty()) {
      stored.setCategory(book.category());
    }
    return bookRepository.save(stored);
  }
}
