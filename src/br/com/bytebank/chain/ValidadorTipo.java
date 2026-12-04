package br.com.bytebank.chain;

import br.com.bytebank.exception.OperacaoInvalidaException;
import br.com.bytebank.model.Conta;
import br.com.bytebank.model.Operacao;

public class ValidadorTipo extends Validador {

    @Override
    protected void verificar(Operacao operacao, Conta conta) {
        if (!operacao.isDeposito() && !operacao.isSaque()) {
            throw new OperacaoInvalidaException("operacao invalida");
        }
    }
}
