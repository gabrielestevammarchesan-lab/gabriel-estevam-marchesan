package br.com.bytebank.strategy;

/** Tarifa fixa de 2 por saque. */
public class TarifaContaCorrente implements TarifaSaque {

    @Override
    public int calcular(int valor) {
        return 2;
    }
}
