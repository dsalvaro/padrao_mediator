package org.example;

public class CentralMensagem {
    private static CentralMensagem instancia = new CentralMensagem();

    private CentralMensagem() {}

    public static CentralMensagem getInstancia() {
        return instancia;
    }

    public String enviarMensagemFinanceiro(String mensagem) {
        return "Central de Mensagens recebeu sua solicitação.\n" +
                "O Setor Financeiro respondeu conforme segue:\n>> " +
                SetorFinanceiro.getInstancia().responder(mensagem);
    }

    public String enviarMensagemRH(String mensagem) {
        return "Central de Mensagens recebeu sua solicitação.\n" +
                "O Setor de RH respondeu conforme segue:\n>> " +
                SetorRH.getInstancia().responder(mensagem);
    }
}
