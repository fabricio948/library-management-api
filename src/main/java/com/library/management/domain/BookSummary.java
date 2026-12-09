package com.library.management.domain;

import java.util.Objects;
import java.util.UUID;

/**
 * Visão imutável e resumida de um livro, para listagens e exibição.
 *
 * <p>Um {@code record} gera automaticamente construtor, acessores,
 * {@code equals}, {@code hashCode} e {@code toString}. O construtor compacto
 * abaixo valida as invariantes. Como não há setters, o record funciona como
 * um <em>snapshot</em>: reflete o estado do livro no momento da criação e não
 * muda quando o {@link Book} original muda.</p>
 */
public record BookSummary(
        UUID id,
        String title,
        String author,
        int availableCopies
) {

    public BookSummary {
        Objects.requireNonNull(id, "id must not be null");
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("author must not be blank");
        }
        if (availableCopies < 0) {
            throw new IllegalArgumentException("availableCopies must not be negative");
        }
    }

    /**
     * Cria um snapshot a partir do estado atual do livro.
     */
    public static BookSummary from(Book book) {
        Objects.requireNonNull(book, "book must not be null");
        return new BookSummary(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getAvailableCopies()
        );
    }
}
