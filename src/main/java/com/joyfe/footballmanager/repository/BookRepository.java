package com.joyfe.footballmanager.repository;

import com.joyfe.footballmanager.model.Book;
import com.joyfe.footballmanager.model.Genre;

import java.util.List;

// Interfaz específica: hereda las operaciones genéricas y añade las propias de los libros.
public interface BookRepository extends Repository<Book, String> {

    List<Book> findByGenre(Genre genre);

    List<Book> findAvailable();
}
