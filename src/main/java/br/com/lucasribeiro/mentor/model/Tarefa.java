package br.com.lucasribeiro.mentor.model;

import java.time.LocalDate;

public class Tarefa {
    private final long id;
    private final long materiaId;
    private final String titulo;
    private final LocalDate prazo;
    private boolean concluida;

    public Tarefa(long id, long materiaId, String titulo, LocalDate prazo) {
        this.id = id;
        this.materiaId = materiaId;
        this.titulo = titulo;
        this.prazo = prazo;
        this.concluida = false;
    }

    public void concluir() {
        this.concluida = true;
    }

    public long getId() {
        return id;
    }

    public long getMateriaId() {
        return materiaId;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getPrazo() {
        return prazo;
    }

    public boolean isConcluida() {
        return concluida;
    }

    @Override
    public String toString() {
        String status = concluida ? "concluída" : "pendente";
        return id + " - " + titulo + " | prazo: " + prazo + " | " + status;
    }
}
