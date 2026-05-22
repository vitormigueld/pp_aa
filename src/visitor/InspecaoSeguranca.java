package visitor;

public class InspecaoSeguranca implements VisitanteSetor {

    @Override
    public void visitar(Armazem armazem) {
        System.out.println("=== INSPEÇÃO DE SEGURANÇA - ARMAZÉM ===");
        System.out.println("Responsável: " + armazem.getResponsavel());
        System.out.println("Colaboradores expostos: " + armazem.getQuantidadeColaboradores());
        System.out.println("Nível de risco declarado: " + armazem.getNivelRisco());
        System.out.println("Possui material perigoso: " + (armazem.isPossuiMaterialPerigoso() ? "SIM " : "NÃO"));
        System.out.println("Equipamentos inspecionados: " + armazem.getQuantidadeEquipamentos());

        if (armazem.isPossuiMaterialPerigoso() && armazem.getNivelRisco().equals("ALTO")) {
            System.out.println("-> RESULTADO: Situação crítica! Revisão imediata de protocolos necessária.");
        } else if (armazem.getNivelRisco().equals("MEDIO")) {
            System.out.println("-> RESULTADO: Atenção recomendada. Monitorar regularmente.");
        } else {
            System.out.println("-> RESULTADO: Setor dentro dos parâmetros de segurança.");
        }
        System.out.println();
    }

    @Override
    public void visitar(Administrativo administrativo) {
        System.out.println("=== INSPEÇÃO DE SEGURANÇA - ADMINISTRATIVO ===");
        System.out.println("Responsável: " + administrativo.getResponsavel());
        System.out.println("Colaboradores: " + administrativo.getQuantidadeColaboradores());
        System.out.println("Arquivos confidenciais: " + (administrativo.isPossuiArquivosConfidenciais() ? "SIM - verificar controle de acesso" : "NÃO"));
        System.out.println("Pendências abertas: " + administrativo.getQuantidadePendencias());

        if (administrativo.isPossuiArquivosConfidenciais() && administrativo.getQuantidadePendencias() > 5) {
            System.out.println("-> RESULTADO: Risco de exposição de dados. Auditoria urgente recomendada.");
        } else {
            System.out.println("-< RESULTADO: Segurança administrativa em nível aceitável.");
        }
        System.out.println();
    }

    @Override
    public void visitar(Frota frota) {
        System.out.println("=== INSPEÇÃO DE SEGURANÇA - FROTA ===");
        System.out.println("Responsável: " + frota.getResponsavel());
        System.out.println("Total de veículos: " + frota.getQuantidadeVeiculos());
        System.out.println("Veículos com manutenção pendente: " + frota.getVeiculosComManutencaoPendente());
        System.out.println("Combustíveis armazenados no local: " + (frota.isPossuiCombustiveisArmazenados() ? "SIM " : "NÃO"));
        System.out.println("Nível de risco: " + frota.getNivelRisco());

        double percentualPendente = (double) frota.getVeiculosComManutencaoPendente() / frota.getQuantidadeVeiculos() * 100;
        if (percentualPendente > 50 || frota.isPossuiCombustiveisArmazenados()) {
            System.out.println("-> RESULTADO: Alto risco operacional! Interdição de veículos pode ser necessária.");
        } else {
            System.out.println("-> RESULTADO: Frota dentro dos limites de segurança.");
        }
        System.out.println();
    }

    @Override
    public void visitar(Producao producao) {
        System.out.println("=== INSPEÇÃO DE SEGURANÇA - PRODUÇÃO ===");
        System.out.println("Responsável: " + producao.getResponsavel());
        System.out.println("Colaboradores no setor: " + producao.getQuantidadeColaboradores());
        System.out.println("Máquinas em operação: " + producao.getQuantidadeMaquinas());
        System.out.println("Uso de EPI: " + (producao.isUtilizaEPI() ? "SIM " : "NÃO X"));
        System.out.println("Plano de emergência: " + (producao.isPossuiPlanoDeEmergencia() ? "SIM " : "NÃO X"));
        System.out.println("Nível de risco: " + producao.getNivelRisco());

        if (!producao.isUtilizaEPI() || !producao.isPossuiPlanoDeEmergencia()) {
            System.out.println("-> RESULTADO: NÃO CONFORME! Obrigações de segurança do trabalho não atendidas.");
        } else if (producao.getNivelRisco().equals("ALTO")) {
            System.out.println("-> RESULTADO: Conforme, porém com risco elevado. Reforçar treinamentos.");
        } else {
            System.out.println("-< RESULTADO: Setor em conformidade com as normas de segurança.");
        }
        System.out.println();
    }
}