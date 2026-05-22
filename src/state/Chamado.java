package state;

public class Chamado {
    private String codigo;
    private String descricao;
    private String solicitante;
    private EstadoChamado estadoAtual;

    public Chamado(String codigo, String descricao, String solicitante) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.solicitante = solicitante;

        this.estadoAtual = new Estadoaberto();
        System.out.println("V Chamado [" + codigo + "] criado com sucesso.");
        System.out.println("  Descrição : " + descricao);
        System.out.println("  Solicitante: " + solicitante);
        System.out.println("  Estado atual: ABERTO\n");
    }

    public void iniciarAtendimento() {
        estadoAtual.iniciarAtendimento(this);
    }

    public void aguardarCliente() {
        estadoAtual.aguardarCliente(this);
    }

    public void responderCliente() {
        estadoAtual.responderCliente(this);
    }

    public void resolver() {
        estadoAtual.resolver(this);
    }

    public void cancelar() {
        estadoAtual.cancelar(this);
    }

    public void setEstado(EstadoChamado estado) {
        this.estadoAtual = estado;
    }

    public EstadoChamado getEstado() {
        return estadoAtual;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getSolicitante() {
        return solicitante;
    }
}
