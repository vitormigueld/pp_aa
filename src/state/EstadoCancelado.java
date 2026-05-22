package state;

public class EstadoCancelado implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "Não é possível atender um chamado CANCELADO.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado está CANCELADO e não aceita novas alterações.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado está CANCELADO e não aceita novas alterações.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado está CANCELADO e não aceita novas alterações.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado já está CANCELADO.");
    }
}
