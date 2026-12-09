package com.library.management.domain;

import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Representa um membro apto a pegar livros emprestados.
 *
 * <p>Os dados de identificação são imutáveis. O status é privado e só muda
 * pelos métodos de comportamento, preservando o encapsulamento.</p>
 */
public class Member implements Identifiable {

    // Validação simples de formato; a validação completa de contrato entra na Fase 3 com @Valid.
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final UUID id;
    private final String name;
    private final String email;

    private MemberStatus status;

    public Member(UUID id, String name, String email) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.name = requireText(name, "name");
        this.email = requireEmail(email);
        this.status = MemberStatus.ACTIVE;
    }

    public void activate() {
        status = MemberStatus.ACTIVE;
    }

    public void deactivate() {
        status = MemberStatus.INACTIVE;
    }

    public boolean isActive() {
        return status == MemberStatus.ACTIVE;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public MemberStatus getStatus() {
        return status;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value.trim();
    }

    private static String requireEmail(String value) {
        String email = requireText(value, "email");
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("email must be valid: " + email);
        }
        return email;
    }

    @Override
    public String toString() {
        return "Member{id=%s, name='%s', email='%s', status=%s}"
                .formatted(id, name, email, status);
    }
}
