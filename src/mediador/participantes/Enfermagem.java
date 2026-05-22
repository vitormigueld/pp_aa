package mediador.participantes;

import mediador.MediadorClinica;

public class Enfermagem extends Participante {

    public Enfermagem(MediadorClinica mediador) {
        super(mediador);
    }

    @Override
    public String getNome() { return "Enfermagem"; }

    public void prepararPacienteParaExame(String detalhesExame) {
        System.out.println("  [ENFERMAGEM] Preparando paciente para exame: " + detalhesExame);
        System.out.println("  [ENFERMAGEM] Coleta realizada. Amostra encaminhada.");
        enviar("PACIENTE_PREPARADO", detalhesExame + " [amostra coletada]");
    }
}
