package state;

public class Main {
    public static void main(String[] args) {
        System.out.println("CENÁRIO 1 — Chamado com fluxo completo até resolução");

        Chamado c1 = new Chamado("CH-001", "Erro ao acessar o sistema de RH", "João Silva");

        System.out.println("--- Tentativa: resolver chamado ABERTO ---");
        c1.resolver();

        System.out.println("\n--- Ação: iniciar atendimento ---");
        c1.iniciarAtendimento();

        System.out.println("\n--- Ação: aguardar cliente ---");
        c1.aguardarCliente();

        System.out.println("\n--- Tentativa: resolver enquanto AGUARDANDO CLIENTE ---");
        c1.resolver();

        System.out.println("\n--- Ação: registrar resposta do cliente ---");
        c1.responderCliente();

        System.out.println("\n--- Ação: resolver chamado ---");
        c1.resolver();

        System.out.println("\n--- Tentativa: cancelar chamado RESOLVIDO ---");
        c1.cancelar();

        System.out.println("CENÁRIO 2 — Chamado cancelado ainda em aberto");

        Chamado c2 = new Chamado("CH-002", "Impressora não imprime na sala 3", "Maria Oliveira");

        System.out.println("--- Ação: cancelar chamado ABERTO ---");
        c2.cancelar();

        System.out.println("\n--- Tentativa: iniciar atendimento em chamado CANCELADO ---");
        c2.iniciarAtendimento();

        System.out.println("FIM DA SIMULAÇÃO");
    }

}