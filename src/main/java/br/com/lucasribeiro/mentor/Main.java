package br.com.lucasribeiro.mentor;

import br.com.lucasribeiro.mentor.app.MenuConsole;
import br.com.lucasribeiro.mentor.service.MentorService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MentorService service = new MentorService();

        // Dados iniciais de exemplo. Você pode remover depois.
        if (service.listarCursos().isEmpty()) {
    service.cadastrarCurso("Desenvolvedor Full Stack Java", "EBAC");
    service.cadastrarCurso("Inteligência Artificial", "Curso paralelo");
    service.cadastrarCurso("Análise e Desenvolvimento de Sistemas", "Tecnólogo");
}

        try (Scanner scanner = new Scanner(System.in)) {
            new MenuConsole(service, scanner).executar();
        }
    }
}
