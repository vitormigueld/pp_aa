package mediador.participantes;

import mediador.MediadorClinica;

public class Recepcao extends Participante {

    public Recepcao(MediadorClinica mediador) {
        super(mediador);
    }

    @Override
    public String getNome() { return "Recepção"; }

    public void registrarChegada(String nomePaciente) {
        System.out.println("  [RECEPÇÃO] Registrando chegada de: " + nomePaciente);
        System.out.println("  [RECEPÇÃO] Prontuário aberto. Encaminhando ao médico...");
        enviar("PACIENTE_ENCAMINHADO", nomePaciente);
    }

    public void finalizarAtendimento(String nomePaciente) {
        System.out.println("  [RECEPÇÃO] Finalizando atendimento de: " + nomePaciente);
        System.out.println("  [RECEPÇÃO] Prontuário encerrado. Notificando paciente para saída.");
        enviar("ATENDIMENTO_FINALIZADO",
                "Seu atendimento foi concluído, " + nomePaciente + ". Boa recuperação!");
    }
}
