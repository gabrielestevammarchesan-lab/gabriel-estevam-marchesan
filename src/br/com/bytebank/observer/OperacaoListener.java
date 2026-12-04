package br.com.bytebank.observer;

import br.com.bytebank.model.Conta;
import br.com.bytebank.model.Operacao;

/**
 * Observer: e avisado sempre que uma operacao e concluida com sucesso.
 */
public interface OperacaoListener {

    void aoConcluir(Conta conta, Operacao operacao);
}
