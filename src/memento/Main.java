package memento;

public class Main {
    public static void main(String[] args) {

        System.out.println("SISTEMA DE EDIÇÃO DE DOCUMENTOS - PADRÃO MEMENTO");

        secao("1. Criando documento inicial");
        Documento doc = new Documento(
                "Relatório Anual",
                "Este é o rascunho inicial do relatório anual da empresa.",
                "Ana Silva",
                "v1.0-rascunho"
        );
        HistoricoDocumento historico = new HistoricoDocumento();

        secao("2. Estado inicial do documento");
        doc.exibirEstado();

        secao("3. Salvando primeira versão");
        historico.salvar(doc.salvarEstado());
        historico.listarHistorico();

        secao("4. Primeira alteração - revisão de conteúdo");
        doc.alterarConteudo(
                "Relatório revisado: adicionamos métricas de desempenho e análise de mercado do Q3.",
                "v1.1-revisao"
        );

        secao("5. Salvando segunda versão");
        historico.salvar(doc.salvarEstado());
        historico.listarHistorico();

        secao("6. Segunda alteração - conteúdo experimental (não salvo)");
        doc.alterarConteudo(
                "RASCUNHO EXPERIMENTAL: nova estrutura completamente diferente - seções reordenadas e dados provisórios.",
                "v1.2-experimental"
        );

        secao("7. Estado atual (após alteração experimental)");
        doc.exibirEstado();

        secao("8. Restaurando versão anterior (v1.1-revisao)");
        MementoDocumento mementoAnterior = historico.desfazer();
        if (mementoAnterior != null) {
            doc.restaurarEstado(mementoAnterior);
        }

        secao("9. Documento após primeira restauração");
        doc.exibirEstado();

        secao("10. Restaurando para versão mais antiga (v1.0-rascunho)");
        MementoDocumento mementoOriginal = historico.desfazer();
        if (mementoOriginal != null) {
            doc.restaurarEstado(mementoOriginal);
        }

        secao("Estado final - documento de volta ao início");
        doc.exibirEstado();

        secao("Tentativa extra - restaurar sem versões disponíveis");
        historico.desfazer();

        System.out.println("FIM DA DEMONSTRAÇÃO");
    }

    private static void secao(String titulo) {
        System.out.println();
        System.out.println("--- " + titulo + " ---");
    }
}
