package com.library.management.exception;

import java.util.UUID;

/**
 * Lançada quando se tenta devolver um empréstimo que já foi devolvido.
 */
public class LoanAlreadyReturnedException extends DomainException {

    public LoanAlreadyReturnedException(UUID loanId) {
        super("Loan is already returned: " + loanId);
    }
}
