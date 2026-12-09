package com.library.management.domain;

import java.util.UUID;

/**
 * Contrato comum às entidades do domínio que possuem identificador.
 *
 * <p>Permite tratar {@link Book}, {@link Member}, {@link Loan} e {@link Fine}
 * pelo mesmo tipo quando o código só precisa do {@code id} — por exemplo, em
 * listagens, logs e, no futuro, no repositório.</p>
 */
public interface Identifiable {

    UUID getId();
}
