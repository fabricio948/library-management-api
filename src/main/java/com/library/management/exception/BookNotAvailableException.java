package com.library.management.exception;

/**
 * Lançada quando se tenta emprestar um livro sem exemplares disponíveis.
 */
public class BookNotAvailableException extends DomainException {

    public BookNotAvailableException(String bookTitle) {
        super("No copies available for book: " + bookTitle);
    }
}
