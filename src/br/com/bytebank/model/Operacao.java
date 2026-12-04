package br.com.bytebank.model;

public class Operacao {

    public static final String DEPOSITO = "DEPOSITO";
    public static final String SAQUE = "SAQUE";

    private final String tipo;
    private final int valor;

    public Operacao(String tipo, int valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public int getValor() {
        return valor;
    }

    public boolean isDeposito() {
        return DEPOSITO.equals(tipo);
    }

    public boolean isSaque() {
        return SAQUE.equals(tipo);
    }
}
