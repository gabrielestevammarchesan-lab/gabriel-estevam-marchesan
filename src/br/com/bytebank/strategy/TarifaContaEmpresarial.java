package br.com.bytebank.strategy;

/** 1% do valor sacado, com minimo de 1. */
public class TarifaContaEmpresarial implements TarifaSaque {

    @Override
    public int calcular(int valor) {
        return Math.max(1, valor / 100);
    }
}
