package mediador;
import mediador.participantes.*;

public class Main {
    public static void main (String[] args){
        CentralAtendimentoClinica central = new CentralAtendimentoClinica();

        Paciente    paciente    = new Paciente(central, "Maria Silva");
        Recepcao    recepcao    = new Recepcao(central);
        Medico      medico      = new Medico(central);
        Enfermagem  enfermagem  = new Enfermagem(central);
        Laboratorio laboratorio = new Laboratorio(central);

        central.setPaciente(paciente);
        central.setRecepcao(recepcao);
        central.setMedico(medico);
        central.setEnfermagem(enfermagem);
        central.setLaboratorio(laboratorio);

        paciente.chegar();

    }
}
