package com.library.management.exception;

/**
 * Lançada quando se tenta emprestar um livro para um membro inativo.
 */
public class MemberInactiveException extends DomainException {

    public MemberInactiveException(String memberName) {
        super("Member is not active: " + memberName);
    }
}
