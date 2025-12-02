package org.example;

public class SetorFinanceiro {

    private static SetorFinanceiro instancia = new SetorFinanceiro();

    private SetorFinanceiro() {}

    public static SetorFinanceiro getInstancia() {
        return instancia;
    }

    public String responder(String mensagem) {
        return "Financeiro analisou: " + mensagem;
    }
}
