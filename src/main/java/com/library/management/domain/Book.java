package com.library.management.domain;

import com.library.management.exception.BookCopyNotBorrowedException;
import com.library.management.exception.BookNotAvailableException;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa um livro do acervo.
 *
 * <p>Os dados de identificação são imutáveis. O saldo de exemplares disponíveis
 * é privado e só muda pelos métodos de comportamento, para que a própria classe
 * garanta as regras (encapsulamento).</p>
 */
public class Book implements Identifiable {

    private final UUID id;
    private final String title;
    private final String author;
    private final String isbn;
    private final String category;
    private final String synopsis;
    private final int totalCopies;

    private int availableCopies;

    public Book(
            UUID id,
            String title,
            String author,
            String isbn,
            String category,
            String synopsis,
            int totalCopies
    ) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.title = requireText(title, "title");
        this.author = requireText(author, "author");
        this.isbn = requireText(isbn, "isbn");
        this.category = requireText(category, "category");
        this.synopsis = synopsis == null ? "" : synopsis.trim();

        if (totalCopies <= 0) {
            throw new IllegalArgumentException("totalCopies must be greater than zero");
        }

        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public void borrowCopy() {
        if (!isAvailable()) {
            throw new BookNotAvailableException(title);
        }
        availableCopies--;
    }

    public void returnCopy() {
        if (availableCopies >= totalCopies) {
            throw new BookCopyNotBorrowedException(title);
        }
        availableCopies++;
    }

    public boolean isAvailable() {
        return availableCopies > 0;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getCategory() {
        return category;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    // Centraliza a validação dos textos para evitar repetição (DRY).
    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return "Book{id=%s, title='%s', author='%s', available=%d/%d}"
                .formatted(id, title, author, availableCopies, totalCopies);
    }
}
