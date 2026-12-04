package br.com.bytebank.chain;

import br.com.bytebank.exception.OperacaoInvalidaException;
import br.com.bytebank.model.Conta;
import br.com.bytebank.model.Operacao;

public class ValidadorSaldo extends Validador {

    @Override
    protected void verificar(Operacao operacao, Conta conta) {
        if (operacao.isSaque() && conta.custoDoSaque(operacao.getValor()) > conta.getSaldo()) {
            throw new OperacaoInvalidaException("saldo insuficiente");
        }
    }
}
