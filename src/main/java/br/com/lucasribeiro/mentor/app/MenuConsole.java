package br.com.lucasribeiro.mentor.app;

import br.com.lucasribeiro.mentor.service.MentorService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MenuConsole {
    private final MentorService service;
    private final Scanner scanner;

    public MenuConsole(MentorService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void executar() {
        boolean executando = true;

        while (executando) {
            mostrarOpcoes();
            String opcao = scanner.nextLine().trim();

            try {
                switch (opcao) {
                    case "1" -> cadastrarCurso();
                    case "2" -> imprimirLista(service.listarCursos());
                    case "3" -> cadastrarMateria();
                    case "4" -> imprimirLista(service.listarMaterias());
                    case "5" -> cadastrarTarefa();
                    case "6" -> imprimirLista(service.listarTarefas());
                    case "7" -> concluirTarefa();
                    case "8" -> cadastrarMaterial();
                    case "9" -> imprimirLista(service.listarMateriais());
                    case "10" -> imprimirLista(service.listarTarefasPendentes());
                    case "11" -> buscarTarefa();    
                    case "12" -> gerarResumo();    
                    case "13" -> gerarFlashcards();            
                    case "0" -> executando = false;
                    default -> System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (IllegalArgumentException | DateTimeParseException erro) {
                System.out.println("Erro: " + erro.getMessage());
            }
        }

        System.out.println("Até a próxima. Bons estudos!");
    }


    private void mostrarOpcoes() {
        System.out.println();
        System.out.println("=== Mentor de Estudos com IA ===");
        System.out.println("1 - Cadastrar curso");
        System.out.println("2 - Listar cursos");
        System.out.println("3 - Cadastrar matéria");
        System.out.println("4 - Listar matérias");
        System.out.println("5 - Cadastrar tarefa");
        System.out.println("6 - Listar tarefas");
        System.out.println("7 - Concluir tarefa");
        System.out.println("8 - Cadastrar material de estudo");
        System.out.println("9 - Listar materiais");
        System.out.println("10 - Tarefas Pendentes");
        System.out.println("11 - Buscar tarefa pelo titulo");
        System.out.println("12 - Gerar resumo de material com IA");
        System.out.println("13 - Gerar flashcards de material com IA");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void cadastrarCurso() {
        System.out.print("Nome do curso: ");
        String nome = scanner.nextLine();
        System.out.print("Instituição: ");
        String instituicao = scanner.nextLine();

        System.out.println("Curso cadastrado: " + service.cadastrarCurso(nome, instituicao));
    }

    private void cadastrarMateria() {
        imprimirLista(service.listarCursos());
        System.out.print("ID do curso: ");
        long cursoId = lerLong();
        System.out.print("Nome da matéria: ");
        String nome = scanner.nextLine();

        System.out.println("Matéria cadastrada: " + service.cadastrarMateria(cursoId, nome));
    }

    private void cadastrarTarefa() {
        imprimirLista(service.listarMaterias());
        System.out.print("ID da matéria: ");
        long materiaId = lerLong();
        System.out.print("Título da tarefa: ");
        String titulo = scanner.nextLine();
        System.out.print("Prazo (AAAA-MM-DD): ");
        LocalDate prazo = LocalDate.parse(scanner.nextLine().trim());

        System.out.println("Tarefa cadastrada: " + service.cadastrarTarefa(materiaId, titulo, prazo));
    }

    private void concluirTarefa() {
        imprimirLista(service.listarTarefasPendentes());
        System.out.print("ID da tarefa: ");
        long tarefaId = lerLong();

        service.concluirTarefa(tarefaId);
        System.out.println("Tarefa concluída.");
    }

    private void buscarTarefa() {
        System.out.print("Digite parte do título: ");
        String termo = scanner.nextLine();
        imprimirLista(service.buscarTarefasPorTitulo(termo));
    }

    private void cadastrarMaterial() {
        imprimirLista(service.listarMaterias());
        System.out.print("ID da matéria: ");
        long materiaId = lerLong();
        System.out.print("Título do material: ");
        String titulo = scanner.nextLine();
        System.out.print("Texto da aula: ");
        String texto = scanner.nextLine();

        System.out.println("Material cadastrado: " + service.cadastrarMaterial(materiaId, titulo, texto));
    }

    private void gerarResumo() {
    imprimirLista(service.listarMateriais());
    System.out.print("ID do material: ");
    long materialId = lerLong();
    System.out.println(service.gerarResumo(materialId));
}

private void gerarFlashcards() {
    imprimirLista(service.listarMateriais());
    System.out.print("ID do material: ");
    long materialId = lerLong();
    System.out.println(service.gerarFlashcards(materialId));
}
    
    private long lerLong() {
        try {
            return Long.parseLong(scanner.nextLine().trim());
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Digite um número válido.");
        }
    }

    private void imprimirLista(List<?> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum item cadastrado ainda.");
            return;
        }

        lista.forEach(item -> System.out.println(item));
    }
}
