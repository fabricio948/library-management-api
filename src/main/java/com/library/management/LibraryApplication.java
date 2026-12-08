package com.library.management;

import com.library.management.domain.Book;
import com.library.management.domain.Fine;
import com.library.management.domain.Loan;
import com.library.management.domain.Member;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Ponto de entrada temporário da Fase 1.
 *
 * <p>Serve apenas para demonstrar o domínio em Java puro. Na Fase 3 este papel
 * passa a ser do Spring Boot.</p>
 */
public class LibraryApplication {

    public static void main(String[] args) {
        Book book = new Book(
                UUID.randomUUID(),
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                "Software Engineering",
                """
                Um guia sobre como escrever código limpo, legível e de fácil manutenção.
                """,
                2
        );

        System.out.println("Antes do empréstimo: " + book);
        System.out.println("Disponível? " + book.isAvailable());

        book.borrowCopy();
        System.out.println("Após 1 empréstimo:  " + book);

        book.borrowCopy();
        System.out.println("Após 2 empréstimos: " + book);
        System.out.println("Disponível? " + book.isAvailable());

        book.returnCopy();
        System.out.println("Após 1 devolução:   " + book);

        Member member = new Member(UUID.randomUUID(), "Ada Lovelace", "ada@example.com");
        System.out.println();
        System.out.println("Membro: " + member);
        System.out.println("Ativo? " + member.isActive());

        member.deactivate();
        System.out.println("Após desativar: " + member);
        System.out.println("Ativo? " + member.isActive());

        member.activate();
        System.out.println("Após reativar:  " + member);

        Loan loan = new Loan(UUID.randomUUID(), book, member, LocalDate.of(2026, 12, 8));
        System.out.println();
        System.out.println("Empréstimo: " + loan);
        System.out.println("Livro após empréstimo:  " + book);
        System.out.println("Atrasado em 2026-12-23? " + loan.isOverdue(LocalDate.of(2026, 12, 23)));

        loan.markOverdue(LocalDate.of(2026, 12, 23));
        System.out.println("Após marcar atraso: " + loan);

        loan.returnLoan(LocalDate.of(2026, 12, 24));
        System.out.println("Após devolução: " + loan);
        System.out.println("Livro após devolução:   " + book);

        Fine fine = new Fine(UUID.randomUUID(), loan);
        System.out.println();
        System.out.println("Multa: " + fine);
        fine.pay();
        System.out.println("Após pagamento: " + fine);
    }
}
