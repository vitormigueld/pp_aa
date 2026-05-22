package visitor;

public class Armazem implements Setor {

    private String responsavel;
    private int quantidadeColaboradores;
    private int quantidadeEquipamentos;
    private String nivelRisco;
    private boolean possuiMaterialPerigoso;

    public Armazem(String responsavel, int quantidadeColaboradores,
                   int quantidadeEquipamentos, String nivelRisco, boolean possuiMaterialPerigoso) {
        this.responsavel = responsavel;
        this.quantidadeColaboradores = quantidadeColaboradores;
        this.quantidadeEquipamentos = quantidadeEquipamentos;
        this.nivelRisco = nivelRisco;
        this.possuiMaterialPerigoso = possuiMaterialPerigoso;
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

    public int getQuantidadeEquipamentos() {
        return quantidadeEquipamentos;
    }

    public String getNivelRisco() {
        return nivelRisco;
    }

    public boolean isPossuiMaterialPerigoso() {
        return possuiMaterialPerigoso;
    }
}
