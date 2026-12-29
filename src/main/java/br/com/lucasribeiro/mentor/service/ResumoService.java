package br.com.lucasribeiro.mentor.service;

import br.com.lucasribeiro.mentor.model.MaterialEstudo;

public interface ResumoService {
    String gerarResumo(MaterialEstudo material);
}