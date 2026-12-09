package com.michel.bookshopapi.controller;

import com.michel.bookshopapi.service.BookService;
import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
public class BookController {
  private BookService bookService;
  private BookMapper bookMapper;

  @GetMapping
  public List<BookResponse> getBooks() {
    return bookService.findAllBooks().stream()
        .map(book -> bookMapper.toBookResponse(book))
        .toList();
  }

  @GetMapping("/{id}")
  public BookResponse getBook(@PathVariable("id") UUID id) {
    return bookMapper.toBookResponse(bookService.findBookById(id));
  }

  @PatchMapping("/{id}")
  public BookResponse patchBook(@PathVariable("id") UUID id, @RequestBody BookRequest bookRequest) {
    return bookMapper.toBookResponse(bookService.updateBook(id, bookRequest));
  }
}
