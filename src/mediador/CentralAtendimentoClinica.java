package mediador;
import mediador.participantes.*;

public class CentralAtendimentoClinica implements MediadorClinica {

    private Recepcao recepcao;
    private Medico   medico;
    private Enfermagem enfermagem;
    private Laboratorio laboratorio;
    private Paciente paciente;

    public void setRecepcao(Recepcao recepcao)         { this.recepcao    = recepcao;    }
    public void setMedico(Medico medico)               { this.medico      = medico;      }
    public void setEnfermagem(Enfermagem enfermagem)   { this.enfermagem  = enfermagem;  }
    public void setLaboratorio(Laboratorio laboratorio){ this.laboratorio = laboratorio; }
    public void setPaciente(Paciente paciente)         { this.paciente    = paciente;    }

    @Override
    public void notificar(String remetente, String evento, String dados) {
        log(remetente, evento, dados);

        switch (evento) {

            case "PACIENTE_CHEGOU":
                recepcao.registrarChegada(dados);
                break;

            case "PACIENTE_ENCAMINHADO":
                medico.iniciarConsulta(dados);
                break;

            case "EXAME_SOLICITADO":
                enfermagem.prepararPacienteParaExame(dados);
                break;

            case "PACIENTE_PREPARADO":
                laboratorio.realizarExame(dados);
                break;

            case "RESULTADO_PRONTO":
                medico.receberResultado(dados);
                break;

            case "ALTA_EMITIDA":
                recepcao.finalizarAtendimento(dados);
                break;

            case "ATENDIMENTO_FINALIZADO":
                paciente.receberNotificacao(dados);
                break;

            default:
                System.out.println("  [CENTRAL] Evento desconhecido ignorado: " + evento);
        }
    }

    private void log(String remetente, String evento, String dados) {
        System.out.println();
        System.out.println();
        System.out.printf ("  ||  CENTRAL RECEBEU  <-  %-30s||%n", remetente);
        System.out.printf ("  ||  Evento : %-43s||%n", evento);
        System.out.printf ("  ||  Dados  : %-43s||%n", dados);
        System.out.println();
    }
}