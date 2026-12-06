package com.michel.bookshopapi.service;

import com.michel.bookshopapi.domain.Book;
import com.michel.bookshopapi.repository.BookRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BookService {
  private BookRepository bookRepository;

  public List<Book> findAllBooks() {
    return bookRepository.findAll();
  }
}
