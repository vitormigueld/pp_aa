package visitor;

public class Administrativo implements Setor {

    private String responsavel;
    private int quantidadeColaboradores;
    private boolean possuiArquivosConfidenciais;
    private String statusOrganizacao;
    private int quantidadePendencias;

    public Administrativo(String responsavel, int quantidadeColaboradores,
                          boolean possuiArquivosConfidenciais, String statusOrganizacao,
                          int quantidadePendencias) {
        this.responsavel = responsavel;
        this.quantidadeColaboradores = quantidadeColaboradores;
        this.possuiArquivosConfidenciais = possuiArquivosConfidenciais;
        this.statusOrganizacao = statusOrganizacao;
        this.quantidadePendencias = quantidadePendencias;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitar(this);
    }

    public String getResponsavel() {
        return responsavel;
    }

    public int getQuantidadeColaboradores() {
        return quantidadeColaboradores;
    }

    public boolean isPossuiArquivosConfidenciais() {
        return possuiArquivosConfidenciais;
    }

    public String getStatusOrganizacao() {
        return statusOrganizacao;
    }

    public int getQuantidadePendencias() {
        return quantidadePendencias;
    }
}
