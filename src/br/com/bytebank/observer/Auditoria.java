package br.com.bytebank.observer;

import java.util.ArrayList;
import java.util.List;

import br.com.bytebank.model.Conta;
import br.com.bytebank.model.Operacao;

public class Auditoria implements OperacaoListener {

    private final List<String> registros = new ArrayList<>();

    @Override
    public void aoConcluir(Conta conta, Operacao operacao) {
        registros.add(conta.getTitular() + " | " + operacao.getTipo() + " | " + operacao.getValor());
    }

    public void imprimir() {
        System.out.println("=== Auditoria (" + registros.size() + " operacoes) ===");
        for (String registro : registros) {
            System.out.println(registro);
        }
    }
}
