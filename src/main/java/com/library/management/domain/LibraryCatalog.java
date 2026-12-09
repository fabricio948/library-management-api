package com.library.management.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Catálogo em memória dos livros da biblioteca.
 *
 * <p>Encapsula uma {@link List} de {@link Book}: a lista interna é privada e
 * só é exposta como cópia imutável, para que o catálogo não seja alterado por
 * fora. A persistência entra na Fase 4; aqui os dados vivem só na memória.</p>
 */
public class LibraryCatalog {

    private final List<Book> books = new ArrayList<>();

    public void add(Book book) {
        books.add(Objects.requireNonNull(book, "book must not be null"));
    }

    public List<Book> getBooks() {
        return List.copyOf(books);
    }

    public Optional<Book> findById(UUID id) {
        Objects.requireNonNull(id, "id must not be null");
        // findFirst casa com Optional: o livro pode não existir.
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public List<Book> findAvailable() {
        // filter + toList: declara o que queremos, sem acumulador manual.
        return books.stream()
                .filter(Book::isAvailable)
                .toList();
    }

    public List<String> findTitles() {
        // map transforma cada Book no seu título.
        return books.stream()
                .map(Book::getTitle)
                .toList();
    }

    public long countAvailable() {
        return books.stream()
                .filter(Book::isAvailable)
                .count();
    }

    public int size() {
        return books.size();
    }
}
