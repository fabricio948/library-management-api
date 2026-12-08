package com.library.management;

import com.library.management.domain.Book;
import com.library.management.domain.Member;

/**
 * Ponto de entrada temporário da Fase 1.
 *
 * <p>Serve apenas para demonstrar o domínio em Java puro. Na Fase 3 este papel
 * passa a ser do Spring Boot.</p>
 */
public class LibraryApplication {

    public static void main(String[] args) {
        Book book = new Book(
                1L,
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

        Member member = new Member(1L, "Ada Lovelace", "ada@example.com");
        System.out.println();
        System.out.println("Membro: " + member);
        System.out.println("Ativo? " + member.isActive());

        member.deactivate();
        System.out.println("Após desativar: " + member);
        System.out.println("Ativo? " + member.isActive());

        member.activate();
        System.out.println("Após reativar:  " + member);
    }
}
