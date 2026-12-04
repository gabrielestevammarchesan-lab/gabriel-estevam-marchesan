package br.com.bytebank.chain;

import br.com.bytebank.model.Conta;
import br.com.bytebank.model.Operacao;

/**
 * Chain of Responsibility: cada validador faz sua verificacao e repassa
 * a operacao para o proximo elo da corrente.
 */
public abstract class Validador {

    private Validador proximo;

    public Validador encadear(Validador proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public void validar(Operacao operacao, Conta conta) {
        verificar(operacao, conta);
        if (proximo != null) {
            proximo.validar(operacao, conta);
        }
    }

    protected abstract void verificar(Operacao operacao, Conta conta);
}
