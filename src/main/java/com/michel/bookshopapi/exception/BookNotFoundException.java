package com.michel.bookshopapi.exception;

import java.net.URI;

public class BookNotFoundException extends RuntimeException {

  public static final URI urn = URI.create("urn:problem-type:bookshop:book-not-found");

  public BookNotFoundException(String message) {
    super(message);
  }
}
