package memento;

public class Documento {
    private String titulo;
    private String conteudo;
    private String autor;
    private String versao;

    public Documento(String titulo, String conteudo, String autor, String versao) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.autor = autor;
        this.versao = versao;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getVersao() { return versao; }
    public void setVersao(String versao) { this.versao = versao; }

    public MementoDocumento salvarEstado() {
        System.out.println("  [SALVO] Versão \"" + versao + "\" registrada com sucesso.");
        return new MementoDocumento(titulo, conteudo, autor, versao);
    }

    public void restaurarEstado(MementoDocumento memento) {
        this.titulo = memento.getTitulo();
        this.conteudo = memento.getConteudo();
        this.autor = memento.getAutor();
        this.versao = memento.getVersao();
        System.out.println("  [RESTAURADO] Documento voltou para a versão \"" + versao + "\".");
    }

    public void exibirEstado() {
        System.out.println("| ESTADO ATUAL DO DOCUMENTO  |");
        System.out.printf ("| Título  : %-31s|%n", titulo);
        System.out.printf ("| Autor   : %-31s|%n", autor);
        System.out.printf ("| Versão  : %-31s|%n", versao);

        String[] palavras = conteudo.split(" ");
        StringBuilder linha = new StringBuilder();
        for (String palavra : palavras) {
            if (linha.length() + palavra.length() + 1 > 41) {
                System.out.printf("| %-41s|%n", linha.toString().trim());
                linha = new StringBuilder();
            }
            linha.append(palavra).append(" ");
        }
        if (linha.length() > 0) {
            System.out.printf("| %-41s|%n", linha.toString().trim());
        }
        System.out.println("----------------------------------");
    }

    public void alterarConteudo(String novoConteudo, String novaVersao) {
        this.conteudo = novoConteudo;
        this.versao = novaVersao;
        System.out.println("  [ALTERADO] Conteúdo atualizado → versão \"" + novaVersao + "\".");
    }
}
