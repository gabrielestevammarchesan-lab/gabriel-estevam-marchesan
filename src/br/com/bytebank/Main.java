package br.com.bytebank;

import br.com.bytebank.facade.BancoFacade;
import br.com.bytebank.observer.Auditoria;
import br.com.bytebank.observer.NotificacaoSms;
import br.com.bytebank.strategy.TarifaContaCorrente;
import br.com.bytebank.strategy.TarifaContaEmpresarial;
import br.com.bytebank.strategy.TarifaContaUniversitaria;

public class Main {

    public static void main(String[] args) {
        BancoFacade bytebank = new BancoFacade();
        Auditoria auditoria = new Auditoria();

        bytebank.adicionarListener(new NotificacaoSms());
        bytebank.adicionarListener(auditoria);

        bytebank.abrirConta("Ana", 100, new TarifaContaCorrente());
        bytebank.abrirConta("Bruno", 50, new TarifaContaUniversitaria());
        bytebank.abrirConta("Carla", 1000, new TarifaContaEmpresarial());

        executar(bytebank, "Ana", "DEPOSITO", 50);
        executar(bytebank, "Ana", "SAQUE", 30);
        executar(bytebank, "Bruno", "SAQUE", 50);
        executar(bytebank, "Bruno", "SAQUE", 1);
        executar(bytebank, "Carla", "SAQUE", 500);
        executar(bytebank, "Ana", "PIX", 10);
        executar(bytebank, "Ana", "DEPOSITO", 0);
        executar(bytebank, "Diego", "DEPOSITO", 10);

        System.out.println();
        auditoria.imprimir();
    }

    private static void executar(BancoFacade bytebank, String titular, String tipo, int valor) {
        System.out.println("> " + titular + " " + tipo + " " + valor);
        System.out.println("  " + bytebank.executar(titular, tipo, valor));
    }
}
