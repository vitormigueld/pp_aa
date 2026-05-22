package mediador.participantes;

import mediador.MediadorClinica;

public abstract class Participante {
    protected MediadorClinica mediador;

    public Participante(MediadorClinica mediador) {
        this.mediador = mediador;
    }

    public abstract String getNome();

    protected void enviar(String evento, String dados) {
        mediador.notificar(getNome(), evento, dados);
    }
}
