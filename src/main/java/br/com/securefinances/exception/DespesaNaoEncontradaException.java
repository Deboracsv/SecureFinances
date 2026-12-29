package br.com.securefinances.exception;

public class DespesaNaoEncontradaException extends RuntimeException {
    public DespesaNaoEncontradaException(String message) {
        super(message);
    }
}
