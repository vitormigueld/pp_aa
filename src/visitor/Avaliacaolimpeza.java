package visitor;

public class Avaliacaolimpeza implements VisitanteSetor {

    @Override
    public void visitar(Armazem armazem) {
        System.out.println("=== AVALIAÇÃO DE LIMPEZA - ARMAZÉM ===");
        System.out.println("Responsável: " + armazem.getResponsavel());
        System.out.println("Equipamentos a higienizar: " + armazem.getQuantidadeEquipamentos());
        System.out.println("Material perigoso presente (requer limpeza especializada): "
                + (armazem.isPossuiMaterialPerigoso() ? "SIM" : "NÃO"));

        if (armazem.isPossuiMaterialPerigoso()) {
            System.out.println("→ AVALIAÇÃO: Limpeza deve seguir protocolo de resíduos perigosos (ABNT NBR 12235).");
        } else if (armazem.getQuantidadeEquipamentos() > 20) {
            System.out.println("→ AVALIAÇÃO: Grande volume de equipamentos. Escala semanal de limpeza recomendada.");
        } else {
            System.out.println("→ AVALIAÇÃO: Limpeza padrão. Periodicidade quinzenal suficiente.");
        }
        System.out.println();
    }

    @Override
    public void visitar(Administrativo administrativo) {
        System.out.println("=== AVALIAÇÃO DE LIMPEZA - ADMINISTRATIVO ===");
        System.out.println("Responsável: " + administrativo.getResponsavel());
        System.out.println("Status de organização: " + administrativo.getStatusOrganizacao());
        System.out.println("Pendências que impactam limpeza: " + administrativo.getQuantidadePendencias());

        switch (administrativo.getStatusOrganizacao()) {
            case "DESORGANIZADO":
                System.out.println("-> AVALIAÇÃO: Necessária triagem e organização antes da limpeza profunda.");
                break;
            case "REGULAR":
                System.out.println("-> AVALIAÇÃO: Limpeza padrão com atenção a arquivos e mesas acumuladas.");
                break;
            default:
                System.out.println("-> AVALIAÇÃO: Setor organizado. Limpeza de manutenção suficiente.");
        }
        System.out.println();
    }

    @Override
    public void visitar(Frota frota) {
        System.out.println("=== AVALIAÇÃO DE LIMPEZA - FROTA ===");
        System.out.println("Responsável: " + frota.getResponsavel());
        System.out.println("Veículos a higienizar: " + frota.getQuantidadeVeiculos());
        System.out.println("Combustíveis armazenados (área crítica de limpeza): "
                + (frota.isPossuiCombustiveisArmazenados() ? "SIM" : "NÃO"));

        System.out.println("Estimativa de horas para limpeza completa da frota: "
                + (frota.getQuantidadeVeiculos() * 2) + "h");

        if (frota.isPossuiCombustiveisArmazenados()) {
            System.out.println("-> AVALIAÇÃO: Área de combustível exige limpeza com produtos antiestáticos e antiderrapantes.");
        } else {
            System.out.println("-> AVALIAÇÃO: Limpeza convencional dos veículos e pátio suficiente.");
        }
        System.out.println();
    }

    @Override
    public void visitar(Producao producao) {
        System.out.println("=== AVALIAÇÃO DE LIMPEZA - PRODUÇÃO ===");
        System.out.println("Responsável: " + producao.getResponsavel());
        System.out.println("Máquinas a limpar: " + producao.getQuantidadeMaquinas());
        System.out.println("Colaboradores que utilizam o espaço: " + producao.getQuantidadeColaboradores());
        System.out.println("Nível de risco (impacta protocolo de limpeza): " + producao.getNivelRisco());

        if (producao.getNivelRisco().equals("ALTO")) {
            System.out.println("-> AVALIAÇÃO: Limpeza industrial obrigatória. Uso de EPI durante higienização.");
        } else if (producao.getQuantidadeMaquinas() > 10) {
            System.out.println("-> AVALIAÇÃO: Limpeza técnica das máquinas deve ser feita por equipe especializada.");
        } else {
            System.out.println("-> AVALIAÇÃO: Limpeza padrão do chão de fábrica. Periodicidade diária recomendada.");
        }
        System.out.println();
    }
}
