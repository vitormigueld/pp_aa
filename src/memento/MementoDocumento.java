package memento;

public class MementoDocumento {
    private final String titulo;
    private final String conteudo;
    private final String autor;
    private final String versao;

    MementoDocumento(String titulo, String conteudo, String autor, String versao) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.autor = autor;
        this.versao = versao;
    }

    String getTitulo() {
        return titulo;
    }

    String getConteudo() {
        return conteudo;
    }

    String getAutor() {
        return autor;
    }

    String getVersao() {
        return versao;
    }

    @Override
    public String toString() {
        return "[Versão salva: " + versao + " | Título: \"" + titulo + "\" | Autor: " + autor + "]";
    }
}
