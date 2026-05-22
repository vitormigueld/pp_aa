package mediador.participantes;

import mediador.MediadorClinica;

public class Medico extends Participante {

    public Medico(MediadorClinica mediador) {
        super(mediador);
    }

    @Override
    public String getNome() { return "Médico"; }

    public void iniciarConsulta(String nomePaciente) {
        System.out.println("  [MÉDICO] Iniciando consulta com: " + nomePaciente);
        System.out.println("  [MÉDICO] Anamnese realizada. Necessário exame de sangue.");
        enviar("EXAME_SOLICITADO", "Hemograma completo — paciente: " + nomePaciente);
    }

    public void receberResultado(String resultado) {
        System.out.println("  [MÉDICO] Resultado recebido: " + resultado);
        System.out.println("  [MÉDICO] Análise concluída. Emitindo alta.");
        String nomePaciente = resultado.contains("—")
                ? resultado.split("—")[1].trim()
                : "paciente";
        enviar("ALTA_EMITIDA", nomePaciente);
    }
}
