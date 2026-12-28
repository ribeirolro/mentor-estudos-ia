package br.com.lucasribeiro.mentor.model;

public class Curso {
    private final long id;
    private final String nome;
    private final String instituicao;

    public Curso(long id, String nome, String instituicao) {
        this.id = id;
        this.nome = nome;
        this.instituicao = instituicao;
    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getInstituicao() {
        return instituicao;
    }

    @Override
    public String toString() {
        return id + " - " + nome + " (" + instituicao + ")";
    }
}
