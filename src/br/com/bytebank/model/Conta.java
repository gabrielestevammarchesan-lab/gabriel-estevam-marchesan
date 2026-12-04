package br.com.bytebank.model;

import br.com.bytebank.strategy.TarifaSaque;

public class Conta {

    private final String titular;
    private final TarifaSaque tarifa;
    private int saldo;

    public Conta(String titular, int saldoInicial, TarifaSaque tarifa) {
        this.titular = titular;
        this.saldo = saldoInicial;
        this.tarifa = tarifa;
    }

    public void depositar(int valor) {
        saldo += valor;
    }

    public void sacar(int valor) {
        saldo -= custoDoSaque(valor);
    }

    public int custoDoSaque(int valor) {
        return valor + tarifa.calcular(valor);
    }

    public String getTitular() {
        return titular;
    }

    public int getSaldo() {
        return saldo;
    }
}
