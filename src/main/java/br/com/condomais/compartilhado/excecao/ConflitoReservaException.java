package br.com.condomais.compartilhado.excecao;

public class ConflitoReservaException extends RuntimeException {
    public ConflitoReservaException(String mensagem) { 
        super(mensagem); 
    }
}