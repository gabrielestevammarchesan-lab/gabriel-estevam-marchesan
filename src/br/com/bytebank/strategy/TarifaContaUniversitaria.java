package br.com.bytebank.strategy;

/** Conta universitaria nao paga tarifa. */
public class TarifaContaUniversitaria implements TarifaSaque {

    @Override
    public int calcular(int valor) {
        return 0;
    }
}
