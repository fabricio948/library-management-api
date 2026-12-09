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
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return Optional.of(book);
            }
        }
        return Optional.empty();
    }

    public List<Book> findAvailable() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return List.copyOf(available);
    }

    public int size() {
        return books.size();
    }
}
