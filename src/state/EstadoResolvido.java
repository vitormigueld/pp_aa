package state;

public class EstadoResolvido implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado já está RESOLVIDO e não aceita novas alterações.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado já está RESOLVIDO e não aceita novas alterações.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado já está RESOLVIDO e não aceita novas alterações.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "O chamado já está RESOLVIDO.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("X Chamado [" + chamado.getCodigo() + "]: operação inválida. "
                + "Não é possível cancelar um chamado já RESOLVIDO.");
    }
}
