package br.com.condomais.compartilhado.excecao;

public class HorarioInvalidoException extends RuntimeException {
    public HorarioInvalidoException(String mensagem) { super(mensagem); }
}