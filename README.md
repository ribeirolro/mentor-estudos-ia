# Mentor de Estudos com IA

Projeto de portfólio em construção por Lucas Ribeiro, conectando Java Full Stack (EBAC), Inteligência Artificial e Análise e Desenvolvimento de Sistemas (ADS).

A ideia: organizar cursos, matérias e prazos em um app e, nas próximas fases, usar IA para gerar resumo, flashcards e quiz a partir do texto de uma aula.

## Fase atual: Java puro

Esta primeira versão usa apenas Java, sem framework:

- Classes de domínio: `Curso`, `Materia`, `Tarefa` e `MaterialEstudo`
- Coleções em memória para guardar os dados durante a execução
- Menu de console para cadastrar e listar
- Validações básicas e teste manual do serviço

## Como compilar e executar

Na raiz do projeto:

```bash
mkdir -p out
javac -d out $(find src/main/java -name "*.java")
java -cp out br.com.lucasribeiro.mentor.Main
```

## Como rodar o teste manual

```bash
javac -cp out -d out $(find src/test/java -name "*.java")
java -cp out br.com.lucasribeiro.mentor.MentorServiceTest
```

Se aparecer `Todos os testes passaram.`, a base está funcionando.

## Estrutura

```text
src/main/java/br/com/lucasribeiro/mentor/
  Main.java
  app/MenuConsole.java
  model/Curso.java
  model/Materia.java
  model/Tarefa.java
  model/MaterialEstudo.java
  service/MentorService.java
src/test/java/br/com/lucasribeiro/mentor/
  MentorServiceTest.java
```

## Roadmap

1. Java puro: domínio, coleções, menu e testes
2. Persistência simples e organização em camadas
3. API REST com Spring Boot e PostgreSQL
4. Integração com IA: resumo, flashcards e quiz
5. Frontend, deploy e demonstração pública

## Próximos exercícios para o Lucas

- Adicionar busca de tarefa por título
- Listar apenas tarefas vencidas
- Impedir prazo de tarefa no passado
- Criar um relatório com total de tarefas concluídas por matéria
