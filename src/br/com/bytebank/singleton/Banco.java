package br.com.bytebank.singleton;

import java.util.LinkedHashMap;
import java.util.Map;

import br.com.bytebank.exception.OperacaoInvalidaException;
import br.com.bytebank.model.Conta;

/**
 * Singleton: existe um unico Banco guardando todas as contas da aplicacao.
 */
public final class Banco {

    private static final Banco INSTANCIA = new Banco();

    private final Map<String, Conta> contas = new LinkedHashMap<>();

    private Banco() {
    }

    public static Banco getInstancia() {
        return INSTANCIA;
    }

    public void abrirConta(Conta conta) {
        contas.put(conta.getTitular(), conta);
    }

    public Conta buscar(String titular) {
        Conta conta = contas.get(titular);
        if (conta == null) {
            throw new OperacaoInvalidaException("conta nao encontrada: " + titular);
        }
        return conta;
    }
}
