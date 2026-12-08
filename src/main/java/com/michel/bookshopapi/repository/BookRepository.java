package com.michel.bookshopapi.repository;

import com.michel.bookshopapi.domain.Book;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID> {
  Book findBookById(@NotNull UUID id);
}
