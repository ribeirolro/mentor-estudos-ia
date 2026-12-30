package br.com.lucasribeiro.mentor.service;

import br.com.lucasribeiro.mentor.model.MaterialEstudo;

public class FlashcardsLocalService implements FlashcardsService {

    @Override
    public String gerarFlashcards(MaterialEstudo material) {
        String[] frases = material.getTexto().split("(?<=[.!?])\\s+");
        StringBuilder resultado = new StringBuilder();
        resultado.append("Flashcards de \"").append(material.getTitulo()).append("\":\n");

        int total = Math.min(frases.length, 5);
        for (int i = 0; i < total; i++) {
            resultado.append("\n").append(i + 1).append(") Pergunta: O que diz esta parte do material?\n");
            resultado.append("   Resposta: ").append(frases[i].trim()).append("\n");
        }
        return resultado.toString();
    }
}