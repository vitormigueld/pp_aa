package state;

public class EstadoAguardandoCliente implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado está AGUARDANDO CLIENTE — aguarde a resposta antes de retomar.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado já está AGUARDANDO CLIENTE.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("< Chamado [" + chamado.getCodigo() + "]: resposta do cliente registrada. "
                + "Estado: EM ATENDIMENTO");
        chamado.setEstado(new EstadoEmAtendimento());
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "Não é possível resolver enquanto o chamado está AGUARDANDO CLIENTE.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("X* Chamado [" + chamado.getCodigo() + "]: cancelado enquanto aguardava o cliente. "
                + "Estado: CANCELADO");
        chamado.setEstado(new EstadoCancelado());
    }
}
