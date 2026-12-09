package com.library.management.exception;

/**
 * Lançada quando se tenta criar uma multa para um empréstimo que não foi
 * devolvido com atraso.
 */
public class FineNotApplicableException extends DomainException {

    public FineNotApplicableException(String reason) {
        super("Fine cannot be applied: " + reason);
    }
}
