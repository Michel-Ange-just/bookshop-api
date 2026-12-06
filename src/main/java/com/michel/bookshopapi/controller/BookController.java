package com.michel.bookshopapi.controller;

import com.michel.bookshopapi.service.BookService;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BookController {
  private BookService bookService;
  private BookMapper bookMapper;

  @GetMapping("/get-books")
  public List<BookResponse> findAllBooks() {
    return bookService.findAllBooks().stream()
        .map(book -> bookMapper.toBookResponse(book))
        .toList();
  }
}
