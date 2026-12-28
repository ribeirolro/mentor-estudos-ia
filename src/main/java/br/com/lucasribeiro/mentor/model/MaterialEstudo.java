package br.com.lucasribeiro.mentor.model;

public class MaterialEstudo {
    private final long id;
    private final long materiaId;
    private final String titulo;
    private final String texto;

    public MaterialEstudo(long id, long materiaId, String titulo, String texto) {
        this.id = id;
        this.materiaId = materiaId;
        this.titulo = titulo;
        this.texto = texto;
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

    public String getTexto() {
        return texto;
    }

    @Override
    public String toString() {
        return id + " - " + titulo + " (" + texto.length() + " caracteres)";
    }
}
