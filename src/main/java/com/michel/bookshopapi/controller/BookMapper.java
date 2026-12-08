package com.michel.bookshopapi.controller;

import com.michel.bookshopapi.domain.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {
  @Mapping(source = "title", target = "title")
  @Mapping(source = "isbn", target = "isbn")
  @Mapping(source = "author", target = "author")
  @Mapping(source = "publishDate", target = "publishDate")
  BookResponse toBookResponse(Book book);

  Book toBook(BookRequest request);
}
