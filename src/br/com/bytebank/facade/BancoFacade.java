package br.com.bytebank.facade;

import java.util.ArrayList;
import java.util.List;

import br.com.bytebank.chain.Validador;
import br.com.bytebank.chain.ValidadorSaldo;
import br.com.bytebank.chain.ValidadorTipo;
import br.com.bytebank.chain.ValidadorValor;
import br.com.bytebank.exception.OperacaoInvalidaException;
import br.com.bytebank.model.Conta;
import br.com.bytebank.model.Operacao;
import br.com.bytebank.observer.OperacaoListener;
import br.com.bytebank.singleton.Banco;
import br.com.bytebank.strategy.TarifaSaque;

/**
 * Facade: esconde o Singleton, a corrente de validacao e os observers
 * atras de uma interface simples.
 */
public class BancoFacade {

    private final Banco banco = Banco.getInstancia();
    private final Validador validacao;
    private final List<OperacaoListener> listeners = new ArrayList<>();

    public BancoFacade() {
        validacao = new ValidadorTipo();
        validacao.encadear(new ValidadorValor())
                 .encadear(new ValidadorSaldo());
    }

    public void adicionarListener(OperacaoListener listener) {
        listeners.add(listener);
    }

    public void abrirConta(String titular, int saldoInicial, TarifaSaque tarifa) {
        banco.abrirConta(new Conta(titular, saldoInicial, tarifa));
    }

    public String executar(String titular, String tipo, int valor) {
        try {
            Conta conta = banco.buscar(titular);
            Operacao operacao = new Operacao(tipo, valor);

            validacao.validar(operacao, conta);

            if (operacao.isDeposito()) {
                conta.depositar(valor);
            } else {
                conta.sacar(valor);
            }

            for (OperacaoListener listener : listeners) {
                listener.aoConcluir(conta, operacao);
            }
            return "OK - saldo de " + titular + ": " + conta.getSaldo();
        } catch (OperacaoInvalidaException e) {
            return "ERRO: " + e.getMessage();
        }
    }
}
