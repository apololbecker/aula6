package com.exemplo.contatosapi.exception;

/**
 * Exceção lançada quando um contato não é encontrado no banco de dados.
 * Usada pelo Service para comunicar ao Controller que o recurso não existe.
 */
public class ContatoNaoEncontradoException extends RuntimeException {

    public ContatoNaoEncontradoException(Long id) {
        super("Contato não encontrado com ID: " + id);
    }

    public ContatoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
