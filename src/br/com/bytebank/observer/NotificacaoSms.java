package br.com.bytebank.observer;

import br.com.bytebank.model.Conta;
import br.com.bytebank.model.Operacao;

public class NotificacaoSms implements OperacaoListener {

    @Override
    public void aoConcluir(Conta conta, Operacao operacao) {
        System.out.println("  [SMS] " + conta.getTitular() + ": " + operacao.getTipo()
                + " de " + operacao.getValor() + " realizado. Saldo atual: " + conta.getSaldo());
    }
}
