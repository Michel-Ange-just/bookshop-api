package com.michel.bookshopapi.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;

public record BookResponse(
        @NotBlank String title,
        @NotBlank String isbn,
        @NotBlank String author,
        @PastOrPresent LocalDate publishDate
        ) {
}
