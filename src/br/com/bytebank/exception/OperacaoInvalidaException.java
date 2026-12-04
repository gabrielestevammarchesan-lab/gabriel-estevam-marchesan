package br.com.bytebank.exception;

/**
 * Excecao de negocio lancada quando uma operacao bancaria nao pode ser concluida.
 */
public class OperacaoInvalidaException extends RuntimeException {

    public OperacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
