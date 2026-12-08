package com.michel.bookshopapi.controller;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;

public record BookResponse(
    @NotBlank String title,
    @Nullable String isbn,
    @NotBlank String author,
    @PastOrPresent LocalDate publishDate,
    @Nullable String description,
    @Nullable String category) {}
