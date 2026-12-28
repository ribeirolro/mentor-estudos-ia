package br.com.lucasribeiro.mentor.model;

public class Materia {
    private final long id;
    private final long cursoId;
    private final String nome;

    public Materia(long id, long cursoId, String nome) {
        this.id = id;
        this.cursoId = cursoId;
        this.nome = nome;
    }

    public long getId() {
        return id;
    }

    public long getCursoId() {
        return cursoId;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return id + " - " + nome + " (curso " + cursoId + ")";
    }
}
