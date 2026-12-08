package com.michel.bookshopapi.controller;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;
import java.util.UUID;

public record BookRequest(
    @NotNull @Valid UUID id,
    @NotBlank String title,
    @Nullable String isbn,
    @NotBlank String author,
    @PastOrPresent LocalDate publishDate,
    @Nullable String description,
    @Nullable String category) {}
