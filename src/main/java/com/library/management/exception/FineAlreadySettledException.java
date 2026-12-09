package com.library.management.exception;

/**
 * Lançada quando se tenta pagar ou isentar uma multa que já foi paga ou isenta.
 */
public class FineAlreadySettledException extends DomainException {

    public FineAlreadySettledException(String status) {
        super("Fine is already settled with status " + status);
    }
}
