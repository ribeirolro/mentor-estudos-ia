package br.com.lucasribeiro.mentor.service;

import br.com.lucasribeiro.mentor.model.MaterialEstudo;

public interface FlashcardsService {
    String gerarFlashcards(MaterialEstudo material);
}