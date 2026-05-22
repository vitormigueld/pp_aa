package state;

public class Estadoaberto implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("> Chamado [" + chamado.getCodigo() + "]: atendimento iniciado. Estado: EM ATENDIMENTO");
        chamado.setEstado(new EstadoEmAtendimento());
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "Não é possível colocar em aguardo um chamado ainda ABERTO.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "Não é possível registrar resposta em um chamado ABERTO.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "Não é possível resolver um chamado que ainda está ABERTO.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("X* Chamado [" + chamado.getCodigo() + "]: cancelado. Estado: CANCELADO");
        chamado.setEstado(new EstadoCancelado());
    }
}