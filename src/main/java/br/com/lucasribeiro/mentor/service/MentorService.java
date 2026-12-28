package br.com.lucasribeiro.mentor.service;

import br.com.lucasribeiro.mentor.model.Curso;
import br.com.lucasribeiro.mentor.model.Materia;
import br.com.lucasribeiro.mentor.model.MaterialEstudo;
import br.com.lucasribeiro.mentor.model.Tarefa;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MentorService {
    private final List<Curso> cursos = new ArrayList<>();
    private final List<Materia> materias = new ArrayList<>();
    private final List<Tarefa> tarefas = new ArrayList<>();
    private final List<MaterialEstudo> materiais = new ArrayList<>();

    private long proximoCursoId = 1;
    private long proximaMateriaId = 1;
    private long proximaTarefaId = 1;
    private long proximoMaterialId = 1;

    public Curso cadastrarCurso(String nome, String instituicao) {
        validarTexto(nome, "O nome do curso é obrigatório.");
        validarTexto(instituicao, "A instituição é obrigatória.");

        Curso curso = new Curso(proximoCursoId++, nome.trim(), instituicao.trim());
        cursos.add(curso);
        return curso;
    }

    public Materia cadastrarMateria(long cursoId, String nome) {
        buscarCurso(cursoId);
        validarTexto(nome, "O nome da matéria é obrigatório.");

        Materia materia = new Materia(proximaMateriaId++, cursoId, nome.trim());
        materias.add(materia);
        return materia;
    }

    public Tarefa cadastrarTarefa(long materiaId, String titulo, LocalDate prazo) {
        buscarMateria(materiaId);
        validarTexto(titulo, "O título da tarefa é obrigatório.");
        if (prazo == null){
            throw new IllegalArgumentException("O prazo da tarefa é obrigatório.");
        }
        if (prazo.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("O prazo da tarefa não pode estar no passado.");
        }

        Tarefa tarefa = new Tarefa(proximaTarefaId++, materiaId, titulo.trim(), prazo);
        tarefas.add(tarefa);
        return tarefa;
    }

    public MaterialEstudo cadastrarMaterial(long materiaId, String titulo, String texto) {
        buscarMateria(materiaId);
        validarTexto(titulo, "O título do material é obrigatório.");
        validarTexto(texto, "O texto do material é obrigatório.");

        MaterialEstudo material = new MaterialEstudo(
                proximoMaterialId++, materiaId, titulo.trim(), texto.trim());
        materiais.add(material);
        return material;
    }

    public void concluirTarefa(long tarefaId) {
        buscarTarefa(tarefaId).concluir();
    }

    public List<Curso> listarCursos() {
        return List.copyOf(cursos);
    }

    public List<Materia> listarMaterias() {
        return List.copyOf(materias);
    }

    public List<Tarefa> listarTarefas() {
        return tarefas.stream()
                .sorted(Comparator.comparing(Tarefa::getPrazo))
                .toList();
    }

    public List<Tarefa> listarTarefasPendentes() {
        return tarefas.stream()
                .filter(tarefa -> !tarefa.isConcluida())
                .sorted(Comparator.comparing(Tarefa::getPrazo))
                .toList();
    }

     public List<Tarefa> buscarTarefasPorTitulo(String termo) {
        validarTexto(termo, "Digite um termo para buscar.");
        String busca = termo.trim() .toLowerCase();
        return tarefas.stream()
                .filter(tarefa -> tarefa.getTitulo().toLowerCase().contains(busca))
                .toList();
    }

    public List<MaterialEstudo> listarMateriais() {
        return List.copyOf(materiais);
    }

    private Curso buscarCurso(long cursoId) {
        return cursos.stream()
                .filter(curso -> curso.getId() == cursoId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado: " + cursoId));
    }

    private Materia buscarMateria(long materiaId) {
        return materias.stream()
                .filter(materia -> materia.getId() == materiaId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Matéria não encontrada: " + materiaId));
    }

    private Tarefa buscarTarefa(long tarefaId) {
        return tarefas.stream()
                .filter(tarefa -> tarefa.getId() == tarefaId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada: " + tarefaId));
    }

    private void validarTexto(String texto, String mensagem) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
    }
}
