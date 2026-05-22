package visitor;

public class Producao implements Setor {

    private String responsavel;
    private int quantidadeColaboradores;
    private int quantidadeMaquinas;
    private String nivelRisco; // BAIXO, MEDIO, ALTO
    private boolean utilizaEPI;
    private boolean possuiPlanoDeEmergencia;

    public Producao(String responsavel, int quantidadeColaboradores,
                    int quantidadeMaquinas, String nivelRisco,
                    boolean utilizaEPI, boolean possuiPlanoDeEmergencia) {
        this.responsavel = responsavel;
        this.quantidadeColaboradores = quantidadeColaboradores;
        this.quantidadeMaquinas = quantidadeMaquinas;
        this.nivelRisco = nivelRisco;
        this.utilizaEPI = utilizaEPI;
        this.possuiPlanoDeEmergencia = possuiPlanoDeEmergencia;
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

    public int getQuantidadeMaquinas() {
        return quantidadeMaquinas;
    }

    public String getNivelRisco() {
        return nivelRisco;
    }

    public boolean isUtilizaEPI() {
        return utilizaEPI;
    }

    public boolean isPossuiPlanoDeEmergencia() {
        return possuiPlanoDeEmergencia;
    }
}

