package com.library.management.domain;

import com.library.management.exception.FineAlreadySettledException;
import com.library.management.exception.FineNotApplicableException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.UUID;

/**
 * Representa a multa por atraso na devolução de um empréstimo.
 *
 * <p>Valores monetários usam {@link BigDecimal} para evitar erros de
 * arredondamento de {@code double}. A multa só pode ser criada para um
 * empréstimo devolvido com atraso.</p>
 */
public class Fine implements Identifiable {

    public static final BigDecimal FINE_PER_DAY = new BigDecimal("2.00");

    private final UUID id;
    private final Loan loan;
    private final BigDecimal amount;

    private FineStatus status;

    public Fine(UUID id, Loan loan) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.loan = Objects.requireNonNull(loan, "loan must not be null");

        if (loan.getStatus() != LoanStatus.RETURNED || loan.getReturnDate() == null) {
            throw new FineNotApplicableException("loan was not returned");
        }

        long daysLate = ChronoUnit.DAYS.between(loan.getDueDate(), loan.getReturnDate());
        if (daysLate <= 0) {
            throw new FineNotApplicableException("loan was not returned late");
        }

        this.amount = FINE_PER_DAY
                .multiply(BigDecimal.valueOf(daysLate))
                .setScale(2, RoundingMode.HALF_UP);
        this.status = FineStatus.PENDING;
    }

    public void pay() {
        ensurePending();
        status = FineStatus.PAID;
    }

    public void waive() {
        ensurePending();
        status = FineStatus.WAIVED;
    }

    public boolean isPending() {
        return status == FineStatus.PENDING;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public Loan getLoan() {
        return loan;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public FineStatus getStatus() {
        return status;
    }

    private void ensurePending() {
        if (status != FineStatus.PENDING) {
            throw new FineAlreadySettledException(status.name());
        }
    }

    @Override
    public String toString() {
        return "Fine{id=%s, loanId=%s, amount=%s, status=%s}"
                .formatted(id, loan.getId(), amount, status);
    }
}
