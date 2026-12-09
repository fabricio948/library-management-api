package com.library.management.exception;

/**
 * Base de todas as violações de regra de negócio do domínio.
 *
 * <p>Herda de {@link RuntimeException}, então é uma exceção não verificada: o
 * chamador não é obrigado a declarar {@code throws}, mas pode capturar
 * {@link DomainException} para tratar qualquer regra de negócio de uma vez
 * (por exemplo, o handler global da Fase 3).</p>
 *
 * <p>É abstrata de propósito: cada regra tem sua própria subclasse, e ninguém
 * instancia um "erro de domínio" genérico.</p>
 */
public abstract class DomainException extends RuntimeException {

    protected DomainException(String message) {
        super(message);
    }
}
