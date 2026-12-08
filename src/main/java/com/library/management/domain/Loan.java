package com.library.management.domain;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/**
 * Representa o empréstimo de um livro para um membro.
 *
 * <p>Demonstra composição: um {@link Loan} conhece um {@link Book} e um
 * {@link Member}. A criação reserva um exemplar e a devolução o libera.</p>
 */
public class Loan {

    public static final int LOAN_PERIOD_DAYS = 14;

    private final UUID id;
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;

    private LocalDate returnDate;
    private LoanStatus status;

    public Loan(UUID id, Book book, Member member, LocalDate loanDate) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.book = Objects.requireNonNull(book, "book must not be null");
        this.member = Objects.requireNonNull(member, "member must not be null");
        this.loanDate = Objects.requireNonNull(loanDate, "loanDate must not be null");

        if (!member.isActive()) {
            throw new IllegalStateException("Member is not active: " + member.getName());
        }
        if (!book.isAvailable()) {
            throw new IllegalStateException("Book has no available copies: " + book.getTitle());
        }

        this.dueDate = loanDate.plusDays(LOAN_PERIOD_DAYS);
        this.returnDate = null;
        this.status = LoanStatus.ACTIVE;

        // Reserva o exemplar somente depois de todas as validações.
        book.borrowCopy();
    }

    public void returnLoan(LocalDate returnDate) {
        if (status == LoanStatus.RETURNED) {
            throw new IllegalStateException("Loan is already returned: " + id);
        }
        if (returnDate == null) {
            throw new IllegalArgumentException("returnDate must not be null");
        }
        if (returnDate.isBefore(loanDate)) {
            throw new IllegalArgumentException("returnDate must not be before loanDate");
        }

        this.returnDate = returnDate;
        this.status = LoanStatus.RETURNED;
        book.returnCopy();
    }

    public boolean isOverdue(LocalDate referenceDate) {
        return status != LoanStatus.RETURNED && referenceDate.isAfter(dueDate);
    }

    public void markOverdue(LocalDate referenceDate) {
        if (isOverdue(referenceDate)) {
            status = LoanStatus.OVERDUE;
        }
    }

    public UUID getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Loan{id=%s, book='%s', member='%s', loanDate=%s, dueDate=%s, returnDate=%s, status=%s}"
                .formatted(id, book.getTitle(), member.getName(), loanDate, dueDate, returnDate, status);
    }
}
