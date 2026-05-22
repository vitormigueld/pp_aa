package mediador.participantes;

import mediador.MediadorClinica;

public class Paciente extends Participante {

    private String nome;

    public Paciente(MediadorClinica mediador, String nome) {
        super(mediador);
        this.nome = nome;
    }

    @Override
    public String getNome() { return "Paciente (" + nome + ")"; }

    public void chegar() {
        System.out.println("\n  [PACIENTE] " + nome + " chegou à clínica e se apresentou.");
        enviar("PACIENTE_CHEGOU", nome);
    }
    public void receberNotificacao(String mensagem) {
        System.out.println("  [PACIENTE] " + nome + " recebeu aviso: \"" + mensagem + "\"");
    }
}
