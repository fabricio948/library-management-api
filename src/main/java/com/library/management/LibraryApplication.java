package com.library.management;

import com.library.management.domain.Book;
import com.library.management.domain.BookSummary;
import com.library.management.domain.Fine;
import com.library.management.domain.Identifiable;
import com.library.management.domain.LibraryCatalog;
import com.library.management.domain.Loan;
import com.library.management.domain.Member;
import com.library.management.exception.BookCopyNotBorrowedException;
import com.library.management.exception.BookNotAvailableException;
import com.library.management.exception.DomainException;
import com.library.management.exception.FineAlreadySettledException;
import com.library.management.exception.FineNotApplicableException;
import com.library.management.exception.LoanAlreadyReturnedException;
import com.library.management.exception.MemberInactiveException;

import java.time.LocalDate;
import java.util.Optional;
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

        demonstratePolymorphism(book, member, loan, fine);
        demonstrateRecords();
        demonstrateCollections();
        demonstrateDomainExceptions();
    }

    /**
     * Demonstra cada exceção de domínio com fixtures próprias.
     *
     * <p>Usa dados isolados do caminho feliz para não depender do estado
     * deixado pelo restante da demo.</p>
     */
    private static void demonstrateDomainExceptions() {
        System.out.println();
        System.out.println("== Domain exceptions ==");

        Member member = new Member(UUID.randomUUID(), "Grace Hopper", "grace@example.com");
        Book book = new Book(
                UUID.randomUUID(),
                "Refactoring",
                "Martin Fowler",
                "9780134757599",
                "Software Engineering",
                "",
                1
        );

        // 1. Membro inativo não pode pegar empréstimo.
        member.deactivate();
        try {
            new Loan(UUID.randomUUID(), book, member, LocalDate.of(2026, 12, 9));
        } catch (MemberInactiveException exception) {
            printCaught(exception);
        }
        member.activate();

        // 2. Livro de 1 exemplar já emprestado não tem cópia disponível.
        Loan loan = new Loan(UUID.randomUUID(), book, member, LocalDate.of(2026, 12, 9));
        try {
            new Loan(UUID.randomUUID(), book, member, LocalDate.of(2026, 12, 9));
        } catch (BookNotAvailableException exception) {
            printCaught(exception);
        }

        // 3. Um empréstimo não pode ser devolvido duas vezes.
        loan.returnLoan(loan.getDueDate().plusDays(2));
        try {
            loan.returnLoan(LocalDate.of(2026, 12, 25));
        } catch (LoanAlreadyReturnedException exception) {
            printCaught(exception);
        }

        // 4. Não há exemplar emprestado para devolver.
        try {
            book.returnCopy();
        } catch (BookCopyNotBorrowedException exception) {
            printCaught(exception);
        }

        // 5. Multa já paga não pode ser paga de novo.
        Fine fine = new Fine(UUID.randomUUID(), loan);
        fine.pay();
        try {
            fine.pay();
        } catch (FineAlreadySettledException exception) {
            printCaught(exception);
        }

        // 6. Multa só se aplica a empréstimo devolvido com atraso.
        Loan activeLoan = new Loan(UUID.randomUUID(), book, member, LocalDate.of(2026, 12, 9));
        try {
            new Fine(UUID.randomUUID(), activeLoan);
        } catch (FineNotApplicableException exception) {
            printCaught(exception);
        }
    }

    /**
     * Mostra o contrato {@link Identifiable} apontando para objetos concretos
     * diferentes: os métodos abaixo conhecem apenas o contrato, não Book,
     * Member, Loan nem Fine.
     */
    private static void demonstratePolymorphism(Book book, Member member, Loan loan, Fine fine) {
        System.out.println();
        System.out.println("== Polymorphism ==");

        Identifiable[] entries = { book, member, loan, fine };
        for (Identifiable entry : entries) {
            printIdentity(entry);
        }
    }

    private static void printIdentity(Identifiable entry) {
        System.out.println(entry.getClass().getSimpleName() + " -> " + entry.getId());
    }

    /**
     * Mostra que um {@code record} é um snapshot imutável: o resumo criado
     * antes do empréstimo não muda quando o livro muda depois.
     */
    private static void demonstrateRecords() {
        System.out.println();
        System.out.println("== Records ==");

        Book book = new Book(
                UUID.randomUUID(),
                "The Pragmatic Programmer",
                "Andrew Hunt",
                "9780201616224",
                "Software Engineering",
                "",
                2
        );

        BookSummary before = BookSummary.from(book);
        book.borrowCopy();
        BookSummary after = BookSummary.from(book);

        System.out.println("Snapshot antes:  " + before);
        System.out.println("Snapshot depois: " + after);
        System.out.println("O snapshot 'antes' não mudou: " + before);
    }

    /**
     * Mostra as operações básicas de uma coleção encapsulada no catálogo:
     * adicionar, contar, iterar, filtrar e buscar por id.
     */
    private static void demonstrateCollections() {
        System.out.println();
        System.out.println("== Collections ==");

        LibraryCatalog catalog = new LibraryCatalog();
        Book cleanCode = newBook("Clean Code", "Robert C. Martin", "9780132350884", 1);
        Book effectiveJava = newBook("Effective Java", "Joshua Bloch", "9780134685991", 2);
        Book refactoring = newBook("Refactoring", "Martin Fowler", "9780134757599", 1);

        catalog.add(cleanCode);
        catalog.add(effectiveJava);
        catalog.add(refactoring);

        System.out.println("Livros no catálogo: " + catalog.size());
        for (Book book : catalog.getBooks()) {
            System.out.println(" - " + book.getTitle() + " (disponíveis: " + book.getAvailableCopies() + ")");
        }

        // Empresta o único exemplar de Clean Code: ele deixa de estar disponível.
        cleanCode.borrowCopy();
        System.out.println("Disponíveis após 1 empréstimo: " + catalog.findAvailable().size());

        Optional<Book> found = catalog.findById(effectiveJava.getId());
        if (found.isPresent()) {
            System.out.println("Busca por ID encontrou: " + found.get().getTitle());
        } else {
            System.out.println("Busca por ID não encontrou o livro");
        }
        System.out.println("ID inexistente encontrado? " + catalog.findById(UUID.randomUUID()).isPresent());

        System.out.println();
        System.out.println("== Streams ==");
        System.out.println("Títulos (map): " + catalog.findTitles());
        System.out.println("Disponíveis (count): " + catalog.countAvailable());
    }

    private static Book newBook(String title, String author, String isbn, int totalCopies) {
        return new Book(
                UUID.randomUUID(),
                title,
                author,
                isbn,
                "Software Engineering",
                "",
                totalCopies
        );
    }

    private static void printCaught(DomainException exception) {
        System.out.println(exception.getClass().getSimpleName() + ": " + exception.getMessage());
    }
}
