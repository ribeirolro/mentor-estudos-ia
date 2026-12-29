package br.com.lucasribeiro.mentor.persistence;

import br.com.lucasribeiro.mentor.model.Curso;
import br.com.lucasribeiro.mentor.model.Materia;
import br.com.lucasribeiro.mentor.model.MaterialEstudo;
import br.com.lucasribeiro.mentor.model.Tarefa;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ArquivoMentorRepository {
    private final Path arquivo = Path.of("dados-mentor.txt");

    public record Dados(List<Curso> cursos, List<Materia> materias,
                        List<Tarefa> tarefas, List<MaterialEstudo> materiais) {
    }

    public void salvar(Dados dados) {
        List<String> linhas = new ArrayList<>();
        dados.cursos().forEach(c -> linhas.add(
                "CURSO;" + c.getId() + ";" + limpar(c.getNome()) + ";" + limpar(c.getInstituicao())));
        dados.materias().forEach(m -> linhas.add(
                "MATERIA;" + m.getId() + ";" + m.getCursoId() + ";" + limpar(m.getNome())));
        dados.tarefas().forEach(t -> linhas.add(
                "TAREFA;" + t.getId() + ";" + t.getMateriaId() + ";" + limpar(t.getTitulo())
                        + ";" + t.getPrazo() + ";" + t.isConcluida()));
        dados.materiais().forEach(m -> linhas.add(
                "MATERIAL;" + m.getId() + ";" + m.getMateriaId() + ";" + limpar(m.getTitulo())
                        + ";" + limpar(m.getTexto())));
        try {
            Files.write(arquivo, linhas, StandardCharsets.UTF_8);
        } catch (IOException erro) {
            throw new IllegalStateException("Não foi possível salvar os dados.", erro);
        }
    }

    public Dados carregar() {
        List<Curso> cursos = new ArrayList<>();
        List<Materia> materias = new ArrayList<>();
        List<Tarefa> tarefas = new ArrayList<>();
        List<MaterialEstudo> materiais = new ArrayList<>();
        if (!Files.exists(arquivo)) {
            return new Dados(cursos, materias, tarefas, materiais);
        }
        try {
            for (String linha : Files.readAllLines(arquivo, StandardCharsets.UTF_8)) {
                String[] p = linha.split(";", -1);
                switch (p[0]) {
                    case "CURSO" -> cursos.add(new Curso(
                            Long.parseLong(p[1]), p[2], p[3]));
                    case "MATERIA" -> materias.add(new Materia(
                            Long.parseLong(p[1]), Long.parseLong(p[2]), p[3]));
                    case "TAREFA" -> {
                        Tarefa tarefa = new Tarefa(Long.parseLong(p[1]),
                                Long.parseLong(p[2]), p[3], LocalDate.parse(p[4]));
                        if (Boolean.parseBoolean(p[5])) {
                            tarefa.concluir();
                        }
                        tarefas.add(tarefa);
                    }
                    case "MATERIAL" -> materiais.add(new MaterialEstudo(
                            Long.parseLong(p[1]), Long.parseLong(p[2]), p[3], p[4]));
                    default -> {
                    }
                }
            }
        } catch (IOException erro) {
            throw new IllegalStateException("Não foi possível carregar os dados.", erro);
        }
        return new Dados(cursos, materias, tarefas, materiais);
    }

    private String limpar(String texto) {
        return texto.replace(";", ",").replace("\n", " ").replace("\r", " ");
    }
}