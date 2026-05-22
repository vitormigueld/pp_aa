package visitor;

public class Frota implements Setor {

    private String responsavel;
    private int quantidadeVeiculos;
    private int veiculosComManutencaoPendente;
    private boolean possuiCombustiveisArmazenados;
    private String nivelRisco; // BAIXO, MEDIO, ALTO

    public Frota(String responsavel, int quantidadeVeiculos,
                 int veiculosComManutencaoPendente, boolean possuiCombustiveisArmazenados,
                 String nivelRisco) {
        this.responsavel = responsavel;
        this.quantidadeVeiculos = quantidadeVeiculos;
        this.veiculosComManutencaoPendente = veiculosComManutencaoPendente;
        this.possuiCombustiveisArmazenados = possuiCombustiveisArmazenados;
        this.nivelRisco = nivelRisco;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitar(this);
    }

    public String getResponsavel() {
        return responsavel;
    }

    public int getQuantidadeVeiculos() {
        return quantidadeVeiculos;
    }

    public int getVeiculosComManutencaoPendente() {
        return veiculosComManutencaoPendente;
    }

    public boolean isPossuiCombustiveisArmazenados() {
        return possuiCombustiveisArmazenados;
    }

    public String getNivelRisco() {
        return nivelRisco;
    }
}
