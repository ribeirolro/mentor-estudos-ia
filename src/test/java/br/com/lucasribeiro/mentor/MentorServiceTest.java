package br.com.lucasribeiro.mentor;

import br.com.lucasribeiro.mentor.model.Curso;
import br.com.lucasribeiro.mentor.model.Materia;
import br.com.lucasribeiro.mentor.model.Tarefa;
import br.com.lucasribeiro.mentor.service.MentorService;

import java.time.LocalDate;

public class MentorServiceTest {
    public static void main(String[] args) {
        MentorService service = new MentorService();

        Curso curso = service.cadastrarCurso("Full Stack Java", "EBAC");
        Materia materia = service.cadastrarMateria(curso.getId(), "Java puro");
        Tarefa tarefa = service.cadastrarTarefa(
                materia.getId(), "Estudar coleções", LocalDate.now().plusDays(7));
        service.cadastrarMaterial(
                materia.getId(), "Aula de listas", "List guarda elementos em ordem.");

        verificar(service.listarCursos().size() == 1, "Deveria ter 1 curso");
        verificar(service.listarMaterias().size() == 1, "Deveria ter 1 matéria");
        verificar(service.listarTarefasPendentes().size() == 1, "Deveria ter 1 tarefa pendente");
        verificar(service.listarMateriais().size() == 1, "Deveria ter 1 material");
        

        service.concluirTarefa(tarefa.getId());
        verificar(service.listarTarefasPendentes().isEmpty(), "Não deveria ter tarefa pendente");

        System.out.println("Todos os testes passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
    }
}
