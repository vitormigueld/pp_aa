package state;

public class EstadoEmAtendimento implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado já está EM ATENDIMENTO.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("§ Chamado [" + chamado.getCodigo() + "]: aguardando resposta do cliente. "
                + "Estado: AGUARDANDO CLIENTE");
        chamado.setEstado(new EstadoAguardandoCliente());
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "Não há resposta pendente do cliente enquanto o chamado está EM ATENDIMENTO.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println(" Chamado [" + chamado.getCodigo() + "]: resolvido com sucesso. Estado: RESOLVIDO");
        chamado.setEstado(new EstadoResolvido());
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("X* Chamado [" + chamado.getCodigo() + "]: cancelado durante o atendimento. "
                + "Estado: CANCELADO");
        chamado.setEstado(new EstadoCancelado());
    }
}