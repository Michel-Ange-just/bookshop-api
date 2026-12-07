package com.michel.bookshopapi.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder(setterPrefix = "with")
public class Book {

  @Id
  @Column(unique = true)
  @GeneratedValue(strategy = GenerationType.AUTO)
  private UUID id;

  @NotNull
  @NotBlank // what is the difference with @NotEmpty
  @Column(length = 255, nullable = true)
  private String title;

  @NotNull
  @Column(length = 255, nullable = false)
  private String isbn;

  @NotNull
  @Column(length = 255, nullable = false)
  private String author;

  @NotNull
  @PastOrPresent
  @Column(length = 255, nullable = false)
  private LocalDate publishDate;
}
