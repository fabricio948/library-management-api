package com.library.management.exception;

/**
 * Lançada quando se tenta devolver um exemplar que não está emprestado.
 */
public class BookCopyNotBorrowedException extends DomainException {

    public BookCopyNotBorrowedException(String bookTitle) {
        super("All copies are already in the library for book: " + bookTitle);
    }
}
