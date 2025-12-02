package org.example;

public class SetorRH {

    private static SetorRH instancia = new SetorRH();

    private SetorRH() {}

    public static SetorRH getInstancia() {
        return instancia;
    }

    public String responder(String mensagem) {
        return "RH processou sua solicitação: " + mensagem;
    }
}
