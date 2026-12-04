package br.com.bytebank.strategy;

/**
 * Strategy: cada tipo de conta calcula a tarifa de saque do seu jeito.
 */
public interface TarifaSaque {

    int calcular(int valor);
}
