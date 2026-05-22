package mediador.participantes;

import mediador.MediadorClinica;

public class Laboratorio extends Participante {

    public Laboratorio(MediadorClinica mediador) {
        super(mediador);
    }

    @Override
    public String getNome() { return "Laboratório"; }

    /** Chamado pela central quando a amostra chega para análise. */
    public void realizarExame(String detalhesExame) {
        System.out.println("  [LABORATÓRIO] Analisando: " + detalhesExame);
        System.out.println("  [LABORATÓRIO] Exame concluído. Resultado: dentro dos parâmetros normais.");
        String paciente = detalhesExame.contains("paciente:")
                ? detalhesExame.split("paciente:")[1].split("\\[")[0].trim()
                : "desconhecido";
        enviar("RESULTADO_PRONTO", "Hemograma normal — " + paciente);
    }
}

