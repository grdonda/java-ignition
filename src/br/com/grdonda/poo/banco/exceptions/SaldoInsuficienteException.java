package br.com.grdonda.poo.banco.exceptions;

import java.time.LocalDateTime;

public class SaldoInsuficienteException extends RuntimeException {
    LocalDateTime timestamp = LocalDateTime.now();

    public SaldoInsuficienteException(String message) {
        super(message);
        // log de exceções
    }
}
