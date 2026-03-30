package org.eljan.bookcrudproject.repository;

import org.eljan.bookcrudproject.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    Book getById(Long id);
}
